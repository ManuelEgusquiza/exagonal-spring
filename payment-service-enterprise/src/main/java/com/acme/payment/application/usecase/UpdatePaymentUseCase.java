package com.acme.payment.application.usecase;

import com.acme.payment.application.command.UpdatePaymentCommand;
import com.acme.payment.application.query.PaymentQuery;
import reactor.core.publisher.Mono;

public interface UpdatePaymentUseCase {

    Mono<PaymentQuery> update(
            UpdatePaymentCommand command
    );
}
