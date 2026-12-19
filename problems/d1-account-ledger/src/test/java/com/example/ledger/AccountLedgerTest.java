package com.example.ledger;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static com.example.ledger.EntryType.DEPOSIT;
import static com.example.ledger.EntryType.WITHDRAWAL;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Existing behaviour that must stay green throughout all three stages.
 */
class AccountLedgerTest {

    private AccountLedger ledger;

    @BeforeEach
    void setUp() {
        ledger = new AccountLedger();
    }

    @Test
    void opensAndRetrievesAnAccount() {
        Account account = new Account("acct-1", "Ada");

        assertThat(ledger.openAccount(account)).isEqualTo(account);
        assertThat(ledger.getAccount("acct-1")).isEqualTo(account);
        assertThat(ledger.balanceCents("acct-1")).isZero();
    }

    @Test
    void rejectsDuplicateAndInvalidAccounts() {
        ledger.openAccount(new Account("acct-1", "Ada"));

        assertThatThrownBy(() -> ledger.openAccount(new Account("acct-1", "Grace")))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Account(" ", "Ada"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> new Account("acct-2", null))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(ledger.getAccount("acct-1").ownerName()).isEqualTo("Ada");
    }

    @Test
    void depositIncreasesBalanceAndRecordsAnEntry() {
        ledger.openAccount(new Account("a", "Ada"));

        LedgerEntry entry = ledger.deposit("e-1", "a", 10_000);

        assertThat(entry).isEqualTo(new LedgerEntry("e-1", "a", DEPOSIT, 10_000));
        assertThat(ledger.balanceCents("a")).isEqualTo(10_000);
        assertThat(ledger.entriesFor("a")).containsExactly(entry);
    }

    @Test
    void partialWithdrawalsReduceBalanceAndEntriesStayInAcceptanceOrder() {
        ledger.openAccount(new Account("a", "Ada"));
        ledger.deposit("d-1", "a", 10_000);

        LedgerEntry withdrawal = ledger.withdraw("w-1", "a", 2_500);
        ledger.deposit("d-2", "a", 500);

        assertThat(withdrawal.type()).isEqualTo(WITHDRAWAL);
        assertThat(withdrawal.amountCents()).isEqualTo(2_500);
        assertThat(ledger.balanceCents("a")).isEqualTo(8_000);
        assertThat(ledger.entriesFor("a"))
                .extracting(LedgerEntry::entryId)
                .containsExactly("d-1", "w-1", "d-2");
    }

    @Test
    void withdrawalBeyondBalanceIsRejectedWithoutMutation() {
        ledger.openAccount(new Account("a", "Ada"));
        ledger.deposit("d-1", "a", 1_000);

        assertThatThrownBy(() -> ledger.withdraw("w-1", "a", 1_001))
                .isInstanceOf(IllegalArgumentException.class);

        assertThat(ledger.balanceCents("a")).isEqualTo(1_000);
        assertThat(ledger.entriesFor("a"))
                .extracting(LedgerEntry::entryId)
                .containsExactly("d-1");
    }

    @Test
    void rejectsInvalidEntryInputsDuplicateIdsAndUnknownAccounts() {
        ledger.openAccount(new Account("a", "Ada"));
        LedgerEntry deposit = ledger.deposit("e-1", "a", 100);

        assertThatThrownBy(() -> ledger.deposit(" ", "a", 100))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.deposit("e-bad", "a", 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.deposit("e-bad", "a", -1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.withdraw(" ", "a", 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.withdraw("e-bad", "a", 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.deposit("e-1", "a", 50))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.withdraw("e-1", "a", 50))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.deposit("e-2", "missing", 100))
                .isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> ledger.balanceCents("missing"))
                .isInstanceOf(NoSuchElementException.class);
        assertThat(ledger.balanceCents("a")).isEqualTo(100);
        assertThat(ledger.entriesFor("a")).containsExactly(deposit);
    }
}
