package com.acme.payment.infrastructure.adapter.input.rest.exception;

public class CreatePaymentReponseMappingException extends RuntimeException {
    public CreatePaymentReponseMappingException( Throwable cause)  {
        super("Se genera un problema con el mapper de campos.");
    }
}
