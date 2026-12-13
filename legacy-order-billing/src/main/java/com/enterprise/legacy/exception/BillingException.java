package com.enterprise.legacy.exception;

public class BillingException extends RuntimeException {
    public BillingException(String message, Throwable cause) {
        super(message, cause);
    }
}
