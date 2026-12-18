# Transactions Average · Variant V1 (standalone runnable)

> **Self-authored GCB5 variant, not an original interview question.** This is a healthy post-R2-fix baseline: the original R2 tests are green. Only the V1 tests fail.

Java 17 · Spring Boot 3.3 · Spring Data JPA · H2 · Maven

## Your task

`averagePerCustomer` currently finds that customer's transactions (original R2 bug already fixed) and averages **all** of them. New business rule: include only `COMPLETED` transactions for that customer, in both numerator and denominator. A customer with no `COMPLETED` transactions returns `0`, even if the customer has `FAILED` rows. Keep `list()` and two-decimal `HALF_UP` rounding unchanged.

Run `mvn test` to see the failing `V1AcceptanceTest`. The existing `TransactionServiceTest` must stay green. The implementation stub/healthy baseline is under `src/main/java`; do not weaken the failing acceptance tests.

## Reference answer and oral practice

Full reference implementation, complete tests, boundary notes and Chinese/English oral answers: root README **§2.7, V1**. Recommended oral time: 60 seconds. This standalone project is also the second stage of mock M1 in root README §4.1–§4.2.

## 中文说明

这是 R2 父题已修复后的健康基线，原 `TransactionServiceTest` 全绿，只有新增的 `V1AcceptanceTest` 失败。你的任务是把按客户求均值改为只统计该客户的 `COMPLETED` 交易，分子分母都只算成功笔数；无成功交易或只有 `FAILED` 返回 `0`，`list()` 与两位 `HALF_UP` 不变。运行 `mvn test` 即可直接做题；完整答案、验收复盘和中英文口述见根 README §2.7 的 V1。
