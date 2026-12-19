package com.example.refunds;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

class V4ConcurrencyAcceptanceTest {

    private static final int ROUNDS = 200;

    @Test
    void distinctRefundIdsCannotOverRefundUnderConcurrency() throws Exception {
        for (int round = 0; round < ROUNDS; round++) {
            assertOneSuccessfulRefund();
        }
    }

    private static void assertOneSuccessfulRefund() throws Exception {
        PaymentLedger ledger = new PaymentLedger();
        ledger.record(new Payment("pay-concurrent", "merchant-a", 10_000));

        int threads = 8;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Refund>> futures = new ArrayList<>();
        try {
            for (int i = 0; i < threads; i++) {
                final String refundId = "bulk-" + i;
                futures.add(pool.submit(() -> {
                    start.await();
                    return ledger.refund(refundId, "pay-concurrent", 6_000);
                }));
            }
            start.countDown();

            int succeeded = 0;
            int overRefunded = 0;
            for (Future<Refund> future : futures) {
                try {
                    Refund refund = future.get(15, TimeUnit.SECONDS);
                    assertThat(refund.amountCents()).isEqualTo(6_000);
                    succeeded++;
                } catch (ExecutionException e) {
                    assertThat(e.getCause()).isInstanceOf(IllegalArgumentException.class);
                    overRefunded++;
                }
            }

            assertThat(succeeded).isEqualTo(1);
            assertThat(overRefunded).isEqualTo(threads - 1);
            assertThat(ledger.refundsFor("pay-concurrent")).hasSize(1);
            assertThat(ledger.refundedCentsFor("pay-concurrent")).isEqualTo(6_000);
            assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(4_000);
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    void sameRefundIdConcurrentRetryIsIdempotent() throws Exception {
        for (int round = 0; round < 50; round++) {
            assertSameRefundIdRetryIsIdempotent();
        }
    }

    private static void assertSameRefundIdRetryIsIdempotent() throws Exception {
        PaymentLedger ledger = new PaymentLedger();
        ledger.record(new Payment("pay-retry", "merchant-b", 10_000));

        int threads = 8;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Refund>> futures = new ArrayList<>();
        try {
            for (int i = 0; i < threads; i++) {
                futures.add(pool.submit(() -> {
                    start.await();
                    return ledger.refund("same-id", "pay-retry", 4_000);
                }));
            }
            start.countDown();

            List<Refund> returned = new ArrayList<>();
            for (Future<Refund> future : futures) {
                returned.add(future.get(15, TimeUnit.SECONDS));
            }
            assertThat(returned).allMatch(new Refund("same-id", "pay-retry", 4_000)::equals);
            assertThat(ledger.refundsFor("pay-retry")).containsExactly(new Refund("same-id", "pay-retry", 4_000));
            assertThat(ledger.refundedCentsFor("pay-retry")).isEqualTo(4_000);
            assertThat(ledger.netCapturedCentsFor("merchant-b")).isEqualTo(6_000);
        } finally {
            pool.shutdownNow();
        }
    }
}
