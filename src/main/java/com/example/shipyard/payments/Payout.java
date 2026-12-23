package com.example.shipyard.payments;

/** Immutable payout request, expressed in paise. */
public record Payout(String merchantId, long amountPaise) {
    public Payout {
        if (merchantId == null || merchantId.isBlank()) {
            throw new IllegalArgumentException("Merchant ID is required");
        }
        if (amountPaise <= 0) {
            throw new IllegalArgumentException("Payout amount must be positive");
        }
    }
    System.out.println("Hi"+" "+merchantId);
}
