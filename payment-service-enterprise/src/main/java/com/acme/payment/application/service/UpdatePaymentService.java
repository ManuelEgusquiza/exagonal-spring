package com.acme.payment.application.service;

import com.acme.payment.application.command.UpdatePaymentCommand;
import com.acme.payment.application.mapper.PaymentMapper;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.usecase.UpdatePaymentUseCase;
import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.domain.exception.PaymentNotFoundException;
import com.acme.payment.domain.port.output.CurrentUserPort;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import com.acme.payment.domain.valueobject.CustomerCode;
import com.acme.payment.domain.valueobject.Money;
import com.acme.payment.domain.valueobject.ServiceCode;
import reactor.core.publisher.Mono;

import static com.acme.payment.domain.model.IdempotencyStatus.COMPLETED;
import static com.acme.payment.domain.model.IdempotencyStatus.FAILED;

public class UpdatePaymentService implements UpdatePaymentUseCase {

    private final PaymentRepositoryPort paymentRepositoryPort;
    private final CurrentUserPort currentUserPort;

    public UpdatePaymentService(PaymentRepositoryPort paymentRepositoryPort,
                                CurrentUserPort currentUserPort) {
        this.paymentRepositoryPort = paymentRepositoryPort;
        this.currentUserPort = currentUserPort;
    }


    @Override
    public Mono<PaymentQuery> update(UpdatePaymentCommand command) {

        return paymentRepositoryPort
                            .findById(command.paymentId())
                .switchIfEmpty(
                Mono.error(new PaymentNotFoundException(
                        command.paymentId())))
                            .flatMap(payment -> {

                                Money money = null;

                                if (command.amount() != null) {
                                    money = Money.of(
                                            command.amount(),
                                            payment.money().currency()
                                    );
                                }

                                payment.update(
                                        money,
                                        command.status());

                             /*   switch (command.status()) {
                                    case COMPLETED -> payment.complete();
                                    case FAILED -> payment.fail();
                                    case CANCELLED -> payment.cancel();
                                }*/

                                return paymentRepositoryPort.save(payment);
                            })

                .map(PaymentMapper::toQuery);
    }




}
