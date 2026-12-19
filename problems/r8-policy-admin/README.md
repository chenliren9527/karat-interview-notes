# Policy Admin Service

Administrative operations for policies, used by the internal back office.

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (in-memory, per run)

## Domain

- `policy` — tenant, status, optional `deleted_at`.
- `audit_log` — policy id, action, actor, timestamp.

## Service

- `list(tenantId)` — policies of a tenant; deleted policies are excluded.
- `deletePolicy(id, actor)` — soft-deletes the policy (`deleted_at`) and appends
  an audit entry. Deleting an already-deleted policy is idempotent and must not
  create a second audit entry.

## Run

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```

## Configuration

H2 in-memory; schema in `schema.sql` (`ddl-auto: none`).

## Layout

```
src/main/java/com/example/policyadmin/
├── PolicyAdminApplication.java
├── domain/{Policy,AuditEntry}.java
├── repo/{PolicyRepository,AuditEntryRepository}.java
└── service/PolicyAdminService.java
```
