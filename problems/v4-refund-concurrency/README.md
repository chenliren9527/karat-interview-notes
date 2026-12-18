# Payment Ledger · Variant V4 concurrent refunds (standalone runnable)

> **Self-authored GCB5 variant, not an original interview question.** This project starts from the working single-threaded F1 reference: both original `PaymentLedgerTest` and F1 `RefundAcceptanceTest` are green. The new `V4ConcurrencyAcceptanceTest` fails or destabilises the ledger under concurrent writes until you make it thread-safe.

Java 17 · JUnit 5 · AssertJ · Maven

## Your task

Make `PaymentLedger` safe for the F1 refund API under concurrent writes without changing the public API or single-threaded rules:

- One payment of 10,000 cents, eight threads each simultaneously request a 6,000-cent refund with **distinct** refund IDs → exactly one succeeds, seven fail with `IllegalArgumentException`, total refunded is 6,000 and the merchant's net captured is 4,000.
- Eight threads concurrently retry the **same** `refundId`, same payment and same amount → all receive equal refund records, only one is stored, and the amount is deducted once.
- Validation, conflict reuse, over-refund protection, ordered unmodifiable `refundsFor`, gross and net totals remain as in F1.
- After worker futures complete, queries observe committed totals. No failed call leaves partial state.

Run `mvn test`: existing tests are the green baseline; `V4ConcurrencyAcceptanceTest` is the target. In production across multiple instances, database transactions/row locks/optimistic versions and unique constraints replace in-process locking.

## Reference answer and oral practice

The exact thread-safety change (one monitor protecting the compound idempotency/balance/write operation), complete concurrent acceptance test and Chinese/English oral answers: root README **§2.19, V4**. Recommended oral time: 60 seconds. Also used as the advanced option in the one-week plan.

## 中文说明

起始代码是 F1 单线程参考实现，原有两组测试全绿；新增并发验收测试会暴露竞态。请让同一账本的并发退款安全：8 个不同 ID 各退 6,000 只能 1 个成功、其余超额失败、净额为 4,000；8 个同 ID 重试全部返回同一笔退款且只扣一次。检查幂等、余额和写入必须在一个临界区，所有公开读写保持原语义。运行 `mvn test` 可直接做题，完整参考改动与中英文口述见根 README §2.19 的 V4。
