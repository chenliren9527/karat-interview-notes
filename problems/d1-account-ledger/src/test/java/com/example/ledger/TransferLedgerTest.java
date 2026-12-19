package com.example.ledger;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

import static com.example.ledger.EntryType.DEPOSIT;
import static com.example.ledger.EntryType.TRANSFER_IN;
import static com.example.ledger.EntryType.TRANSFER_OUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * atomic, idempotent transfers.
 */
class TransferLedgerTest {

    @Test
    void transferMovesMoneyAndAppendsPairedEntries() {
        AccountLedger ledger = ledgerWithTwoAccounts();
        LedgerEntry deposit = ledger.deposit("d-1", "a", 10_000);

        TransferReceipt receipt = ledger.transfer("tr-1", "a", "b", 6_000);

        assertThat(receipt.transferId()).isEqualTo("tr-1");
        assertThat(receipt.fromAccountId()).isEqualTo("a");
        assertThat(receipt.toAccountId()).isEqualTo("b");
        assertThat(receipt.amountCents()).isEqualTo(6_000);
        assertThat(receipt.entries()).hasSize(2);
        LedgerEntry out = receipt.entries().get(0);
        LedgerEntry in = receipt.entries().get(1);
        assertThat(out.type()).isEqualTo(TRANSFER_OUT);
        assertThat(out.accountId()).isEqualTo("a");
        assertThat(out.amountCents()).isEqualTo(6_000);
        assertThat(in.type()).isEqualTo(TRANSFER_IN);
        assertThat(in.accountId()).isEqualTo("b");
        assertThat(in.amountCents()).isEqualTo(6_000);
        assertThat(out.entryId()).isNotBlank().isNotEqualTo(in.entryId());
        assertThat(ledger.balanceCents("a")).isEqualTo(4_000);
        assertThat(ledger.balanceCents("b")).isEqualTo(6_000);
        assertThat(ledger.entriesFor("a")).containsExactly(deposit, out);
        assertThat(ledger.entriesFor("b")).containsExactly(in);
        assertThatThrownBy(() -> receipt.entries().clear())
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void validatesInputsWithoutMutationAndDoesNotReserveFailedIds() {
        AccountLedger ledger = ledgerWithTwoAccounts();
        ledger.deposit("d-1", "a", 5_000);

        assertThatThrownBy(() -> ledger.transfer(" ", "a", "b", 100))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", " ", "b", 100))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", null, 100))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "b", 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "b", -1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "a", 100))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "missing", 100))
                .isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "missing", "b", 100))
                .isInstanceOf(NoSuchElementException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "b", 5_001))
                .isInstanceOf(IllegalArgumentException.class);

        assertThat(ledger.balanceCents("a")).isEqualTo(5_000);
        assertThat(ledger.balanceCents("b")).isZero();
        assertThat(ledger.entriesFor("a")).hasSize(1);
        assertThat(ledger.entriesFor("b")).isEmpty();

        TransferReceipt accepted = ledger.transfer("tr-1", "a", "b", 5_000);
        assertThat(accepted.amountCents()).isEqualTo(5_000);
        assertThat(ledger.balanceCents("a")).isZero();
        assertThat(ledger.balanceCents("b")).isEqualTo(5_000);
    }

    @Test
    void retryWithSamePayloadReturnsOriginalEvenAfterSourceIsSpent() {
        AccountLedger ledger = ledgerWithTwoAccounts();
        ledger.deposit("d-1", "a", 10_000);
        TransferReceipt original = ledger.transfer("tr-1", "a", "b", 6_000);
        ledger.withdraw("w-1", "a", 4_000);
        List<LedgerEntry> sourceBefore = ledger.entriesFor("a");
        List<LedgerEntry> destinationBefore = ledger.entriesFor("b");

        TransferReceipt replay = ledger.transfer("tr-1", "a", "b", 6_000);

        assertThat(replay).isEqualTo(original);
        assertThat(ledger.balanceCents("a")).isZero();
        assertThat(ledger.balanceCents("b")).isEqualTo(6_000);
        assertThat(ledger.entriesFor("a")).containsExactlyElementsOf(sourceBefore);
        assertThat(ledger.entriesFor("b")).containsExactlyElementsOf(destinationBefore);
    }

    @Test
    void reusingTransferIdForDifferentPayloadIsRejectedWithoutMutation() {
        AccountLedger ledger = ledgerWithTwoAccounts();
        ledger.openAccount(new Account("c", "Linus"));
        ledger.deposit("d-1", "a", 10_000);
        TransferReceipt original = ledger.transfer("tr-1", "a", "b", 6_000);
        List<LedgerEntry> sourceBefore = ledger.entriesFor("a");
        List<LedgerEntry> destinationBefore = ledger.entriesFor("b");

        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "b", 5_999))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "c", 6_000))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "b", "a", 6_000))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> ledger.transfer("tr-1", "a", "b", 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThat(ledger.entriesFor("a")).containsExactlyElementsOf(sourceBefore);
        assertThat(ledger.entriesFor("b")).containsExactlyElementsOf(destinationBefore);
        assertThat(ledger.entriesFor("c")).isEmpty();
        assertThat(ledger.balanceCents("a")).isEqualTo(4_000);
        assertThat(ledger.balanceCents("b")).isEqualTo(6_000);
        assertThat(ledger.transfer("tr-1", "a", "b", 6_000)).isEqualTo(original);
    }

    @Test
    void transfersDoNotChangeDepositAveragesOrExistingEntryTypes() {
        AccountLedger ledger = ledgerWithTwoAccounts();
        ledger.deposit("a-1", "a", 100);
        ledger.deposit("a-2", "a", 200);
        ledger.deposit("b-1", "b", 50);

        ledger.transfer("tr-1", "a", "b", 50);

        assertThat(ledger.averageDepositCents("a")).isEqualTo(new BigDecimal("150.00"));
        assertThat(ledger.averageDepositCents("b")).isEqualTo(new BigDecimal("50.00"));
        assertThat(ledger.balanceCents("a")).isEqualTo(250);
        assertThat(ledger.balanceCents("b")).isEqualTo(100);
        assertThat(ledger.entriesFor("a").get(0).type()).isEqualTo(DEPOSIT);
        assertThat(ledger.entriesFor("a").get(2).type()).isEqualTo(TRANSFER_OUT);
        assertThat(ledger.entriesFor("b").get(1).type()).isEqualTo(TRANSFER_IN);
    }

    private static AccountLedger ledgerWithTwoAccounts() {
        AccountLedger ledger = new AccountLedger();
        ledger.openAccount(new Account("a", "Ada"));
        ledger.openAccount(new Account("b", "Grace"));
        return ledger;
    }
}
