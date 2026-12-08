package com.acme.payment.infrastructure.persistence.repository;

import com.acme.payment.domain.aggregate.Payment;
import com.acme.payment.infrastructure.persistence.document.PaymentDocument;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface MongoPaymentRepository extends ReactiveMongoRepository<PaymentDocument, String> {

  Mono<PaymentDocument> findById (String paymentId);

}
