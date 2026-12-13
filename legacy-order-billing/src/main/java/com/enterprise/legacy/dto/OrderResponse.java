package com.enterprise.legacy.dto;

import java.math.BigDecimal;

public class OrderResponse {
    private final long orderId;
    private final String invoiceNumber;
    private final BigDecimal totalAmount;
    private final String status;

    public OrderResponse(long orderId, String invoiceNumber, BigDecimal totalAmount, String status) {
        this.orderId = orderId;
        this.invoiceNumber = invoiceNumber;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public long getOrderId() { return orderId; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
}
