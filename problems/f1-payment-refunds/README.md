# Payment Ledger · Feature Extension F1

> **Self-authored feature-extension exercise (not an original interview question).**
> The starter code is healthy: recording payments and read-side queries already work, and `mvn test` is green. Your job is to add functionality to an existing codebase without breaking current behaviour.

> **参考答案（Reference answer）**：完整参考实现、实现要点、可直接运行的验收测试和 60 秒口述已同步到仓库根 README 的 [§2.19 功能扩展练习：F1](../../README.md#219--功能扩展练习f1-支付账本部分退款)。建议先独立完成并写出自己的测试，再对照答案。

Java 17 · JUnit 5 · AssertJ · integer cents (`long`)

## Why this exercise exists

The current assessment screenshot says Real-World Coding requires **debugging and adding functionality to an existing codebase**. R1–R11 mostly start from an implementation that already has a defect. F1 starts from a working baseline so you can practise a different workflow: understand existing contracts, write failing tests for a new feature, implement it, and keep all old tests green.

## What already works

The API lives in `com.example.refunds.PaymentLedger`.

```java
PaymentLedger ledger = new PaymentLedger();
ledger.record(new Payment("pay-1", "merchant-a", 10_000)); // 100.00 in cents

ledger.getPayment("pay-1");                 // the stored Payment
ledger.capturedCentsFor("merchant-a");      // gross captured: 10_000
ledger.refundsFor("pay-1");                 // empty list on a fresh ledger
ledger.refundedCentsFor("pay-1");           // 0
ledger.netCapturedCentsFor("merchant-a");   // captured minus refunds: 10_000
```

- `Payment` requires non-blank `paymentId` / `merchantId` and a positive `capturedCents`.
- `record(...)` rejects a duplicate payment ID with `IllegalArgumentException` and leaves the original unchanged.
- Unknown-payment lookups (`getPayment`, `refundsFor`, `refundedCentsFor`) throw `NoSuchElementException`.
- Merchant totals return zero for an unknown merchant. `capturedCentsFor` is the gross total; `netCapturedCentsFor` subtracts refunds belonging to that merchant's payments.

## Your task

Implement:

```java
public Refund refund(String refundId, String paymentId, long amountCents)
```

The current method throws `UnsupportedOperationException`. A refund is a `Refund(refundId, paymentId, amountCents)` record using integer cents. Both full and partial refunds are allowed, and one payment may have several partial refunds.

### Acceptance rules

1. **Validate input.** A null/blank `refundId` or `paymentId`, or `amountCents <= 0`, throws `IllegalArgumentException` first. For a new refund ID, an unknown `paymentId` throws `NoSuchElementException`. Failed calls must leave all state unchanged.
2. **Do not over-refund.** A new valid refund must not exceed `capturedCents - already refunded cents` for that payment. If it does, throw `IllegalArgumentException`, change nothing, and do not reserve its `refundId`.
3. **Accept valid refunds.** On success, record the refund and return it. Multiple partial refunds are allowed; refunds may total the full captured amount, but never exceed it. Amounts are in `long` cents — avoid floating-point arithmetic.
4. **Retry idempotently.** Refund IDs are unique across the whole ledger. Repeating a previously **successful** call with the same `refundId`, `paymentId` and `amountCents` returns the original refund and does not add another record or change any amount. This must still succeed after the payment has become fully refunded.
5. **Reject conflicting reuse.** After basic input validation, if a previously accepted `refundId` is reused with a different `paymentId` or a different positive `amountCents`, throw `IllegalStateException` and change nothing. This conflict applies even if the other payload would otherwise be a valid refund or the payment is already fully refunded.
6. **Keep queries consistent.** `refundsFor(paymentId)` returns only that payment's accepted refunds in acceptance order and is unmodifiable. `refundedCentsFor(paymentId)` is their sum. `netCapturedCentsFor(merchantId)` is gross captured minus accepted refunds for that merchant's payments. Other payments and merchants must be unaffected.
7. **Preserve existing behaviour.** Existing return values, validations, gross totals and exception types must keep working; do not weaken or delete baseline tests.

Out of scope: persistence, REST, currency conversion, interest, chargebacks and multi-currency. The existing ledger is an in-memory, single-threaded exercise; thread safety is **not required**, but you may discuss how you would make concurrent retries safe as a follow-up.

## Build and test

```bash
mvn test
```

Baseline does not test refunds yet and passes on the starter code. Your own new tests for the rules above should fail before implementation and pass afterwards.

## Suggested 30-minute workflow

1. 3–5 min: read `PaymentLedger`, `Payment`, `Refund` and the baseline tests; run `mvn test`.
2. 5 min: restate the contract and list examples, including retry after full refund and conflicting reuse.
3. 5–10 min: write failing tests for the new feature before touching the implementation.
4. 10–15 min: implement `refund` and any private helpers. Do not change existing method signatures.
5. 3–5 min: run all tests and explain your idempotency-key scope, error strategy and compatibility trade-offs.

## Self-check cases to pin with tests

- Record one payment of 10,000 cents; refund 3,000 then 7,000 → both accepted, refunded total 10,000, net for that merchant 0.
- Refund 3,000 again with the same `refundId` after full refund → same refund returned, still two entries, balances unchanged.
- Reuse that `refundId` with amount 2,000, or with another payment's ID → `IllegalStateException`, no state change.
- After a 7,000 refund on a 10,000 payment, requesting 3,001 with a fresh ID → `IllegalArgumentException`, no record added; the same ID can later be used for a valid 3,000 refund.
- A second merchant's payment and totals are unchanged by refunds on the first merchant.
- Returned `refundsFor(...)` list cannot be modified by the caller.

## 中文说明

**练习类型**：功能扩展（自编，不是原始面经题）。起始代码可正常工作，`mvn test` 全绿；只有新入口 `PaymentLedger.refund(...)` 尚未实现。它专门对应截图中 “adding functionality to an existing codebase” 的要求，区别于 R1–R11 大多先修 bug 的练习。

**任务**：为已有支付账本增加全额/部分退款。金额统一用整数分 `long`。

**验收要点**：

- 非法参数抛 `IllegalArgumentException`；支付不存在抛 `NoSuchElementException`；任何失败都不能留下部分修改。
- 新退款金额不能超过“已支付金额 − 已成功退款金额”，否则抛 `IllegalArgumentException`，不占用该退款 ID；允许多次部分退款直到刚好退完。
- 同一 `refundId` 已成功处理后，用相同参数重试必须返回原退款，不重复入账；即使该支付已经退完也要保持幂等。
- 通过基本输入校验后，已存在的 `refundId` 被用于不同 `paymentId` 或不同的正数金额时抛 `IllegalStateException`，状态不变。退款 ID 的作用域是整个账本，不是单个支付。
- `refundsFor` 仅返回该支付的退款、按受理顺序、不可修改；`refundedCentsFor` 与 `netCapturedCentsFor` 必须准确反映成功退款；不得影响其他支付或商户，也不得破坏已有接口与测试。

**不在范围**：数据库持久化、REST 接口、币种转换、利息/拒付、多币种；本练习只要求单线程功能正确，并发幂等可作为进阶追问。建议先写 failing tests，再实现并跑全量回归。

## Variant exercise V4 — concurrent refunds

Self-authored GCB5 variant, to attempt after the single-threaded F1 reference is green. Full reference change, concurrent acceptance tests and oral answers: root README §2.19, **V4**.

Make the ledger safe for concurrent refunds:

- For one 10,000-cent payment, eight threads each try to refund 6,000 cents with distinct refund IDs, released at the same instant → exactly one succeeds, the other seven fail with `IllegalArgumentException`, total refunded is 6,000 and net captured for the merchant is 4,000.
- Eight concurrent retries with the same `refundId`, payment and amount → all return the same original refund, only one refund is stored and the amount is deducted once.
- Conflict reuse, validation and over-refund rules from F1 still hold; no failed call changes state.
- Existing single-threaded tests remain green, including unmodifiable ordered `refundsFor`, and reads after concurrent writes observe the committed totals.

## 变体练习 V4（并发退款不超退）

在 F1 单线程参考实现全绿后，把退款写路径做成线程安全：同一笔 10,000 分支付上，8 个线程各用不同退款 ID 同时退 6,000 分，只能 1 个成功、其余抛 `IllegalArgumentException`、总退款 6,000、商户净额 4,000；8 个线程用同一退款 ID 并发重试，全部返回同一笔退款且只记一次。原有参数校验、冲突、超额、有序不可变查询与旧测试全部保持。完整参考改动、并发验收测试和中英文口述见根 README §2.19 的 **V4**。
