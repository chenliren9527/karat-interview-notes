package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V6AcceptanceTest {

    @Test
    void rejectsNonPositiveMaxAttempts() {
        assertThatThrownBy(() -> new QuoteService(id -> null, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("maxAttempts");
        assertThatThrownBy(() -> new QuoteService(id -> null, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void oldSingleArgumentConstructorDefaultsToThreeAttempts() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new TransientException("timeout");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(TransientException.class)
                .hasMessage("timeout");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void persistentTransientFailureUsesExactlyConfiguredBudget() {
        for (int maxAttempts : new int[]{1, 3, 5}) {
            AtomicInteger calls = new AtomicInteger();
            QuoteService service = new QuoteService(id -> {
                calls.incrementAndGet();
                throw new TransientException("timeout-" + id);
            }, maxAttempts);

            assertThatThrownBy(() -> service.fetchQuote("q1"))
                    .isInstanceOf(TransientException.class)
                    .hasMessage("timeout-q1");
            assertThat(calls.get()).as("maxAttempts=%s", maxAttempts).isEqualTo(maxAttempts);
        }
    }

    @Test
    void recoversOnFinalAllowedAttemptWithoutExtraCall() {
        int maxAttempts = 5;
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            if (calls.incrementAndGet() < maxAttempts) {
                throw new TransientException("still unavailable");
            }
            return new Quote(id, new BigDecimal("42.00"));
        }, maxAttempts);

        Quote quote = service.fetchQuote("q1");

        assertThat(quote.price()).isEqualByComparingTo("42.00");
        assertThat(calls.get()).isEqualTo(5);
    }

    @Test
    void nonRetryableFailuresIgnoreLargeBudget() {
        AtomicInteger businessCalls = new AtomicInteger();
        BusinessException business = new BusinessException("unknown product");
        QuoteService businessService = new QuoteService(id -> {
            businessCalls.incrementAndGet();
            throw business;
        }, 10);
        assertThatThrownBy(() -> businessService.fetchQuote("q1")).isSameAs(business);
        assertThat(businessCalls.get()).isEqualTo(1);

        AtomicInteger checkedCalls = new AtomicInteger();
        QuoteService checkedService = new QuoteService(id -> {
            checkedCalls.incrementAndGet();
            throw new IOException("bad payload");
        }, 10);
        assertThatThrownBy(() -> checkedService.fetchQuote("q1"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Non-retryable failure")
                .hasCauseInstanceOf(IOException.class)
                .hasRootCauseMessage("bad payload");
        assertThat(checkedCalls.get()).isEqualTo(1);
    }

    @Test
    void immediateSuccessMakesExactlyOneCall() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            return new Quote(id, new BigDecimal("7.50"));
        }, 5);

        assertThat(service.fetchQuote("q1").price()).isEqualByComparingTo("7.50");
        assertThat(calls.get()).isEqualTo(1);
    }
}
