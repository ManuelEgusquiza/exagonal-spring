package com.acme.payment.infrastructure.adapter.input.rest.exception;

public class UpdatePaymentRequestMappingException extends RuntimeException {
    public UpdatePaymentRequestMappingException() {
        super("Se genero un error en mappeo de campos para update payment.");
    }
}
