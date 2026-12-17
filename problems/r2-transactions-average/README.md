# Transactions Service

> **练习类型：修 bug · 聚合范围。** 对应当前 GCB5 口径中的 *debugging*：修复已有读接口按客户计算均值时的错误。起始测试有预期失败项。

Read API for customer transactions, used by the account overview page.

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (in-memory, per run)

## Domain

A `txn` row is one posted transaction: customer, amount (scale 2), status
(`COMPLETED` / `FAILED`), created time.

## Service

- `list()` — all transactions (the overview page uses it today).
- `averagePerCustomer(customerId)` — average amount for one customer, rounded
  to 2 decimals; `0` when the customer has no transactions. Status is not
  filtered today: decide whether `FAILED` belongs in the average and pin it
  with a test.

## Run

```bash
mvn spring-boot:run
```

## Test

```bash
mvn test
```

## Configuration

`src/main/resources/application.yml` points at an in-memory H2 database.
The schema is managed by `schema.sql` (`ddl-auto: none`).

## Layout

```
src/main/java/com/example/transactions/
├── TransactionsApplication.java
├── domain/Transaction.java
├── domain/TransactionStatus.java
├── repo/TransactionRepository.java
└── service/TransactionService.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.7.

## 中文说明

**题意**：交易列表的平均交易额按客户计算。

**要求**：均值只统计该客户的交易；客户没有交易时返回 0；除不尽按 2 位小数四舍五入。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- a customer with no transactions while another customer has some → `0`, not a global average.

## Variant exercise V1 — completed transactions only

Self-authored GCB5 variant, to attempt after the original R2 fix. Full reference code, acceptance tests and oral answers: root README §2.7, **V1**.

Change the business rule: `averagePerCustomer(customerId)` must average only that customer's `COMPLETED` transactions. The denominator is the count of that customer's `COMPLETED` transactions only.

- A customer with no `COMPLETED` rows returns `0`, even when that customer has `FAILED` rows.
- A customer with only `FAILED` rows must not borrow another customer's average or a global average.
- Keep `list()` and the existing successful behaviour unchanged; keep two-decimal `HALF_UP` rounding.
- First pin the rule with tests: e.g. A has `10.00 COMPLETED`, `20.00 COMPLETED`, `91.00 FAILED` → average `15.00`, not `40.33`; B has only `FAILED` → `0`.

Implementation scope: use the repository's customer-and-status query rather than loading all transactions; business rationale and trade-offs are in the root reference answer.

## 变体练习 V1（仅统计成功交易）

在完成 R2 原题后，把 `averagePerCustomer` 的业务口径改为：只统计该客户 `COMPLETED` 的交易，分母也只算该客户的 `COMPLETED` 笔数。没有成功交易（含只有 `FAILED`）时返回 `0`；`list()`、两位小数 `HALF_UP` 等原有行为保持不变。先写测试固定“失败交易不计入”的口径，再改查询。完整参考实现、验收测试与中英文口述见根 README §2.7 的 **V1**。
