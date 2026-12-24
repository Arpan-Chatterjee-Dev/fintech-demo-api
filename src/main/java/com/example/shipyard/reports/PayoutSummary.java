package com.example.shipyard.reports;

import com.example.shipyard.payments.FeeCalculator;
import com.example.shipyard.payments.Payout;
import java.util.List;

/** Summarises a batch of payouts for merchant reports, in paise. */
public final class PayoutSummary {
    private final FeeCalculator calculator;

    public PayoutSummary(FeeCalculator calculator) {
        this.calculator = calculator;
    }

    public long totalAmountPaise(List<Payout> payouts) {
        long total = 0;
        for (Payout payout : payouts) {
            total += payout.amountPaise();
        }
        return total;
    }

    public long totalFeePaise(List<Payout> payouts) {
        long total = 0;
        for (Payout payout : payouts) {
            total += calculator.calculateFeePaise(payout.amountPaise());
        }
        return total;
    }

    public long netAmountPaise(List<Payout> payouts) {
        return totalAmountPaise(payouts) - totalFeePaise(payouts);
    }

    /** Average payout amount in paise, rounded down; 0 for a null or empty list. */
    public long averageAmountPaise(List<Payout> payouts) {
        if (payouts == null || payouts.isEmpty()) {
            return 0;
        }
        return totalAmountPaise(payouts) / payouts.size();
    }

    /** Largest payout amount in paise; 0 for a null or empty list. Ignoring null entries */
    public long maxAmountPaise(List<Payout> payouts) {
        if (payouts == null || payouts.isEmpty()) {
            return 0;
        }
        long max = 0;
        for (Payout payout : payouts) {
             if (payout != null) {
                max = Math.max(max, payout.amountPaise());
            }
        }
        return max;
    }
}
