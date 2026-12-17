# Policies Service

> **练习类型：修 bug · N+1 查询。** 对应当前 GCB5 口径中的 *debugging*：定位并消除已有保单列表接口的逐行查询，同时保持返回行为。起始测试有预期失败项。

Read API behind the policy list page. The page shows, for one tenant, each policy
with its customer's name.

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (in-memory, per run)

## Domain

- `policy` — tenant, customer id, status, created time.
- `customer` — name.

## Service

`PolicyService.getPolicies(tenantId)` returns `PolicyView(id, customerName, status)`
for every policy of the tenant. Customers are expected to exist; a missing
customer row is an error today.

## Run

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```

## Configuration

H2 in-memory; schema in `schema.sql` (`ddl-auto: none`). Hibernate statistics are
enabled in `application.yml` for diagnostics.

## Layout

```
src/main/java/com/example/policies/
├── PoliciesApplication.java
├── domain/{Customer,Policy}.java
├── repo/{CustomerRepository,PolicyRepository}.java
└── service/{PolicyService,PolicyView}.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.8.

## 中文说明

**题意**：保单列表要带客户名，但查询次数不能随保单数量增长。

**要求**：批量加载客户，查询次数不随 N 增长（目标 ≤ 2 条）。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- a policy whose customer row is missing → `UNKNOWN`, no exception.
