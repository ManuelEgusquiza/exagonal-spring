package com.acme.payment.application.usecase;

import reactor.core.publisher.Mono;

public interface DeletePaymentUseCase {

    Mono<Void> delete(
            String paymentId
    );
}
