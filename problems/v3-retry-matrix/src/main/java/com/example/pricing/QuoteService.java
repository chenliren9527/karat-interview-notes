package com.example.pricing;

public class QuoteService {

    private static final int MAX_ATTEMPTS = 3;
    private final PricingClient client;

    public QuoteService(PricingClient client) {
        this.client = client;
    }

    public Quote fetchQuote(String id) {
        RuntimeException last = null;
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                return client.get(id);
            } catch (BusinessException e) {
                throw e;
            } catch (TransientException e) {
                last = e;
            } catch (Exception e) {
                last = new IllegalStateException("Non-retryable failure", e);
            }
        }
        throw last;
    }
}
