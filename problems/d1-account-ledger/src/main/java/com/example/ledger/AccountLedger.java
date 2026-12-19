package com.example.ledger;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 * A small, single-threaded, in-memory account ledger.
 *
 * <p>Supports opening accounts, deposits, withdrawals, balances, account
 * history and account transfers.
 */
public final class AccountLedger {

    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private final Map<String, LedgerEntry> entriesById = new LinkedHashMap<>();
    private final Map<String, TransferReceipt> transfersById = new LinkedHashMap<>();
    private long nextGeneratedEntryNumber = 1;

    public Account openAccount(Account account) {
        Objects.requireNonNull(account, "account");
        if (accounts.containsKey(account.accountId())) {
            throw new IllegalArgumentException("Account already exists: " + account.accountId());
        }
        accounts.put(account.accountId(), account);
        return account;
    }

    public Account getAccount(String accountId) {
        Objects.requireNonNull(accountId, "accountId");
        Account account = accounts.get(accountId);
        if (account == null) {
            throw new NoSuchElementException("Unknown account: " + accountId);
        }
        return account;
    }

    public LedgerEntry deposit(String entryId, String accountId, long amountCents) {
        return postCallerEntry(entryId, accountId, EntryType.DEPOSIT, amountCents);
    }

    public LedgerEntry withdraw(String entryId, String accountId, long amountCents) {
        if (entryId == null || entryId.isBlank()) {
            throw new IllegalArgumentException("entryId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }
        getAccount(accountId);
        if (entriesById.containsKey(entryId)) {
            throw new IllegalArgumentException("Entry already exists: " + entryId);
        }
        long available = balanceCents(accountId);
        if (amountCents >= available) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        return appendEntry(entryId, accountId, EntryType.WITHDRAWAL, amountCents);
    }

    /**
     * Current balance in integer cents.
     *
     * @throws NoSuchElementException if the account does not exist
     */
    public long balanceCents(String accountId) {
        getAccount(accountId);
        long balance = 0;
        for (LedgerEntry entry : entriesById.values()) {
            if (entry.accountId().equals(accountId)) {
                balance = Math.addExact(balance, entry.signedAmountCents());
            }
        }
        return balance;
    }

    /**
     * Returns this account's entries in acceptance order as an unmodifiable snapshot.
     *
     * @throws NoSuchElementException if the account does not exist
     */
    public List<LedgerEntry> entriesFor(String accountId) {
        getAccount(accountId);
        return entriesById.values().stream()
                .filter(entry -> entry.accountId().equals(accountId))
                .toList();
    }

    /**
     * Average amount of this account's DEPOSIT entries only, rounded to two
     * decimal places using HALF_UP. Returns 0.00 when the account has no deposits.
     * Other entry types, other accounts and the caller's view of history do not
     * affect the result.
     *
     * @throws UnsupportedOperationException if the query is not available
     * @throws NoSuchElementException if the account does not exist
     */
    public BigDecimal averageDepositCents(String accountId) {
        throw new UnsupportedOperationException("Average deposit calculation is not implemented");
    }

    /**
     * Transfers cents between two existing accounts and appends a TRANSFER_OUT
     * entry to the source and a TRANSFER_IN entry to the destination.
     *
     * @throws UnsupportedOperationException if transfers are not available
     * @throws IllegalArgumentException if text fields are blank, the amount is
     *         non-positive, the accounts are equal, or the source has
     *         insufficient funds
     * @throws IllegalStateException if an accepted transfer ID is reused with
     *         a different source, destination or amount
     * @throws NoSuchElementException if either account does not exist
     */
    public TransferReceipt transfer(String transferId, String fromAccountId,
                                    String toAccountId, long amountCents) {
        throw new UnsupportedOperationException("Transfers are not implemented");
    }

    private LedgerEntry postCallerEntry(String entryId, String accountId,
                                        EntryType type, long amountCents) {
        if (entryId == null || entryId.isBlank()) {
            throw new IllegalArgumentException("entryId is required");
        }
        if (amountCents <= 0) {
            throw new IllegalArgumentException("amountCents must be positive");
        }
        getAccount(accountId);
        if (entriesById.containsKey(entryId)) {
            throw new IllegalArgumentException("Entry already exists: " + entryId);
        }
        return appendEntry(entryId, accountId, type, amountCents);
    }

    private LedgerEntry appendEntry(String entryId, String accountId,
                                    EntryType type, long amountCents) {
        LedgerEntry entry = new LedgerEntry(entryId, accountId, type, amountCents);
        entriesById.put(entryId, entry);
        return entry;
    }
}
