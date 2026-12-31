# EIM Backend

Multi-tenant form builder & management system. Spring Boot 4 + Kotlin + PostgreSQL + MinIO.

## Layout

- `config/` — security (JWT), tenant resolution, tenant-aware DataSource, OpenAPI, error handling
- `model/public/` — `user`, `user_tenant`, `landlord_tenant`, RBAC tables (live in `public` schema)
- `model/domain/` — operational tables (live in per-tenant schemas)
- `repo/`, `service/`, `web/` — repositories, services, REST controllers
- `storage/` — MinIO client config
- `bootstrap/` — tenant schema provisioning at startup

## Multi-tenancy

- `public` schema holds landlords (`landlord_tenant`), users (`user`), `user_tenant` memberships and RBAC.
- Each tenant gets schema `tenant_<landlord_tenant.id>`; `TenantService.provisionSchema` clones table structures (`LIKE public.<table> INCLUDING ALL`).
- `TenantSchemaDataSource` sets `search_path` to `<tenant_schema>, public` per JDBC connection based on `TenantContext`, populated by `TenantFilter` from the `X-Tenant-Id` header or the JWT `tid` claim.
- Switch tenants via `POST /api/auth/switch-tenant?tenantId=`, which returns a new JWT.

## Auth

- `POST /api/auth/register` (optional `tenantName` provisions a tenant), `POST /api/auth/login`, `GET /api/auth/me`.
- JWT is HS256 symmetric — set `JWT_SECRET` (>= 32 chars) in production.
- All `/api/**` endpoints except `/api/auth/**` require `Authorization: Bearer <token>`.

## Files

- `POST /api/files` (multipart, optional `entityId`/`entityType`) uploads to MinIO and records a polymorphic `file` row.
- `GET /api/files/{id}/download`, `DELETE /api/files/{id}`.

## Run

```bash
cd demo
docker compose up -d postgres minio   # infra
./mvnw spring-boot:run                # app on :8080
```

Or everything at once: `docker compose up --build`.

- Swagger UI: http://localhost:8080/swagger-ui.html
- API docs: http://localhost:8080/v3/api-docs

## Config (`application.properties`)

DB_*, JWT_SECRET, MINIO_*, TENANT_SCHEMA_PREFIX, TENANT_DEFAULT_SCHEMA, DDL_AUTO — all overridable via env vars.

## Notes / limitations

- `ddl-auto=update` creates all tables in `public` for dev; production should use migrations per schema.
- `CrudService.update` does a full property copy (PUT semantics) — nulls overwrite.
- Polymorphic relations use `entity_id` + `entity_type` columns per `schema.md`.
- JSON columns are `jsonb` exposed as `String` fields.
