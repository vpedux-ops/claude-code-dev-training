package com.enterprise.legacy.controller;

import com.enterprise.legacy.dto.OrderRequest;
import com.enterprise.legacy.dto.OrderResponse;
import com.enterprise.legacy.service.OrderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Primary Entry Point for Lab 1B-2 End-to-End Call-Graph Tracing.
 */
public class OrderController {
    private static final Logger log = LoggerFactory.getLogger(OrderController.class);
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    public OrderResponse submitOrder(OrderRequest request) {
        log.info("Received order request for customerId={} items={}",
                request != null ? request.getCustomerId() : null,
                request != null && request.getItems() != null ? request.getItems().size() : 0);
        return orderService.placeOrder(request);
    }
}
