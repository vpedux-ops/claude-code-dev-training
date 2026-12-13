package com.enterprise.legacy.service;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxCalculator {

    public BigDecimal calculateTax(BigDecimal taxableAmount, String region) {
        if (taxableAmount == null || taxableAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        // Hardcoded regional tax rates (no external config or tax table)
        BigDecimal taxRate;
        if ("EU-WEST".equalsIgnoreCase(region)) {
            taxRate = new BigDecimal("0.20");
        } else if ("APAC".equalsIgnoreCase(region)) {
            taxRate = new BigDecimal("0.18");
        } else {
            taxRate = new BigDecimal("0.08"); // Default US-EAST
        }
        return taxableAmount.multiply(taxRate).setScale(2, RoundingMode.HALF_UP);
    }
}
