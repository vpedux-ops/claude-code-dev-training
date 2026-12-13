package com.enterprise.legacy;

import com.enterprise.legacy.model.Customer;
import com.enterprise.legacy.model.CustomerTier;
import com.enterprise.legacy.service.DiscountEngine;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DiscountEngineTest {

    @Test
    void goldCustomerGetsAtLeastEightPercentDiscount() {
        DiscountEngine engine = new DiscountEngine();
        Customer gold = new Customer(2L, "Priya", "priya@globex.example", CustomerTier.GOLD, "EU-WEST");
        BigDecimal discount = engine.calculateDiscount(gold, new BigDecimal("100.00"), null);
        assertTrue(discount.compareTo(new BigDecimal("8.00")) >= 0);
    }
}
