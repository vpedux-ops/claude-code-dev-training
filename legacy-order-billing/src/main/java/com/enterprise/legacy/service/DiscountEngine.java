package com.enterprise.legacy.service;

import com.enterprise.legacy.config.AppConstants;
import com.enterprise.legacy.model.Customer;
import com.enterprise.legacy.model.CustomerTier;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;

/**
 * Contains several undocumented legacy business rules (for Day 1 Lab 1B-4).
 */
public class DiscountEngine {

    public BigDecimal calculateDiscount(Customer customer, BigDecimal subtotal, String promoCode) {
        if (subtotal == null || subtotal.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal rate = BigDecimal.ZERO;

        // Hidden Rule 1: VIP gets 15% ONLY when subtotal >= $500; otherwise silently drops to 5%!
        if (customer.getTier() == CustomerTier.VIP) {
            if (subtotal.compareTo(AppConstants.VIP_DISCOUNT_THRESHOLD) >= 0) {
                rate = rate.add(AppConstants.VIP_DISCOUNT_RATE);
            } else {
                rate = rate.add(new BigDecimal("0.05"));
            }
        } else if (customer.getTier() == CustomerTier.GOLD) {
            rate = rate.add(AppConstants.GOLD_DISCOUNT_RATE);
        }

        // Hidden Rule 2: Undocumented legacy promo code "LEGACY10" adds 10%
        if ("LEGACY10".equalsIgnoreCase(promoCode)) {
            rate = rate.add(new BigDecimal("0.10"));
        }

        // Hidden Rule 3: Undocumented Friday Flash Bonus (+5% on Fridays)
        if (LocalDate.now().getDayOfWeek() == DayOfWeek.FRIDAY) {
            rate = rate.add(new BigDecimal("0.05"));
        }

        // Hidden Rule 4: Silent hard cap at 25% total discount
        if (rate.compareTo(AppConstants.MAX_COMBINED_DISCOUNT_RATE) > 0) {
            rate = AppConstants.MAX_COMBINED_DISCOUNT_RATE;
        }

        return subtotal.multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }
}
