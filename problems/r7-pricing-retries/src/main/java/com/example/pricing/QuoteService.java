package com.example.pricing;

/**
 * Fetches quotes from the pricing dependency, retrying up to 3 times.
 */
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
                last = e;
            } catch (TransientException e) {
                last = e;
            } catch (Exception e) {
                last = new IllegalStateException(e);
            }
        }
        throw last;
    }
}
