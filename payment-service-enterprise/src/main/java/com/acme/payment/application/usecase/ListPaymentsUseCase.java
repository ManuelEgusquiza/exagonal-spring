package com.acme.payment.application.usecase;

import com.acme.payment.application.query.PaymentQuery;
import reactor.core.publisher.Flux;

public interface ListPaymentsUseCase {

    Flux<PaymentQuery> findAll();
}
