package com.enterprise.legacy.service;

import com.enterprise.legacy.model.Customer;
import com.enterprise.legacy.model.Order;

/**
 * DEBT HOTSPOT:
 * 1. Uses System.out.println instead of SLF4J Logger.
 * 2. NullPointerException bug when customer.getEmail() is null (legacy guest accounts)!
 */
public class NotificationService {

    public void sendOrderConfirmation(Customer customer, Order order) {
        // BUG (matches logs/prod-incident-2026-12.log): throws NPE when email is null!
        String normalizedEmail = customer.getEmail().toLowerCase();
        System.out.println("Sending confirmation email to " + normalizedEmail + " for order #" + order.getOrderId());
    }
}
