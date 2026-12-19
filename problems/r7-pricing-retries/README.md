# Quote Service

Fetches quotes from the pricing dependency. Network hiccups are common, so
transient failures should be retried up to three attempts in total; non-transient
failures should fail fast.

## Build and test

```bash
mvn test
```

## Behaviour

- `QuoteService.fetchQuote(id)` calls `PricingClient` and returns the quote.
- `TransientException` — the dependency timed out or replied 5xx.
- `BusinessException` — the request itself is invalid (unknown product, bad
  parameters). Retrying will not help.
- Any other exception (including a non-transient checked exception such as
  `IOException`) is attempted once and then wrapped in
  `IllegalStateException("Non-retryable failure", cause)`, preserving the
  original cause and making no further call.

Retries use a total budget of three attempts, including the first call.

## Layout

```
src/main/java/com/example/pricing/
├── Quote.java
├── PricingClient.java
├── BusinessException.java
├── TransientException.java
└── QuoteService.java
```
