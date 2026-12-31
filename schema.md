# Schema Documentation (Spring Boot Backend)

Generic, framework-agnostic domain model for a dynamic form & report generation system. Polymorphic relations use `entity_id` (bigint) + `entity_type` (varchar). All timestamps are `created_at`/`updated_at` (timestamptz). Soft delete via `deleted_at`. IDs are `bigint` (auto-increment). Multi-tenancy via `tenant_id`.

## Core Form Definition

### form_category
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | text | |
| description | text | nullable |
| tenant_id | bigint | nullable, FK tenant |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### form
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | text | |
| input_number | int | default 1 |
| start_date, end_date | timestamptz | nullable |
| start_from | int | default 0 |
| number_of_levels | int | default 0 |
| url | text | nullable |
| approvals | text/JSON | nullable |
| quick_start | boolean | default false |
| description | text | nullable |
| form_category_id | bigint | nullable, FK form_category |
| time_limit_minutes | int | nullable |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### input_type
Self-referential hierarchy for input kinds.
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| label | varchar | nullable |
| description | text | nullable |
| parent_type_id | bigint | nullable, FK input_type.id |
| status_id | bigint | nullable, FK status |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### input
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| label | varchar | nullable |
| type | varchar | nullable (legacy hint) |
| classes | varchar | nullable |
| required | boolean | default false |
| values | text/JSON | nullable |
| default_value | text/JSON | nullable (renamed from `default`) |
| description | text | nullable |
| input_type_id | bigint | nullable, FK input_type |
| unique_value | bigint | nullable |
| position | int | nullable |
| form_id | bigint | FK form |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### option (polymorphic)
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| key | text | nullable |
| value | text | nullable |
| entity_id | bigint | nullable, polymorphic target id |
| entity_type | varchar | nullable, polymorphic target type (e.g. `Input`, `Form`) |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |
Index (entity_id, entity_type).

## Response / Submission

### form_response
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| form_id | bigint | nullable, FK form |
| input_number | int | default 1 |
| start_from | int | default 0 |
| number_of_levels | int | default 0 |
| start_date, end_date | timestamptz | nullable |
| data | text/JSON | nullable (denormalized snapshot) |
| description | text | nullable |
| branch_id | bigint | nullable, FK branch |
| time_limit_minutes | int | nullable |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### input_response
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| input_id | bigint | FK input |
| value | text/JSON | nullable |
| form_response_id | bigint | FK form_response |
| branch_id | bigint | nullable, FK branch |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

## Report Definition

### report
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| function_type | varchar | aggregation/report type |
| columns | text/JSON | nullable |
| description | text | nullable |
| group_by | varchar | nullable |
| with_user | boolean | nullable |
| with_branch | boolean | nullable |
| with_position | boolean | nullable |
| with_department | boolean | nullable |
| with_date | boolean | nullable |
| with_counter | boolean | nullable |
| quick_start | boolean | default false |
| form_id | bigint | FK form |
| branch_id | bigint | nullable, FK branch |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

## Organizational / Multi-tenant

### tenant
| Column | Type |
|---|---|
| id | bigint PK |
| name | varchar |
| created_at, updated_at, deleted_at | timestamptz |

### branch, department, position, city, country, town
Each with `id`, `name`, optional `description`, foreign keys to parent (`department_id`, `position_id`, `city_id`, `country_id`, `town_id`, `branch_id`), `tenant_id`, audit fields, timestamps, soft delete. Polymorphic attachments use `entity_id`+`entity_type`.

### user
Standard user: id, name, email, password_hash, avatar, messenger_color, dark_mode, active, two_factor columns, tenant_id, audit, timestamps, soft delete.

## Configuration / Cross-cutting

### active_config
Generic key/value configuration scoped to tenant: id, key, value (text/JSON), entity_id, entity_type (polymorphic target), tenant_id, audit, timestamps.

### navigation, app, shortcut
Menu/app/shortcut configuration: id, name, url/route, icon, position, parent_id (self-ref), entity_id+entity_type (polymorphic attach), tenant_id, audit, timestamps, soft delete.

### media / file
| Column | Type |
|---|---|
| id | bigint PK |
| name | varchar |
| file_name | varchar |
| mime_type | varchar |
| size | bigint |
| path | varchar |
| entity_id | bigint | polymorphic owner |
| entity_type | varchar | polymorphic owner type |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz |

### approval
Approval workflow records: id, entity_id, entity_type (polymorphic), status, approver_id, comments, tenant_id, audit, timestamps.

### transaction, blockchain_transaction, account
Financial/audit records: id, amount, currency, status, reference, entity_id+entity_type (polymorphic link), tenant_id, audit, timestamps, soft delete.

### notification
id, title, body, type, read_at, user_id, entity_id, entity_type, tenant_id, timestamps.

### activity_log
id, log_name, description, subject_id, subject_type (-> entity_id/entity_type), causer_id, causer_type, properties (JSON), batch_uuid, event, tenant_id, created_at.

## Authentication & Authorization (RBAC)

