package com.enterprise.legacy;

import com.enterprise.legacy.controller.BillingReportController;
import com.enterprise.legacy.controller.OrderController;
import com.enterprise.legacy.dto.BillingSummaryDto;
import com.enterprise.legacy.dto.OrderRequest;
import com.enterprise.legacy.dto.OrderResponse;
import com.enterprise.legacy.model.OrderItem;
import com.enterprise.legacy.repository.AuditLogRepository;
import com.enterprise.legacy.repository.CustomerRepository;
import com.enterprise.legacy.repository.InvoiceRepository;
import com.enterprise.legacy.repository.OrderRepository;
import com.enterprise.legacy.service.DiscountEngine;
import com.enterprise.legacy.service.InvoiceService;
import com.enterprise.legacy.service.NotificationService;
import com.enterprise.legacy.service.OrderService;
import com.enterprise.legacy.service.TaxCalculator;

import java.math.BigDecimal;
import java.util.List;

public class LegacyBillingApplication {
    public static void main(String[] args) {
        CustomerRepository customerRepo = new CustomerRepository();
        OrderRepository orderRepo = new OrderRepository();
        InvoiceRepository invoiceRepo = new InvoiceRepository();
        AuditLogRepository auditRepo = new AuditLogRepository();

        InvoiceService invoiceService = new InvoiceService(invoiceRepo, auditRepo);
        OrderService orderService = new OrderService(
                customerRepo, orderRepo, new DiscountEngine(),
                new TaxCalculator(), invoiceService, new NotificationService(), auditRepo);

        OrderController orderController = new OrderController(orderService);
        BillingReportController reportController = new BillingReportController(orderService);

        OrderResponse resp = orderController.submitOrder(new OrderRequest(
                1L,
                List.of(new OrderItem("SKU-JAVA-21", 2, new BigDecimal("320.00"))),
                "LEGACY10"));

        BillingSummaryDto summary = reportController.getMonthlySummary();
        System.out.println("Order Created: " + resp.getInvoiceNumber() + " | Total: $" + resp.getTotalAmount());
        System.out.println("Summary: " + summary.getTotalOrders() + " orders | Gross: $" + summary.getGrossRevenue());
    }
}
