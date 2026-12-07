package com.acme.payment.infrastructure.adapter.input.rest.exception;

import java.time.Instant;

public record ApiErrorResponse(String code,
                               String message,
                               String correlationId,
                               Instant timestamp) {
}
