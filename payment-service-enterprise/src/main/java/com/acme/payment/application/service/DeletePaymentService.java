package com.acme.payment.application.service;

import com.acme.payment.application.usecase.DeletePaymentUseCase;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import reactor.core.publisher.Mono;

public class DeletePaymentService  implements DeletePaymentUseCase {

    private final PaymentRepositoryPort repository;

    public DeletePaymentService(PaymentRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public Mono<Void> delete(String paymentId) {
        return repository.deleteById(paymentId);
    }
}