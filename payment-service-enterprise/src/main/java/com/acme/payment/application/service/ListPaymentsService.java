package com.acme.payment.application.service;

import com.acme.payment.application.mapper.PaymentMapper;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.usecase.ListPaymentsUseCase;
import com.acme.payment.domain.port.output.PaymentRepository;
import reactor.core.publisher.Flux;

public class ListPaymentsService implements ListPaymentsUseCase {

    private final PaymentRepository repository;

    public ListPaymentsService(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<PaymentQuery> findAll() {
        return repository
                .findAll()
                .map(PaymentMapper::toQuery);
    }
}
