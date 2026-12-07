package com.acme.payment.infrastructure.adapter.input.rest.exception;

public class ErrorCodes {
    private ErrorCodes() {
    }

    public static final String PAYMENT_NOT_FOUND =
            "PAYMENT_NOT_FOUND";

    public static final String DUPLICATE_REQUEST =
            "DUPLICATE_REQUEST";

    public static final String VALIDATION_ERROR =
            "VALIDATION_ERROR";

    public static final String INTERNAL_ERROR =
            "INTERNAL_ERROR";
}