### user
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| email | varchar | unique |
| password_hash | varchar | |
| avatar | varchar | nullable |
| messenger_color | varchar | nullable |
| dark_mode | boolean | default false |
| active | boolean | default true |
| two_factor_secret | text | nullable |
| two_factor_recovery_codes | text | nullable |
| two_factor_confirmed_at | timestamptz | nullable |
| tenant_id | bigint | nullable, FK tenant |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### role
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | unique per tenant |
| description | text | nullable |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### permission
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | unique |
| guard_name | varchar | default 'api' |
| description | text | nullable |
| created_at, updated_at | timestamptz | |

### role_permission (pivot)
| Column | Type | Notes |
|---|---|---|
| role_id | bigint | FK role |
| permission_id | bigint | FK permission |
PK (role_id, permission_id).

### user_role (pivot)
| Column | Type | Notes |
|---|---|---|
| user_id | bigint | FK user |
| role_id | bigint | FK role |
| tenant_id | bigint | nullable |
PK (user_id, role_id, tenant_id).

### user_tenant
| Column | Type | Notes |
|---|---|---|
| user_id | bigint | FK user |
| tenant_id | bigint | FK tenant |
| is_default | boolean | default false |
PK (user_id, tenant_id).

### personal_access_token
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| tokenable_id | bigint | polymorphic owner (-> user) |
| tokenable_type | varchar | 'User' |
| name | varchar | |
| token | varchar | hashed, unique |
| abilities | text/JSON | nullable |
| last_used_at | timestamptz | nullable |
| expires_at | timestamptz | nullable |
| created_at, updated_at | timestamptz | |

### password_reset
| Column | Type | Notes |
|---|---|---|
| email | varchar | |
| token | varchar | |
| created_at | timestamptz | |

## Tenant / Landlord

### landlord_tenant
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| domain | varchar | unique |
| database | varchar | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

## Content / Social

### post
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| title | varchar | |
| body | text | nullable |
| user_id | bigint | FK user |
| branch_id | bigint | nullable, FK branch |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### reaction
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| reactionable_id | bigint | polymorphic target |
| reactionable_type | varchar | polymorphic target type |
| user_id | bigint | FK user |
| type | varchar | |
| tenant_id | bigint | nullable |
| created_at, updated_at | timestamptz | |

### shortcut
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| url | varchar | |
| icon | varchar | nullable |
| position | int | nullable |
| user_id | bigint | nullable, FK user |
| tenant_id | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### navigation
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| route | varchar | nullable |
| icon | varchar | nullable |
| position | int | nullable |
| parent_id | bigint | nullable, self FK |
| entity_id | bigint | nullable, polymorphic attach |
| entity_type | varchar | nullable |
| tenant_id | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

## Localization

### language_line
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| group | varchar | |
| key | varchar | |
| text | text/JSON | translations |
| tenant_id | bigint | nullable |
| created_at, updated_at | timestamptz | |

## Jobs / Queue

### job
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| queue | varchar | |
| payload | text | |
| attempts | int | |
| reserved_at | timestamptz | nullable |
| available_at | timestamptz | |
| created_at | timestamptz | |

### failed_job
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| uuid | varchar | unique |
| connection | varchar | |
| queue | varchar | |
| payload | text | |
| exception | text | |
| failed_at | timestamptz | |

## Accounting

### account
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| name | varchar | |
| balance | decimal | default 0 |
| currency | varchar | nullable |
| entity_id | bigint | nullable, polymorphic owner |
| entity_type | varchar | nullable |
| tenant_id | bigint | nullable |
| created_by, updated_by | bigint | nullable |
| created_at, updated_at, deleted_at | timestamptz | |

### transaction
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| account_id | bigint | FK account |
| amount | decimal | |
| type | varchar | credit/debit |
| reference | varchar | nullable |
| description | text | nullable |
| entity_id | bigint | nullable, polymorphic link |
| entity_type | varchar | nullable |
| tenant_id | bigint | nullable |
| created_by | bigint | nullable |
| created_at, updated_at | timestamptz | |

### blockchain_transaction
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| tx_hash | varchar | unique |
| status | varchar | |
| amount | decimal | nullable |
| from_address, to_address | varchar | nullable |
| entity_id | bigint | nullable, polymorphic link |
| entity_type | varchar | nullable |
| tenant_id | bigint | nullable |
| created_at, updated_at | timestamptz | |

## Chat (Chatify)

### chatify_message
| Column | Type | Notes |
|---|---|---|
| id | bigint PK | |
| from_id | bigint | FK user |
| to_id | bigint | FK user |
| body | text | |
| seen | boolean | default false |
| created_at, updated_at | timestamptz | |

### chatify_favorite
| Column | Type | Notes |
|---|---|---|
| user_id | bigint | FK user |
| favorite_id | bigint | FK user |
PK (user_id, favorite_id).
- All polymorphic relations standardized to `entity_id` + `entity_type` (replacing `*_id`/`*_type` and `optionable_*`).
- No framework-specific columns (no morphs helpers); explicit columns.
- JSON columns stored as `text`/`jsonb` (Postgres) for flexible config.
- Soft deletes on all mutable entities.
- Tenant scoping on every table for multi-tenancy.
- Audit fields (`created_by`, `updated_by`) on all tables.
