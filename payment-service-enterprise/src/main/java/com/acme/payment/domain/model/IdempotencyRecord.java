package com.acme.payment.domain.model;

import java.time.Instant;

public record IdempotencyRecord(

        String id,
        String paymentId,
        String requestHash,
        String response,
        IdempotencyStatus status,
        Instant createdAt

) {

}