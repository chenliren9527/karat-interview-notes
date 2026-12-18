package com.example.refunds;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RefundAcceptanceTest {

    private PaymentLedger ledger;

    @BeforeEach
    void setUp() {
        ledger = new PaymentLedger();
        ledger.record(new Payment("pay-1", "merchant-a", 10_000));
        ledger.record(new Payment("pay-2", "merchant-a", 5_000));
        ledger.record(new Payment("pay-3", "merchant-b", 8_000));
    }

    @Test
    void acceptsPartialRefundsUntilFullyRefunded() {
        Refund first = ledger.refund("r-1", "pay-1", 3_000);
        Refund second = ledger.refund("r-2", "pay-1", 7_000);

        assertThat(first).isEqualTo(new Refund("r-1", "pay-1", 3_000));
        assertThat(ledger.refundsFor("pay-1")).containsExactly(first, second);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(10_000);
        assertThat(ledger.capturedCentsFor("merchant-a")).isEqualTo(15_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(5_000);
        assertThat(ledger.refundedCentsFor("pay-2")).isZero();
        assertThat(ledger.netCapturedCentsFor("merchant-b")).isEqualTo(8_000);
    }

    @Test
    void retryReturnsOriginalWithoutDuplicatingEvenWhenFullyRefunded() {
        Refund original = ledger.refund("r-1", "pay-1", 10_000);

        Refund retried = ledger.refund("r-1", "pay-1", 10_000);

        assertThat(retried).isEqualTo(original);
        assertThat(ledger.refundsFor("pay-1")).containsExactly(original);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(10_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(5_000);
    }

    @Test
    void rejectsReusingRefundIdWithDifferentPayload() {
        Refund original = ledger.refund("r-1", "pay-1", 3_000);

        assertThatThrownBy(() -> ledger.refund("r-1", "pay-1", 2_000))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "pay-2", 3_000))
                .isInstanceOf(IllegalStateException.class);

        assertThat(ledger.refundsFor("pay-1")).containsExactly(original);
        assertThat(ledger.refundsFor("pay-2")).isEmpty();
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(12_000);
    }

    @Test
    void rejectsOverRefundAndDoesNotReserveId() {
        ledger.refund("r-1", "pay-1", 7_000);

        assertThatThrownBy(() -> ledger.refund("r-2", "pay-1", 3_001))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(ledger.refundsFor("pay-1")).hasSize(1);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(7_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(8_000);

        Refund accepted = ledger.refund("r-2", "pay-1", 3_000);
        assertThat(accepted.amountCents()).isEqualTo(3_000);
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(5_000);
    }

    @Test
    void validatesInputsAndUnknownPaymentWithoutMutation() {
        assertThatThrownBy(() -> ledger.refund(null, "pay-1", 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund(" ", "pay-1", 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", null, 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "", 100)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "pay-1", 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "pay-1", -5)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.refund("r-1", "missing", 100)).isInstanceOf(NoSuchElementException.class);

        assertThat(ledger.refundedCentsFor("pay-1")).isZero();
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(15_000);
        assertThat(ledger.refundsFor("pay-1")).isEmpty();
        assertThat(ledger.refund("r-1", "pay-1", 100)).isNotNull();
    }

    @Test
    void refundsForIsUnmodifiableAndOrdered() {
        ledger.refund("r-2", "pay-1", 200);
        ledger.refund("r-1", "pay-1", 100);
        ledger.refund("r-3", "pay-1", 300);

        List<Refund> refunds = ledger.refundsFor("pay-1");
        assertThat(refunds).extracting(Refund::refundId).containsExactly("r-2", "r-1", "r-3");
        assertThatThrownBy(() -> refunds.add(new Refund("r-4", "pay-1", 1)))
                .isInstanceOf(UnsupportedOperationException.class);
        assertThat(ledger.refundedCentsFor("pay-1")).isEqualTo(600);
    }
}
