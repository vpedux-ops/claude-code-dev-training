package com.enterprise.legacy.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Invoice {
    private long invoiceId;
    private long orderId;
    private String invoiceNumber;
    private BigDecimal amountDue;
    private PaymentStatus paymentStatus;
    private LocalDateTime issuedAt;

    public Invoice(long invoiceId, long orderId, String invoiceNumber, BigDecimal amountDue, PaymentStatus paymentStatus) {
        this.invoiceId = invoiceId;
        this.orderId = orderId;
        this.invoiceNumber = invoiceNumber;
        this.amountDue = amountDue;
        this.paymentStatus = paymentStatus;
        this.issuedAt = LocalDateTime.now();
    }

    public long getInvoiceId() { return invoiceId; }
    public long getOrderId() { return orderId; }
    public String getInvoiceNumber() { return invoiceNumber; }
    public BigDecimal getAmountDue() { return amountDue; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
}
