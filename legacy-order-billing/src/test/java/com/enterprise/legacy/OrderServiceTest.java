package com.enterprise.legacy;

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
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class OrderServiceTest {

    @Test
    void vipOrderGeneratesInvoice() {
        AuditLogRepository auditRepo = new AuditLogRepository();
        OrderService service = new OrderService(
                new CustomerRepository(),
                new OrderRepository(),
                new DiscountEngine(),
                new TaxCalculator(),
                new InvoiceService(new InvoiceRepository(), auditRepo),
                new NotificationService(),
                auditRepo);

        OrderResponse resp = service.placeOrder(new OrderRequest(
                1L, List.of(new OrderItem("SKU-01", 2, new BigDecimal("300.00"))), null));
        assertNotNull(resp.getInvoiceNumber());
    }
}
