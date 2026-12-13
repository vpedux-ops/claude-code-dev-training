package com.enterprise.legacy.service;

import com.enterprise.legacy.config.AppConstants;
import com.enterprise.legacy.dto.OrderRequest;
import com.enterprise.legacy.dto.OrderResponse;
import com.enterprise.legacy.exception.OrderValidationException;
import com.enterprise.legacy.model.Customer;
import com.enterprise.legacy.model.Invoice;
import com.enterprise.legacy.model.Order;
import com.enterprise.legacy.model.OrderItem;
import com.enterprise.legacy.repository.AuditLogRepository;
import com.enterprise.legacy.repository.CustomerRepository;
import com.enterprise.legacy.repository.OrderRepository;

import java.math.BigDecimal;
import java.util.List;

/**
 * CORE GOD-SERVICE (Primary target for Day 1 Lab 1B-2, 1B-4, 1B-5 & Day 2 Refactoring):
 * - Tightly couples validation, pricing, persistence, invoicing, and notifications.
 * - No transaction boundary between Order save and Invoice creation.
 * - Swallows audit failures silently.
 */
public class OrderService {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final DiscountEngine discountEngine;
    private final TaxCalculator taxCalculator;
    private final InvoiceService invoiceService;
    private final NotificationService notificationService;
    private final AuditLogRepository auditLogRepository;

    public OrderService(CustomerRepository customerRepository,
                        OrderRepository orderRepository,
                        DiscountEngine discountEngine,
                        TaxCalculator taxCalculator,
                        InvoiceService invoiceService,
                        NotificationService notificationService,
                        AuditLogRepository auditLogRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
        this.discountEngine = discountEngine;
        this.taxCalculator = taxCalculator;
        this.invoiceService = invoiceService;
        this.notificationService = notificationService;
        this.auditLogRepository = auditLogRepository;
    }

    public OrderResponse placeOrder(OrderRequest request) {
        validateRequest(request);

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new OrderValidationException("Customer not found: " + request.getCustomerId()));

        BigDecimal subtotal = BigDecimal.ZERO;
        for (OrderItem item : request.getItems()) {
            subtotal = subtotal.add(item.lineTotal());
        }

        BigDecimal discount = discountEngine.calculateDiscount(customer, subtotal, request.getPromoCode());
        BigDecimal taxable = subtotal.subtract(discount);
        BigDecimal tax = taxCalculator.calculateTax(taxable, customer.getRegion());
        BigDecimal total = taxable.add(tax);

        Order order = new Order();
        order.setCustomerId(customer.getCustomerId());
        order.setItems(request.getItems());
        order.setSubtotalAmount(subtotal);
        order.setDiscountAmount(discount);
        order.setTaxAmount(tax);
        order.setTotalAmount(total);
        order.setStatus("CREATED");

        // DEBT: No transaction wrapping order save + invoice issue!
        Order saved = orderRepository.save(order);
        Invoice invoice = invoiceService.issueInvoice(saved);

        try {
            auditLogRepository.record("ORDER", saved.getOrderId(), "CREATED:" + total);
        } catch (Exception ignored) {
            // DEBT: Silent catch block!
        }

        // BUG: Crashes with NPE if customer.getEmail() is null (after order & invoice already saved!)
        notificationService.sendOrderConfirmation(customer, saved);

        return new OrderResponse(saved.getOrderId(), invoice.getInvoiceNumber(), saved.getTotalAmount(), saved.getStatus());
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    private void validateRequest(OrderRequest request) {
        if (request == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new OrderValidationException("Order must contain at least one item");
        }
        if (request.getItems().size() > AppConstants.MAX_ITEMS_PER_ORDER) {
            throw new OrderValidationException("Order exceeds max items: " + AppConstants.MAX_ITEMS_PER_ORDER);
        }
        // DEBT: Does not validate negative item quantity or negative unit price!
    }
}
