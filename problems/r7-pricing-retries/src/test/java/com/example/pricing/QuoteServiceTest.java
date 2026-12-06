package com.example.pricing;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class QuoteServiceTest {

    @Test
    void retriesTransientFailuresUpToThreeAttempts() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new TransientException("timeout");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(TransientException.class);
        assertThat(calls.get()).isEqualTo(3);
    }

    @Test
    void doesNotRetryBusinessFailures() {
        AtomicInteger calls = new AtomicInteger();
        QuoteService service = new QuoteService(id -> {
            calls.incrementAndGet();
            throw new BusinessException("unknown product");
        });

        assertThatThrownBy(() -> service.fetchQuote("q1"))
                .isInstanceOf(BusinessException.class);
        assertThat(calls.get()).isEqualTo(1);
    }

    @Test
    void returnsTheQuoteWhenTheClientSucceeds() {
        QuoteService service = new QuoteService(id -> new Quote(id, new BigDecimal("42.00")));

        assertThat(service.fetchQuote("q1").price()).isEqualByComparingTo("42.00");
    }
}
