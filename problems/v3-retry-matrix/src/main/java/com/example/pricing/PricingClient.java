package com.example.pricing;

public interface PricingClient {
    Quote get(String id) throws Exception;
}
