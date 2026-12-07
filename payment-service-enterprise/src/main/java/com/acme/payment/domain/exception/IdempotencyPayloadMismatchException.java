package com.acme.payment.domain.exception;

public class IdempotencyPayloadMismatchException extends RuntimeException {

    public IdempotencyPayloadMismatchException(String idempotencyKey) {
        super("La llave ya fue usada con otros datos" + idempotencyKey);
    }
}
