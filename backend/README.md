# EIM Backend

Multi-tenant form builder & management system. Spring Boot 4 + Kotlin + PostgreSQL + MinIO + JWT auth.

## Requirements

- Java 21, Maven wrapper included (`mvnw` / `mvnw.cmd`)
- External PostgreSQL 16 and MinIO/S3 (connection details via env vars — compose only runs the app)

## Quick start

```bash
# external infra: point DB_*/MINIO_* env vars (or .env) at your servers,
# then run the app locally
./mvnw spring-boot:run                          # http://localhost:8080

# or as a container (reads backend/.env automatically — copy .env.example to .env first)
docker compose up --build
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Project layout

```
src/main/kotlin/com/example/eim/
├── config/       SecurityConfig (JWT), TenantContext, TenantFilter,
│                 TenantSchemaDataSource, DataSourceConfig, OpenApiConfig,
│                 ApiExceptionHandler, SecurityUtils
├── model/
│   ├── public/   user, user_tenant, landlord_tenant, RBAC tables
│   └── domain/   operational tables (tenant schemas)
├── repo/         Spring Data JPA repositories
├── service/      AuthService, TenantService, FileService, CrudService(+impls)
├── web/          REST controllers
├── storage/      MinIO client config
└── bootstrap/    TenantSchemaInitializer (provisions schemas at startup)
```

## Multi-tenancy

- `public` schema holds `landlord_tenant` (registry), `user` (with `active_tenant_id`), `user_tenant` memberships, and RBAC tables.
- Each tenant gets schema `tenant_<landlord_tenant.id>`. `TenantService.provisionSchema` creates it and clones table structures with `CREATE TABLE ... (LIKE public.<table> INCLUDING ALL)`.
- `TenantSchemaDataSource` sets `search_path` to `<tenant_schema>, public` on every JDBC connection, based on `TenantContext`.
- `TenantFilter` resolves the tenant per request from:
  1. `X-Tenant-Id` header (explicit override), then
  2. the JWT `tid` claim, then
  3. `public` schema.
- Switch tenants via `POST /api/auth/switch-tenant?tenantId=` → returns a new JWT.

## Authentication

JWT (HS256, symmetric secret via `JWT_SECRET`).

| Endpoint | Description |
|---|---|
| `POST /api/auth/register` | `{name, email, password, tenantName?}` — `tenantName` provisions a tenant + schema; sends welcome email |
| `POST /api/auth/login` | `{email, password}` → token, or `{requiresTwoFactor: true}` when 2FA is on |
| `POST /api/auth/login/2fa` | `{email, otp}` → token (second step of 2FA login) |
| `POST /api/auth/forgot-password` | `{email}` → emails a 6-digit OTP (always 202, no enumeration) |
| `POST /api/auth/reset-password` | `{email, otp, newPassword}` → resets password |
| `POST /api/auth/2fa/setup` | (auth) emails an OTP to enable 2FA |
| `POST /api/auth/2fa/confirm?otp=` | (auth) verifies OTP, enables 2FA |
| `POST /api/auth/2fa/disable` | (auth) disables 2FA |
| `POST /api/auth/switch-tenant?tenantId=` | new token scoped to another tenant |
| `GET /api/auth/me` | current JWT claims |

**Email OTP**: 6-digit codes, 10-minute TTL, single-use, max 5 attempts (stored in `otp` table). SMTP configured via `MAIL_*` env vars — defaults target a local Mailpit/MailHog on `:1025`; set `MAIL_ENABLED=false` to log-and-skip in dev.

All `/api/**` endpoints except `/api/auth/**` require `Authorization: Bearer <token>`.

## API reference

Standard CRUD on every resource: `GET` list, `GET /{id}`, `POST`, `PUT /{id}` (full replace), `DELETE /{id}` (soft delete).

| Group | Base path | Entities |
|---|---|---|
| Auth | `/api/auth` | register, login, switch-tenant, me |
| Tenants (registry) | `/api/tenants` | landlord_tenant |
| Users | `/api/users` | user (public schema) |
| Form categories | `/api/form-categories` | form_category |
| Forms | `/api/forms` | form (`?categoryId=` filter) |
| Input types | `/api/input-types` | input_type (`?parentId=` filter) |
| Inputs | `/api/inputs` | input (`?formId=` filter) |
| Options | `/api/options` | option (`?entityId=&entityType=` filter) |
| Form responses | `/api/form-responses` | form_response (`?formId=` filter) |
| Input responses | `/api/input-responses` | input_response (`?formResponseId=` filter) |
| Reports | `/api/reports` | report (`?formId=` filter) |
| Organization | `/api/{branches,departments,positions,cities,countries,towns,tenant-records}` | org hierarchy |
| Content | `/api/{posts,reactions,shortcuts,navigations,apps,language-lines}` | social/nav/i18n |
| System | `/api/{configs,approvals,accounts,transactions,blockchain-transactions,notifications}` | config, approvals, accounting |
| Chat | `/api/chat/messages`, `/api/chat/favorites` | chatify |
| Files | `/api/files` | MinIO-backed polymorphic files |
| Read-only | `/api/{activity-logs,jobs,failed-jobs}` | audit & queue tables |

### Files

```bash
curl -X POST localhost:8080/api/files \
  -H "Authorization: Bearer <token>" \
  -F "file=@doc.pdf" -F "entityType=Form" -F "entityId=1"

curl localhost:8080/api/files/1/download -H "Authorization: Bearer <token>" -o doc.pdf
```

## Configuration

`src/main/resources/application.properties` — all values env-overridable:

| Variable | Default | Purpose |
|---|---|---|
| `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` | jdbc:postgresql://localhost:5432/eim | datasource |
| `JWT_SECRET` | change-me… | HS256 signing key (≥32 chars) |
| `JWT_ACCESS_TOKEN_MINUTES` | 60 | token TTL |
| `MINIO_ENDPOINT` / `MINIO_ACCESS_KEY` / `MINIO_SECRET_KEY` / `MINIO_BUCKET` / `MINIO_SECURE` | localhost:9000 / minioadmin | object storage |
| `MAIL_HOST` / `MAIL_PORT` / `MAIL_USERNAME` / `MAIL_PASSWORD` / `MAIL_FROM` / `MAIL_ENABLED` | localhost:1025 / noreply@eim.local / true | SMTP email |
| `CORS_ALLOWED_ORIGINS` | localhost:3000,5173,8080 | comma-separated allowed origins (patterns supported) |
| `TENANT_SCHEMA_PREFIX` / `TENANT_DEFAULT_SCHEMA` | `tenant_` / `public` | schema naming |
| `DDL_AUTO` | `update` | Hibernate DDL mode |

## Conventions

- Polymorphic relations: `entity_id` + `entity_type` columns (per `schema.md`).
- JSON payloads stored as `jsonb`, exposed as `String` fields.
- Soft delete via `deleted_at`; audit columns `created_by`/`updated_by`/`created_at`/`updated_at` on mutable tables.
- `CrudService.update` does a full property copy (PUT semantics — nulls overwrite).

## Notes / limitations

- `ddl-auto=update` creates all tables in `public` for local dev; production should run migrations per tenant schema.
- Tenant schemas are provisioned by cloning public table structures; schema drift between tenants is not managed yet.
- RBAC permissions are modeled (tables + endpoints) but not yet enforced in `SecurityConfig`.
