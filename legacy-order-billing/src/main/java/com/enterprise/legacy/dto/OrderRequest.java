package com.enterprise.legacy.dto;

import com.enterprise.legacy.model.OrderItem;
import java.util.List;

public class OrderRequest {
    private final long customerId;
    private final List<OrderItem> items;
    private final String promoCode;

    public OrderRequest(long customerId, List<OrderItem> items, String promoCode) {
        this.customerId = customerId;
        this.items = items;
        this.promoCode = promoCode;
    }

    public long getCustomerId() { return customerId; }
    public List<OrderItem> getItems() { return items; }
    public String getPromoCode() { return promoCode; }
}
