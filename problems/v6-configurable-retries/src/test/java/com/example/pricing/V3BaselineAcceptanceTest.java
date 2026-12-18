package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class V3BaselineAcceptanceTest {

    @Test
    void persistentTransientFailureMakesThreeAttemptsAndPreservesType() {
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
    void transientFailuresOnFirstTwoAttemptsThenSuccessReturnsQuote() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            if (calls.incrementAndGet() <= 2) {
                throw new TransientException("temporary timeout");
            }
            return new Quote(id, new BigDecimal("42.00"));
        });

        Quote quote = service.fetchQuote("q1");

        assertThat(quote.price()).isEqualByComparingTo("42.00");
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void businessFailureIsRethrownImmediatelyWithOneCall() {
        AtomicInteger calls = new AtomicInteger();
        BusinessException original = new BusinessException("unknown product");
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw original;
        });

        assertThatThrownBy(() -> service.fetchQuote("q1")).isSameAs(original);
        assertThat(calls.get()).isEqualTo(1);
    }

    @Test
    void nonTransientCheckedExceptionIsWrappedAndNotRetried() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new IOException("bad payload");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Non-retryable failure")
                .hasCauseInstanceOf(IOException.class)
                .hasRootCauseMessage("bad payload");
        assertThat(calls.get()).isEqualTo(1);
    }
}
