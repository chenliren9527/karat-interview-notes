# Payments Service

Internal service that records card payments for partner-facing APIs.

Spring Boot 3.3 · Java 17 · Spring Data JPA · H2 (in-memory, per run)

## API

```
POST /payments
X-Tenant-Id: t1
Idempotency-Key: 7f3a-4c1e
Content-Type: application/json

{"orderId": "ord-1", "amount": 10.00}
```

`201 Created` returns the stored payment:

```json
{"id": 1, "tenantId": "t1", "orderId": "ord-1", "idempotencyKey": "7f3a-4c1e", "amount": 10.00, "status": "SUCCESS", "createdAt": "2026-01-01T00:00:00Z"}
```

Both headers are required; `amount` is a decimal with two places.

## Idempotency contract

`(tenant_id, idempotency_key)` identifies one logical request. The service must:

- return the original payment when a key is retried with the same payload;
- return `409 Conflict` when a key is reused with a different amount or a
  different `orderId`, without overwriting the original record;
- deduplicate concurrent retries so the same key produces exactly one payment,
  backed by a database unique constraint on `(tenant_id, idempotency_key)`.

The key must be persisted with the payment, not kept only in memory.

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
The schema is managed by `schema.sql` (`ddl-auto: none`), so tests start from a clean database on every run.

## Layout

```
src/main/java/com/example/payments/
├── PaymentApplication.java
├── api/PaymentController.java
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

## Conventions

- Every request carries `X-Tenant-Id`; queries are expected to be tenant-scoped.
- `Idempotency-Key` is supplied by the caller per logical request.
- Money is `BigDecimal` with scale 2; status is an enum (`PENDING`, `SUCCESS`, `FAILED`).
- Public API changes need to stay backward compatible; no breaking changes to request/response shapes.
