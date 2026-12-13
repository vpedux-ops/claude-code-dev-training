package com.enterprise.legacy.repository;

import com.enterprise.legacy.model.Invoice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InvoiceRepository {
    private final AtomicLong seq = new AtomicLong(5000);
    private final Map<Long, Invoice> invoices = new ConcurrentHashMap<>();

    public long nextId() {
        return seq.incrementAndGet();
    }

    public Invoice save(Invoice invoice) {
        invoices.put(invoice.getInvoiceId(), invoice);
        return invoice;
    }

    public List<Invoice> findAll() {
        return new ArrayList<>(invoices.values());
    }
}
