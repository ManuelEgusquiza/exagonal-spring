package com.acme.payment.application.service;

import com.acme.payment.application.mapper.PaymentMapper;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.usecase.GetPaymentUseCase;
import com.acme.payment.domain.exception.PaymentNotFoundException;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import reactor.core.publisher.Mono;

public class GetPaymentService implements GetPaymentUseCase {

  private final PaymentRepositoryPort repository;

  public GetPaymentService(
            PaymentRepositoryPort repository
    ) {
        this.repository = repository;
    }

    @Override
    public Mono<PaymentQuery> findById(String paymentId) {

        return repository
                .findById(paymentId)
                .switchIfEmpty(
                        Mono.error(new PaymentNotFoundException(paymentId)))
                .map(PaymentMapper::toQuery);
    }
}

