package com.acme.payment.infrastructure.adapter.input.rest.exception;

public record ValidationError(String field,
                              String message) {
}
