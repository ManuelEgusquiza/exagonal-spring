package com.acme.payment.application.service;

import com.acme.payment.application.command.UpdatePaymentCommand;
import com.acme.payment.application.mapper.PaymentMapper;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.usecase.UpdatePaymentUseCase;
import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.domain.port.output.PaymentRepository;
import com.acme.payment.domain.valueobject.CustomerCode;
import com.acme.payment.domain.valueobject.Money;
import com.acme.payment.domain.valueobject.ServiceCode;
import reactor.core.publisher.Mono;

public class UpdatePaymentService  implements UpdatePaymentUseCase {

    private final PaymentRepository repository;

    public UpdatePaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<PaymentQuery> update(UpdatePaymentCommand command) {

        return repository
                .findById(command.paymentId())
                .flatMap(payment -> {
                    switch (command.status()) {
                        case "COMPLETED" -> payment.complete();
                        case "FAILED" -> payment.fail();
                        case "CANCELLED" -> payment.cancel();
                    }
                    Payment pay = Payment.create(new ServiceCode(command.serviceCode()),
                            new CustomerCode(command.customerCode()),
                            Money.of(command.amount(),
                                    command.currency()),
                            command.channel(),
                            null
                            );
                    return repository.save(payment);
                })
                .map(PaymentMapper::toQuery);
    }
}
