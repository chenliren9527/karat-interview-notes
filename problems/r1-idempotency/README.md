# Payments Service

A small Spring Boot service that exposes a payment endpoint used by external partners.
It runs against an in-memory H2 database; the schema is in `src/main/resources/schema.sql`.

## Run the tests

```bash
mvn -q test
```

## The incident

Partners call `POST /payments` and retry when a call times out. Support has reports of
customers being charged twice for the same order. The failing test
`PaymentServiceTest#retryWithSameKeyCreatesOnePayment` reproduces it.

## What we need

- A retried request carrying the same `Idempotency-Key` must not create a second payment.
  It should return the original payment (same id).
- The same key used with a **different amount** must be rejected with **409 Conflict**;
  the original payment must not be overwritten.
- Concurrent retries (ten clients at once) must not produce duplicates.
- Keep the change minimal — existing behaviour and the public API must keep working.
- Add whatever tests you need to prove the above.

## The endpoint

```
POST /payments
X-Tenant-Id: t1
Idempotency-Key: 7f3a-...
Content-Type: application/json

{"orderId": "ord-1", "amount": 10.00}
```

## Layout

```
src/main/java/com/example/payments/
├── PaymentApplication.java
├── api/PaymentController.java     POST /payments
├── api/PaymentRequest.java
├── domain/Payment.java
├── domain/PaymentStatus.java
├── repo/PaymentRepository.java
└── service/PaymentService.java
src/main/resources/
├── application.yml
└── schema.sql
src/test/java/com/example/payments/
└── PaymentServiceTest.java
```
