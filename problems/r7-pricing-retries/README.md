# Quote Service

Fetches quotes from the pricing dependency. Network hiccups are common, so the
client call is retried.

## Build and test

```bash
mvn test
```

## Behaviour

- `QuoteService.fetchQuote(id)` calls `PricingClient` and returns the quote.
- `TransientException` — the dependency timed out or replied 5xx.
- `BusinessException` — the request itself is invalid (unknown product, bad
  parameters). Retrying will not help.

## Layout

```
src/main/java/com/example/pricing/
├── Quote.java
├── PricingClient.java
├── BusinessException.java
├── TransientException.java
└── QuoteService.java
```

Background and a longer walkthrough: [main notes](../../README.md) §2.12.
