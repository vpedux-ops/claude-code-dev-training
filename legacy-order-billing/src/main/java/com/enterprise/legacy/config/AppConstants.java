package com.enterprise.legacy.config;

import java.math.BigDecimal;

/**
 * Legacy constants file containing several undocumented magic thresholds.
 */
public final class AppConstants {
    private AppConstants() {}

    public static final BigDecimal VIP_DISCOUNT_THRESHOLD = new BigDecimal("500.00");
    public static final BigDecimal VIP_DISCOUNT_RATE = new BigDecimal("0.15");
    public static final BigDecimal GOLD_DISCOUNT_RATE = new BigDecimal("0.08");
    public static final BigDecimal MAX_COMBINED_DISCOUNT_RATE = new BigDecimal("0.25");
    public static final int MAX_ITEMS_PER_ORDER = 50;
}
