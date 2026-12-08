package com.acme.payment.application.service;

import com.acme.payment.application.command.CreatePaymentCommand;
import com.acme.payment.application.mapper.PaymentMapper;
import com.acme.payment.application.util.HashUtils;
import com.acme.payment.domain.exception.DuplicateRequestException;
import com.acme.payment.domain.exception.IdempotencyPayloadMismatchException;
import com.acme.payment.domain.exception.IllegalStateForPaymentException;
import com.acme.payment.domain.model.IdempotencyStatus;
import com.acme.payment.domain.port.messaging.DomainEventPublisher;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.usecase.CreatePaymentUseCase;
import com.acme.payment.domain.model.IdempotencyRecord;
import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.domain.port.output.CurrentUserPort;
import com.acme.payment.domain.port.output.IdempotencyRepositoryPort;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import com.acme.payment.domain.valueobject.*;
import reactor.core.publisher.Mono;
import java.time.Instant;

public class CreatePaymentService implements CreatePaymentUseCase {

  private final PaymentRepositoryPort paymentRepository;
  private final IdempotencyRepositoryPort idempotencyRepository;
  private final DomainEventPublisher publisher;
  private final CurrentUserPort currentUserPort;

  public CreatePaymentService(
          PaymentRepositoryPort paymentRepository,
          IdempotencyRepositoryPort idempotencyRepository,
          CurrentUserPort currentUserPort,
          DomainEventPublisher publisher) {
        this.paymentRepository = paymentRepository;
        this.idempotencyRepository = idempotencyRepository;
        this.currentUserPort = currentUserPort;
        this.publisher = publisher;

  }

  @Override
  public Mono<PaymentQuery> create(String idempotencyKey, CreatePaymentCommand command) {
         String currentHash = HashUtils.sha256(command);

    return idempotencyRepository
                .findByKey(idempotencyKey)
                .doOnNext(record ->System.out.println("ENCONTRADO: " + record))
                .flatMap(existing -> {
                    // 1. Validar que el payload no haya cambiado para la misma llave
                    if (!existing.requestHash().equals(currentHash)) {
                        return Mono.error(
                                new IdempotencyPayloadMismatchException(idempotencyKey));
                    }
                    // 2. Caso COMPLETED: devolver pago existente
                    if (existing.status() == IdempotencyStatus.COMPLETED) {
                        return paymentRepository
                                .findById(existing.paymentId())
                                .switchIfEmpty(Mono.error(
                                        new IllegalStateForPaymentException(idempotencyKey)))
                                .map(PaymentMapper::toQuery);
                    }
                    // 3. Caso PROCESSING: bloquear petición concurrente
                    return Mono.error(new DuplicateRequestException("Request already processing"));
                })
                // 4. Caso NO EXISTE: registrar inicio y procesar
                .switchIfEmpty( Mono.defer(() -> {
                  return createPayment(command, idempotencyKey);
                    }));
    }

   private Mono<PaymentQuery> createPayment(CreatePaymentCommand command, String key) {

       String currentHash = HashUtils.sha256(command);

        IdempotencyRecord idempotency = new IdempotencyRecord(
                                                key,
                                                null,
                                                currentHash,
                                                null,
                                                IdempotencyStatus.PROCESSING,
                                                Instant.now());


       return currentUserPort.getUsername()
               .flatMap(username ->idempotencyRepository.save(idempotency)
                            .flatMap(record ->
                             {
                                Payment payment = Payment.create(new ServiceCode(command.serviceCode()),
                                                                new CustomerCode(command.customerCode()),
                                                                Money.of(command.amount(),
                                                                        command.currency()),
                                                                command.channel(),
                                                                username);

                                return paymentRepository.save(payment)
                                        .flatMap(saved -> {

                                        IdempotencyRecord completed =  new IdempotencyRecord(key,
                                                                        saved.paymentId().value(),
                                                                         record.requestHash(),
                                                                        null,
                                                                        IdempotencyStatus.COMPLETED,
                                                                        Instant.now());

                                            return idempotencyRepository.save(completed)
                                                                        .thenReturn(saved);
                                        });
                             })
               )
                .doOnSuccess(this::publishDomainEvents)
                .onErrorResume(ex ->
                               idempotencyRepository
                                       .deleteByKey(key)
                                       .then(Mono.error(ex)))
                .map(PaymentMapper::toQuery);
    }


    private void publishDomainEvents(Payment payment) {
        for (var event : payment.pullDomainEvents()) {
            try {
                publisher.publish(event);
            } catch (Exception ex) {
                // Loggear fallo de publicación
            }
        }
    }



}