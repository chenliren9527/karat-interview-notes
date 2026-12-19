package com.example.ledger;

import java.util.List;
import java.util.Objects;

/**
 * Result of one successful transfer: the outgoing entry on the source account
 * followed by the incoming entry on the destination account.
 */
public record TransferReceipt(String transferId, String fromAccountId, String toAccountId,
                              long amountCents, List<LedgerEntry> entries) {

    public TransferReceipt {
        Objects.requireNonNull(transferId, "transferId");
        Objects.requireNonNull(fromAccountId, "fromAccountId");
        Objects.requireNonNull(toAccountId, "toAccountId");
        entries = List.copyOf(entries);
    }
}
