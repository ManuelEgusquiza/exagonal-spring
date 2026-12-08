package com.acme.payment.application.service;

import com.acme.payment.application.mapper.PaymentMapper;
import com.acme.payment.application.query.PagedResponse;
import com.acme.payment.application.query.SearchPaymentsQuery;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.usecase.ListPaymentsUseCase;
import com.acme.payment.domain.port.output.PaymentQueryRepositoryPort;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.PaymentRestMapper;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class ListPaymentsService implements ListPaymentsUseCase {

    private final PaymentQueryRepositoryPort paymentQueryRepositoryPort;

    public ListPaymentsService(PaymentQueryRepositoryPort paymentQueryRepositoryPort) {
        this.paymentQueryRepositoryPort = paymentQueryRepositoryPort;
    }

    @Override
    public Mono<PagedResponse<PaymentQuery>> findAll(
            SearchPaymentsQuery query) {

        return paymentQueryRepositoryPort.findByServiceCodeAndStatus(query);
              //  .map(paymentRestMapper::toQuery);
    }
}
