package com.example.shipyard.reports;

import java.util.*;

public final class PayoutReport {
    public static long first(List<Long> amounts) {
        if (amounts.isEmpty()) return 0;
        return amounts.get(0);
    }
}
