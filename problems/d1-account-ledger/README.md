# Account Ledger

In-memory account ledger for an internal settlement service.
Java 17 · JUnit 5 · AssertJ · Maven · integer cents (`long`) · single-threaded.

## Context

`AccountLedger` records `Account` and immutable `LedgerEntry` movements (`DEPOSIT`, `WITHDRAWAL`, `TRANSFER_IN`, `TRANSFER_OUT`). Existing Javadoc and tests define account opening, deposits, withdrawals, balances, ordered entry snapshots and input validation.

## Work items

1. **Withdrawal incident.** Customers report being unable to withdraw their entire available balance. A withdrawal for the full remaining balance should complete normally; attempting to withdraw more than available must be rejected without changing state. Preserve existing behavior for other withdrawals.
2. **Reporting request.** Implement `BigDecimal averageDepositCents(String accountId)` for the finance dashboard: the average amount of that account's deposit entries, rounded to two decimal places using `HALF_UP`; deposit-free accounts report `0.00`. Transfers and withdrawals are not deposits.
3. **Transfers.** Implement `TransferReceipt transfer(String transferId, String fromAccountId, String toAccountId, long amountCents)`. A successful transfer debits the source and credits the destination by appending a `TRANSFER_OUT` entry to the source followed by a `TRANSFER_IN` entry to the destination, and returns an immutable receipt. Checks run in this order:
   1. Null or blank `transferId`/`fromAccountId`/`toAccountId`, or non-positive amount, throws `IllegalArgumentException`.
   2. If the transfer ID was already accepted, return the original receipt when the source, destination and amount all match; otherwise throw `IllegalStateException` and change nothing.
   3. For a new ID, a missing source or destination throws `NoSuchElementException`; equal source and destination throws `IllegalArgumentException`; insufficient source funds throws `IllegalArgumentException`.
   Invalid, conflicting or failed calls leave all state and stored IDs unchanged and do not reserve new IDs. Generated entry IDs must not overwrite caller entries. Transfer entries affect balances and history but not deposit averages. Existing behavior and signatures remain compatible.

Concurrency, persistence and networking are out of scope.

## Build and test

```bash
mvn test
```
