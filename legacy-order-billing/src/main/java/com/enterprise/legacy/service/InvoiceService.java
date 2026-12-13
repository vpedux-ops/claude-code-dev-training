package com.enterprise.legacy.service;

import com.enterprise.legacy.model.Invoice;
import com.enterprise.legacy.model.Order;
import com.enterprise.legacy.model.PaymentStatus;
import com.enterprise.legacy.repository.AuditLogRepository;
import com.enterprise.legacy.repository.InvoiceRepository;

import java.time.Year;

public class InvoiceService {
    private final InvoiceRepository invoiceRepository;
    private final AuditLogRepository auditLogRepository;

    public InvoiceService(InvoiceRepository invoiceRepository, AuditLogRepository auditLogRepository) {
        this.invoiceRepository = invoiceRepository;
        this.auditLogRepository = auditLogRepository;
    }

    public Invoice issueInvoice(Order order) {
        long id = invoiceRepository.nextId();
        String invoiceNum = "INV-" + Year.now().getValue() + "-" + order.getOrderId();
        Invoice invoice = new Invoice(id, order.getOrderId(), invoiceNum, order.getTotalAmount(), PaymentStatus.PENDING);
        invoiceRepository.save(invoice);
        auditLogRepository.record("INVOICE", id, "ISSUED:" + invoiceNum);
        return invoice;
    }
}
