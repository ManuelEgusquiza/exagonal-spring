package com.acme.payment.infrastructure.adapter.output.persistence;

import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.infrastructure.persistence.mapper.PaymentDocumentMapper;
import com.acme.payment.infrastructure.persistence.repository.MongoPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements com.acme.payment.domain.port.output.PaymentRepository {

  private final MongoPaymentRepository repository;

    @Override
    public Mono<Payment> save(Payment payment) {
        return repository.save(PaymentDocumentMapper.toDocument(payment))
                         .map(PaymentDocumentMapper::toDomain);
    }

    @Override
    public Mono<Payment> findById(String paymentId) {
        return repository
                .findById(paymentId)
                .map(PaymentDocumentMapper::toDomain);
    }

    @Override
    public Flux<Payment> findAll() {
        return repository
                .findAll()
                .map(PaymentDocumentMapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(String paymentId) {

      return repository.deleteById(paymentId);
    }
}
