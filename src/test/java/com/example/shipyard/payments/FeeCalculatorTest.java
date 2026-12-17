package com.example.shipyard.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class FeeCalculatorTest {
    private final FeeCalculator calculator = new FeeCalculator();

    @Test
    void roundsHalfUpForDefaultRate() {
        assertEquals(236, calculator.calculateFeePaise(13_111));
    }

    @Test
    void roundsExactHalfUp() {
        assertEquals(2, calculator.calculateFeePaise(125, new BigDecimal("0.012")));
    }

    @Test
    void rejectsNegativeAmounts() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateFeePaise(-1));
    }
}