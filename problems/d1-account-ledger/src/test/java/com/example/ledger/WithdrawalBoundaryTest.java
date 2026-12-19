package com.example.ledger;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * withdrawals at the exact-balance boundary.
 */
class WithdrawalBoundaryTest {

    @Test
    void withdrawingExactlyTheAvailableBalanceSucceeds() {
        AccountLedger ledger = new AccountLedger();
        ledger.openAccount(new Account("a", "Ada"));
        ledger.deposit("d-1", "a", 10_000);

        LedgerEntry withdrawal = ledger.withdraw("w-1", "a", 10_000);

        assertThat(withdrawal.amountCents()).isEqualTo(10_000);
        assertThat(ledger.balanceCents("a")).isZero();
        assertThat(ledger.entriesFor("a"))
                .extracting(LedgerEntry::entryId)
                .containsExactly("d-1", "w-1");
        assertThatThrownBy(() -> ledger.withdraw("w-2", "a", 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(ledger.balanceCents("a")).isZero();
    }

    @Test
    void boundaryUsesTheRemainingBalanceAfterEarlierWithdrawals() {
        AccountLedger ledger = new AccountLedger();
        ledger.openAccount(new Account("a", "Ada"));
        ledger.deposit("d-1", "a", 10_000);
        ledger.withdraw("w-1", "a", 4_000);

        ledger.withdraw("w-2", "a", 6_000);

        assertThat(ledger.balanceCents("a")).isZero();
        assertThat(ledger.entriesFor("a"))
                .extracting(LedgerEntry::entryId)
                .containsExactly("d-1", "w-1", "w-2");
    }
}
