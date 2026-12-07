package com.acme.payment.application.usecase;

import com.acme.payment.application.query.PaymentQuery;
import reactor.core.publisher.Mono;

public interface GetPaymentUseCase {

    Mono<PaymentQuery> findById(
            String paymentId
    );
}
