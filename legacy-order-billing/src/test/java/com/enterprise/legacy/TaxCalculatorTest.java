package com.enterprise.legacy;

import com.enterprise.legacy.service.TaxCalculator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TaxCalculatorTest {

    @Test
    void euWestAppliesTwentyPercentTax() {
        TaxCalculator calc = new TaxCalculator();
        assertEquals(new BigDecimal("20.00"), calc.calculateTax(new BigDecimal("100.00"), "EU-WEST"));
    }

    @Test
    void defaultUsEastAppliesEightPercentTax() {
        TaxCalculator calc = new TaxCalculator();
        assertEquals(new BigDecimal("8.00"), calc.calculateTax(new BigDecimal("100.00"), "US-EAST"));
    }
}
