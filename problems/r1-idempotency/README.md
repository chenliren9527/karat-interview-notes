# Payments Service

> **练习类型：修 bug · 幂等/重复扣款。** 对应当前 GCB5 口径中的 *debugging*：在已有支付服务上定位并修复重复入账。起始测试有预期失败项；纯新增功能练习见 F1。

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

## Known issues

- Partner retries are not deduplicated yet; duplicate charges have been reported (PAY-142).

Background and a longer walkthrough: [main notes](../../README.md) §2.6.

## 中文说明

**题意**：支付接口在客户端/网关重试时不能重复扣款。

**要求**：同一 `(tenant_id, Idempotency-Key)` 只产生一条支付记录；同 key 不同金额返回 409；并发重试也只留一条。

## Regression test exercise

After the suite is green, add one test that would fail if the fix were removed:

- eight threads with the same key → exactly one row and one id.

## Concurrency test

Sequential retries are the easy case. The one that matters is concurrent retries:

```java
@Test
void concurrentRetriesCreateOnePayment() throws Exception {
    int threads = 8;
    ExecutorService pool = Executors.newFixedThreadPool(threads);
    CountDownLatch start = new CountDownLatch(1);
    List<Future<Payment>> futures = new ArrayList<>();

    try {
        for (int i = 0; i < threads; i++) {
            futures.add(pool.submit(() -> {
                start.await();
                return service.charge("t1", "ord-1", "key-1", new BigDecimal("10.00"));
            }));
        }
        start.countDown();

        Long firstId = null;
        for (Future<Payment> future : futures) {
            Payment payment = future.get(15, TimeUnit.SECONDS);
            if (firstId == null) firstId = payment.getId();
            assertThat(payment.getId()).isEqualTo(firstId);
        }
        assertThat(repo.count()).isEqualTo(1);
    } finally {
        pool.shutdownNow();
    }
}
```
