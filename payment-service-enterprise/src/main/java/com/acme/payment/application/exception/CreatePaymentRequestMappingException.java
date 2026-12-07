package com.acme.payment.application.exception;

public class CreatePaymentRequestMappingException extends RuntimeException {

    public CreatePaymentRequestMappingException( Throwable cause)  {
        super("Se genera un problema con el mapper de campos.");
    }
}
