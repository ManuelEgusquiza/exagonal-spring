package com.acme.payment.domain.event;

import java.time.Instant;

public record PaymentCreatedEvent(String paymentId, Instant occurredOn) implements DomainEvent {

    public PaymentCreatedEvent(String paymentId) {
        this(paymentId, Instant.now());
    }
}