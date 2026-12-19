# Transactions Average

Java 17 · Spring Boot 3.3 · Spring Data JPA · H2 · Maven.

`TransactionService.averagePerCustomer(customerId)` currently averages all transactions for the requested customer. It rounds to two decimal places using `HALF_UP` and returns zero when the customer has no transactions.

## Requirement change

Only `COMPLETED` transactions for the requested customer may contribute to the average, and only those transactions count in the denominator. A customer with no `COMPLETED` transactions must receive zero even when they have `FAILED` transactions. Keep `list()` and existing rounding behavior unchanged. Do not use a global or cross-customer average.

Add a repository query that fetches a customer's transactions by status, and use
it rather than loading all transactions.

## Build and test

```bash
mvn test
```
