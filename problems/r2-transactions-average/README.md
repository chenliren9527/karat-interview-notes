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
