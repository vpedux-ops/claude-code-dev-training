package com.enterprise.legacy.dto;

import java.math.BigDecimal;

public class BillingSummaryDto {
    private final int totalOrders;
    private final BigDecimal grossRevenue;
    private final BigDecimal totalDiscounts;

    public BillingSummaryDto(int totalOrders, BigDecimal grossRevenue, BigDecimal totalDiscounts) {
        this.totalOrders = totalOrders;
        this.grossRevenue = grossRevenue;
        this.totalDiscounts = totalDiscounts;
    }

    public int getTotalOrders() { return totalOrders; }
    public BigDecimal getGrossRevenue() { return grossRevenue; }
    public BigDecimal getTotalDiscounts() { return totalDiscounts; }
}
