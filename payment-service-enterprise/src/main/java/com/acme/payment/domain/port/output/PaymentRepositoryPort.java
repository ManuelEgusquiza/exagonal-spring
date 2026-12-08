package com.acme.payment.domain.port.output;

import com.acme.payment.domain.aggregate.Payment;
import reactor.core.publisher.Mono;

public interface PaymentRepositoryPort {
    Mono<Payment> save(Payment payment);

    Mono<Payment> findById(String paymentId);

    Mono<Void> deleteById(String paymentId);

}
