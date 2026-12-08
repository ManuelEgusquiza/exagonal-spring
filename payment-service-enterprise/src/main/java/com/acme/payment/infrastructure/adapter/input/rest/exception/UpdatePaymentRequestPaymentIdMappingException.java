package com.acme.payment.infrastructure.adapter.input.rest.exception;

public class UpdatePaymentRequestPaymentIdMappingException extends RuntimeException {
    public UpdatePaymentRequestPaymentIdMappingException() {
        super("PaymentId debe ser valido.");
    }
}
