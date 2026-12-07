package com.acme.payment.infrastructure.configuration;

import com.acme.payment.domain.port.messaging.DomainEventPublisher;
import com.acme.payment.application.service.*;
import com.acme.payment.application.usecase.*;
import com.acme.payment.domain.port.output.CurrentUserPort;
import com.acme.payment.domain.port.output.IdempotencyRepository;
import com.acme.payment.domain.port.output.PaymentRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    @Bean
    CreatePaymentUseCase createPaymentUseCase(
            PaymentRepository paymentRepository,
            IdempotencyRepository idempotencyRepository,
            CurrentUserPort currentUserPort,
            DomainEventPublisher publisher) {

        return new CreatePaymentService(
                    paymentRepository,
                    idempotencyRepository,
                    currentUserPort,
                    publisher);
    }

    @Bean
    GetPaymentUseCase getPaymentUseCase(PaymentRepository repository) {
        return new GetPaymentService(repository);
    }

    @Bean
    ListPaymentsUseCase listPaymentsUseCase(PaymentRepository repository) {
        return new ListPaymentsService(repository);
    }

    @Bean
    UpdatePaymentUseCase updatePaymentUseCase(PaymentRepository repository) {
        return new UpdatePaymentService(repository);
    }

    @Bean
    DeletePaymentUseCase deletePaymentUseCase(PaymentRepository repository) {
        return new DeletePaymentService(repository);
    }
}
