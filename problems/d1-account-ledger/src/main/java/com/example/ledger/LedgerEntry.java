package com.example.ledger;

import java.util.Objects;

/**
 * One immutable movement on an account. Amounts are always positive cents;
 * the entry type determines whether the balance increases or decreases.
 */
public record LedgerEntry(String entryId, String accountId, EntryType type, long amountCents) {

    public LedgerEntry {
        requireText(entryId, "entryId");
        requireText(accountId, "accountId");
        Objects.requireNonNull(type, "type");
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }
    }

    boolean increasesBalance() {
        return type == EntryType.DEPOSIT || type == EntryType.TRANSFER_IN;
    }

    long signedAmountCents() {
        return increasesBalance() ? amountCents : Math.negateExact(amountCents);
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
