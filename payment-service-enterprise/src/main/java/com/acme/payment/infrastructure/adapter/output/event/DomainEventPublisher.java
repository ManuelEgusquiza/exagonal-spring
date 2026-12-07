package com.acme.payment.infrastructure.adapter.output.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DomainEventPublisher implements com.acme.payment.domain.port.messaging.DomainEventPublisher {

    @Override
    public void publish(Object event) {
        log.info("Publishing event {}", event);
    }
}
