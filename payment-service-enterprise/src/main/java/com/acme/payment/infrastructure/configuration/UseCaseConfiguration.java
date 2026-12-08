package com.acme.payment.infrastructure.configuration;

import com.acme.payment.domain.port.messaging.DomainEventPublisher;
import com.acme.payment.application.service.*;
import com.acme.payment.application.usecase.*;
import com.acme.payment.domain.port.output.CurrentUserPort;
import com.acme.payment.domain.port.output.IdempotencyRepositoryPort;
import com.acme.payment.domain.port.output.PaymentQueryRepositoryPort;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {

    @Bean
    CreatePaymentUseCase createPaymentUseCase(
            PaymentRepositoryPort paymentRepositoryPort,
            IdempotencyRepositoryPort idempotencyRepositoryPort,
            CurrentUserPort currentUserPort,
            DomainEventPublisher publisher) {

        return new CreatePaymentService(
                paymentRepositoryPort,
                idempotencyRepositoryPort,
                    currentUserPort,
                    publisher);
    }

    @Bean
    GetPaymentUseCase getPaymentUseCase(PaymentRepositoryPort repository) {
        return new GetPaymentService(repository);
    }

    @Bean
    ListPaymentsUseCase listPaymentsUseCase(PaymentQueryRepositoryPort repository) {
        return new ListPaymentsService(repository);
    }

    @Bean
    UpdatePaymentUseCase updatePaymentUseCase(PaymentRepositoryPort paymentRepositoryPort,
                                              CurrentUserPort currentUserPort) {
        return new UpdatePaymentService(paymentRepositoryPort,currentUserPort);
    }

    @Bean
    DeletePaymentUseCase deletePaymentUseCase(PaymentRepositoryPort repository) {
        return new DeletePaymentService(repository);
    }
}
