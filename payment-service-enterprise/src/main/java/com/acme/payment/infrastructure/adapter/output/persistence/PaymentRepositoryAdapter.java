package com.acme.payment.infrastructure.adapter.output.persistence;

import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.domain.port.output.PaymentRepositoryPort;
import com.acme.payment.infrastructure.persistence.mapper.PaymentDocumentMapper;
import com.acme.payment.infrastructure.persistence.repository.MongoPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepositoryPort {

  private final MongoPaymentRepository mongoPaymentRepository;

    @Override
    public Mono<Payment> save(Payment payment) {
        return mongoPaymentRepository.save(PaymentDocumentMapper.toDocument(payment))
                         .map(PaymentDocumentMapper::toDomain);
    }

    @Override
    public Mono<Payment> findById(String paymentId) {
        return mongoPaymentRepository
                .findById(paymentId)
                .map(PaymentDocumentMapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(String paymentId) {

      return mongoPaymentRepository.deleteById(paymentId);
    }
}
