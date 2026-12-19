package com.example.ledger;

/**
 * An account in the in-memory ledger. IDs are unique across the ledger.
 */
public record Account(String accountId, String ownerName) {

    public Account {
        requireText(accountId, "accountId");
        requireText(ownerName, "ownerName");
    }

    private static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
    }
}
