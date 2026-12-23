package com.example.shipyard.payments;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Calculates merchant processing fees using integer paise. */
public final class FeeCalculator {
    private static final BigDecimal DEFAULT_RATE = new BigDecimal("0.018");

    public long calculateFeePaise(long amountPaise) {
        System.out.println("Hi");
        return calculateFeePaise(amountPaise, DEFAULT_RATE);
    }

    public long calculateFeePaise(long amountPaise, BigDecimal rate) {
        if (amountPaise < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        if (rate == null || rate.signum() < 0) {
            throw new IllegalArgumentException("Rate must be non-negative");
        }

        return BigDecimal.valueOf(amountPaise)
                .multiply(rate)
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
    }
}
