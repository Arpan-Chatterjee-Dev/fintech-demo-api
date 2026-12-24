package com.example.shipyard.reports;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.example.shipyard.payments.FeeCalculator;
import com.example.shipyard.payments.Payout;
import java.util.List;
import org.junit.jupiter.api.Test;

class PayoutSummaryTest {
    private final PayoutSummary summary = new PayoutSummary(new FeeCalculator());
    private final List<Payout> payouts = List.of(
            new Payout("m-1", 10_000),
            new Payout("m-2", 5_000));

    @Test
    void sumsPayoutAmounts() {
        assertEquals(15_000, summary.totalAmountPaise(payouts));
    }

    @Test
    void sumsFeesAtDefaultRate() {
        assertEquals(270, summary.totalFeePaise(payouts));
    }

    @Test
    void netAmountIsAmountMinusFees() {
        assertEquals(14_730, summary.netAmountPaise(payouts));
    }

    @Test
    void emptyBatchIsZero() {
        assertEquals(0, summary.netAmountPaise(List.of()));
    }

    @Test
    void averageIsTotalDividedByCount() {
        assertEquals(7_500, summary.averageAmountPaise(payouts));
    }

    @Test
    void averageOfEmptyBatchIsZero() {
        assertEquals(0, summary.averageAmountPaise(List.of()));
    }

    @Test
    void averageOfNullBatchIsZero() {
        assertEquals(0, summary.averageAmountPaise(null));
    }

    @Test
    void maxIsLargestPayout() {
        assertEquals(10_000, summary.maxAmountPaise(payouts));
    }

    @Test
    void maxOfEmptyOrNullBatchIsZero() {
        assertEquals(0, summary.maxAmountPaise(List.of()));
        assertEquals(0, summary.maxAmountPaise(null));
    }

    @Test
    void maxIgnoresNullEntries() {
        assertEquals(10_000, summary.maxAmountPaise(java.util.Arrays.asList(null, new Payout("m-1", 10_000))));
    }
}
