# Quote Service

Java 17 · JUnit 5 · AssertJ · Maven.

`QuoteService` calls `PricingClient`. Only `TransientException` is retryable. `BusinessException` is rethrown immediately as the same instance. Other non-transient checked exceptions are immediately wrapped in `IllegalStateException("Non-retryable failure", cause)` and never retried.

The existing `QuoteService(PricingClient client)` retries transient failures with a fixed budget of three total attempts.

## Configurable attempt budget

Add:

```java
public QuoteService(PricingClient client, int maxAttempts)
```

- `maxAttempts` must be at least 1; otherwise the constructor throws `IllegalArgumentException` whose message mentions `maxAttempts`. Do not silently default an invalid value.
- Keep the single-argument constructor working and defaulting to **three total attempts**.
- Only `TransientException` consumes an attempt. A persistent transient failure makes exactly `maxAttempts` total calls and propagates the original `TransientException` type.
- Success returns immediately without an extra call. Transient failures on the first N−1 calls followed by success on call N return the quote.
- `BusinessException` and other non-transient errors are attempted only once regardless of `maxAttempts`. Non-transient checked exceptions are wrapped immediately with cause.
- Existing tests for the fixed-three behavior must remain green.

Timeout handling and circuit breaking are outside this service.

## Build and test

```bash
mvn test
```
