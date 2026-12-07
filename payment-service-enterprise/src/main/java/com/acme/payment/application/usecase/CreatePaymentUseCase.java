package com.acme.payment.application.usecase;

import com.acme.payment.application.command.CreatePaymentCommand;
import com.acme.payment.application.query.PaymentQuery;
import reactor.core.publisher.Mono;

public interface CreatePaymentUseCase {

    Mono<PaymentQuery> create(String idempotencyKey, CreatePaymentCommand command);
}
