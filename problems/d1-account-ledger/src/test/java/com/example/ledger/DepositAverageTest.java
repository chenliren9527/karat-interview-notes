package com.example.ledger;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * average DEPOSIT amount per account.
 */
class DepositAverageTest {

    @Test
    void averagesOnlyThatAccountsDepositEntries() {
        AccountLedger ledger = new AccountLedger();
        ledger.openAccount(new Account("a", "Ada"));
        ledger.openAccount(new Account("b", "Grace"));
        ledger.openAccount(new Account("c", "Linus"));
        ledger.deposit("a-1", "a", 1_000);
        ledger.deposit("a-2", "a", 1_001);
        ledger.deposit("a-3", "a", 1_001);
        ledger.withdraw("a-w", "a", 400);
        ledger.deposit("b-1", "b", 9_999);

        assertThat(ledger.averageDepositCents("a")).isEqualTo(new BigDecimal("1000.67"));
        assertThat(ledger.averageDepositCents("b")).isEqualTo(new BigDecimal("9999.00"));
        assertThat(ledger.averageDepositCents("c")).isEqualTo(new BigDecimal("0.00"));
        assertThat(ledger.balanceCents("a")).isEqualTo(2_602);
        assertThat(ledger.balanceCents("b")).isEqualTo(9_999);
    }

    @Test
    void roundsAnExactHalfCentUpAtTwoDecimals() {
        AccountLedger ledger = new AccountLedger();
        ledger.openAccount(new Account("a", "Ada"));
        ledger.deposit("d-0", "a", 101);
        for (int i = 1; i < 200; i++) {
            ledger.deposit("d-" + i, "a", 100);
        }

        // 20,001 / 200 = 100.005 cents; HALF_UP gives 100.01, not HALF_EVEN's 100.00.
        assertThat(ledger.averageDepositCents("a")).isEqualTo(new BigDecimal("100.01"));
    }

    @Test
    void unknownAccountIsRejected() {
        AccountLedger ledger = new AccountLedger();

        assertThatThrownBy(() -> ledger.averageDepositCents("missing"))
                .isInstanceOf(NoSuchElementException.class);
    }
}
