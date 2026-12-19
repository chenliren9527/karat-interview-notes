# Payment Ledger

Java 17 · JUnit 5 · AssertJ · Maven.

The ledger records captured payments and supports full or partial refunds with idempotent refund IDs, conflicting-payload detection, over-refund protection, immutable ordered refund views and merchant gross/net totals. Payments use integer cents (`long`).

## Concurrency requirement

Make `PaymentLedger` safe for concurrent callers without changing its public API or single-threaded rules:

- For one 10,000-cent payment, eight threads simultaneously request a 6,000-cent refund with distinct refund IDs. Exactly one succeeds; the other seven fail with `IllegalArgumentException`. Total refunded is 6,000 cents and merchant net captured is 4,000 cents.
- Eight threads concurrently retry the same refund ID, payment ID and amount. All receive equal refund records, only one refund is stored, and the amount is deducted once.
- Input validation, conflicting reuse, over-refund protection, ordered unmodifiable `refundsFor`, gross and net totals retain their contracts.
- After worker futures complete, queries observe committed totals. No failed call leaves partial state.

Persistence and multi-instance coordination are out of scope; the service must be correct for concurrent callers sharing one ledger instance.

## Build and test

```bash
mvn test
```
