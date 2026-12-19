# Quote Service

Java 17 · JUnit 5 · AssertJ · Maven.

`QuoteService.fetchQuote(id)` calls `PricingClient`. `TransientException` represents timeouts and temporary upstream failures. `BusinessException` represents an invalid request that must not be retried. The client may also throw other checked exceptions.

## Retry contract

The maximum is **three total attempts**, including the first call.

- A persistent `TransientException` results in exactly three calls and propagates the original `TransientException` type.
- Transient failures on the first two attempts followed by success on the third make three calls and return the quote.
- `BusinessException` is rethrown immediately as the same instance after one call.
- A non-transient checked exception such as `IOException` makes one call and is immediately wrapped in `IllegalStateException("Non-retryable failure", cause)`; its cause must be preserved and it must not be retried.

Keep the existing single-argument constructor and existing public behavior compatible. Timeouts and circuit breaking are not part of this service.

## Build and test

```bash
mvn test
```
