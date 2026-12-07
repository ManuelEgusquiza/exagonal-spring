package com.acme.payment.domain.port.output;

import com.acme.payment.domain.aggregate.Payment;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PaymentRepository {
    Mono<Payment> save(Payment payment);

    Mono<Payment> findById(String paymentId);

    Flux<Payment> findAll();

    Mono<Void> deleteById(String paymentId);

}
