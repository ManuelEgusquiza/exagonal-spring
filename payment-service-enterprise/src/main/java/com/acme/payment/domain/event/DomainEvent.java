package com.acme.payment.domain.event;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
}
