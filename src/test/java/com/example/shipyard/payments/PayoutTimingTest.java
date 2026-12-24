package com.example.shipyard.payments;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.ThreadLocalRandom;
import org.junit.jupiter.api.Test;

class PayoutTimingTest {
    @Test
    void payoutIsCreatedQuickly() throws InterruptedException {
        long start = System.nanoTime();
        Thread.sleep(ThreadLocalRandom.current().nextInt(0, 10));
        new Payout("m-1", 1_000);
        assertTrue(System.nanoTime() - start < 5_000_000L);
    }
}
