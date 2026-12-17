package com.example.shipyard.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PayoutTest {
    @Test
    void createsPayoutWithValidMerchantAndAmount() {
        Payout payout = new Payout("merchant-42", 25_000);

        assertEquals("merchant-42", payout.merchantId());
        assertEquals(25_000, payout.amountPaise());
    }

    @Test
    void rejectsZeroAmount() {
        assertThrows(IllegalArgumentException.class, () -> new Payout("merchant-42", 0));
    }
}