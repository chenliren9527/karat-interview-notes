# Payment Ledger

In-memory ledger for captured payments and merchant settlement totals.
Java 17 · JUnit 5 · AssertJ · integer cents (`long`) · single-threaded.

## Current API

`PaymentLedger` records `Payment(paymentId, merchantId, capturedCents)` and exposes `getPayment`, `capturedCentsFor`, `netCapturedCentsFor`, `refundsFor`, `refundedCentsFor` and `record`. Existing Javadoc and tests define validation, duplicate-payment handling, unknown-entity exceptions and gross/net totals. Refunds are represented by `Refund(refundId, paymentId, amountCents)`.

## Feature request

Finance needs full and partial refunds against captured payments. Implement:

```java
public Refund refund(String refundId, String paymentId, long amountCents)
```

A payment may have several partial refunds, but accepted refunds can never exceed the captured amount. A null/blank `refundId` or `paymentId`, or `amountCents <= 0`, throws `IllegalArgumentException`; an unknown `paymentId` throws `NoSuchElementException`. Refund IDs are ledger-wide idempotency keys: a retry of an accepted request returns the original refund and must remain safe even after the payment is fully refunded; reusing an accepted ID with a different `paymentId` or amount throws `IllegalStateException`. A refund that would exceed the remaining captured amount throws `IllegalArgumentException`. Failed requests must not alter balances or reserve an ID. Refund queries remain ordered and unmodifiable, and net captured for the merchant reflects accepted refunds only. Existing behavior and public signatures must stay compatible.

Persistence, REST, currency conversion and interest are out of scope. The ledger itself is not required to be thread-safe.

No acceptance tests for `refund` are committed in this directory; add your own
tests for the rules above before implementing the method.

## Build and test

```bash
mvn test
```
