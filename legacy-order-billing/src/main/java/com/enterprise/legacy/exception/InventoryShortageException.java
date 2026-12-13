package com.enterprise.legacy.exception;

public class InventoryShortageException extends RuntimeException {
    public InventoryShortageException(String sku) {
        super("Insufficient inventory for SKU: " + sku);
    }
}
