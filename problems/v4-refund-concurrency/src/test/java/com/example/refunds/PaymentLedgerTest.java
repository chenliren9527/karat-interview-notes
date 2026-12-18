package com.example.refunds;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Existing behaviour that must stay green before and after adding refunds.
 */
class PaymentLedgerTest {

    private PaymentLedger ledger;

    @BeforeEach
    void setUp() {
        ledger = new PaymentLedger();
    }

    @Test
    void recordsAndRetrievesAPayment() {
        Payment payment = new Payment("pay-1", "merchant-a", 10_000);

        ledger.record(payment);

        assertThat(ledger.getPayment("pay-1")).isEqualTo(payment);
    }

    @Test
    void grossCapturedTotalIncludesOnlyThatMerchantsPayments() {
        ledger.record(new Payment("pay-1", "merchant-a", 10_000));
        ledger.record(new Payment("pay-2", "merchant-a", 2_500));
        ledger.record(new Payment("pay-3", "merchant-b", 7_000));

        assertThat(ledger.capturedCentsFor("merchant-a")).isEqualTo(12_500);
        assertThat(ledger.capturedCentsFor("merchant-b")).isEqualTo(7_000);
        assertThat(ledger.capturedCentsFor("unknown")).isZero();
    }

    @Test
    void duplicatePaymentIdIsRejectedWithoutChangingExistingPayment() {
        Payment original = new Payment("pay-1", "merchant-a", 10_000);
        ledger.record(original);

        assertThatThrownBy(() -> ledger.record(new Payment("pay-1", "merchant-a", 99)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("pay-1");

        assertThat(ledger.getPayment("pay-1")).isEqualTo(original);
        assertThat(ledger.capturedCentsFor("merchant-a")).isEqualTo(10_000);
    }

    @Test
    void paymentAmountAndIdsAreValidated() {
        assertThatThrownBy(() -> new Payment("pay-1", "merchant-a", 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Payment(" ", "merchant-a", 100))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Payment("pay-1", null, 100))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void aNewPaymentHasNoRefundsAndNetEqualsGross() {
        ledger.record(new Payment("pay-1", "merchant-a", 10_000));
        ledger.record(new Payment("pay-2", "merchant-b", 4_000));

        assertThat(ledger.refundsFor("pay-1")).isEmpty();
        assertThat(ledger.refundedCentsFor("pay-1")).isZero();
        assertThat(ledger.netCapturedCentsFor("merchant-a")).isEqualTo(10_000);
        assertThat(ledger.netCapturedCentsFor("unknown")).isZero();
    }

    @Test
    void refundQueriesRejectUnknownPayments() {
        assertThatThrownBy(() -> ledger.getPayment("missing"))
                .isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> ledger.refundsFor("missing"))
                .isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> ledger.refundedCentsFor("missing"))
                .isInstanceOf(NoSuchElementException.class);
    }
}
