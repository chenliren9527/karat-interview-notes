# Policy Admin Service

> **练习类型：功能补齐 · 软删除 + 审计。** 对应当前 GCB5 口径中的 *adding functionality to an existing codebase*：在已有管理服务上补齐可审计删除。它从 failing tests 出发，不属于全绿基线；从健康基线开始的功能扩展见 F1、F2。

Administrative operations for policies, used by the internal back office.

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (in-memory, per run)

## Domain

- `policy` — tenant, status, optional `deleted_at`.
- `audit_log` — policy id, action, actor, timestamp.

## Service

- `list(tenantId)` — policies of a tenant; deleted policies are excluded.
- `deletePolicy(id, actor)` — soft-deletes the policy (`deleted_at`) and appends an audit entry.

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

Background and a longer walkthrough: [main notes](../../README.md) §2.13.

## 中文说明

**题意**：保单删除要可审计。

**要求**：删除是软删除并写一条审计；列表不返回已删除记录；重复删除应幂等。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- delete the same policy twice → one audit row, no duplicate.
