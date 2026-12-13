package com.enterprise.legacy.controller;

import com.enterprise.legacy.dto.BillingSummaryDto;
import com.enterprise.legacy.model.Order;
import com.enterprise.legacy.service.OrderService;

import java.math.BigDecimal;
import java.util.List;

/**
 * Secondary caller of OrderService (important for Lab 1B-5 Blast-Radius Analysis).
 */
public class BillingReportController {
    private final OrderService orderService;

    public BillingReportController(OrderService orderService) {
        this.orderService = orderService;
    }

    public BillingSummaryDto getMonthlySummary() {
        List<Order> orders = orderService.getAllOrders();
        BigDecimal gross = BigDecimal.ZERO;
        BigDecimal discounts = BigDecimal.ZERO;
        for (Order o : orders) {
            gross = gross.add(o.getTotalAmount());
            discounts = discounts.add(o.getDiscountAmount());
        }
        return new BillingSummaryDto(orders.size(), gross, discounts);
    }
}
