package com.acme.payment.domain.exception;

public class IllegalStateForPaymentException extends RuntimeException {
    public IllegalStateForPaymentException(String idempotencyKey) {
        super("Payment not found for idempotency key"+ idempotencyKey);
    }
}
