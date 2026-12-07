package com.acme.payment.infrastructure.persistence.repository;

import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.infrastructure.persistence.document.PaymentDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface MongoPaymentRepository extends ReactiveMongoRepository<PaymentDocument, String> {

  Mono<Payment> save(Payment payment);

  Mono<PaymentDocument> findById (String paymentId);
}
