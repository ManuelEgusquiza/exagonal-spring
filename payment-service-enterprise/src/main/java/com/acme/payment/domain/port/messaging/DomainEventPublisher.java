package com.acme.payment.domain.port.messaging;

public interface DomainEventPublisher {

    void publish(Object event);

}