package com.acme.payment.infrastructure.persistence.repository;

import com.acme.payment.domain.model.IdempotencyRecord;
import com.acme.payment.infrastructure.persistence.document.IdempotencyDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface MongoIdempotencyRepository extends ReactiveMongoRepository<IdempotencyDocument, String> {

  //  Mono<IdempotencyDocument> findById(String key);

    //Mono<IdempotencyRecord> save(IdempotencyRecord record);

   //Mono<Void> deleteByKey(String key);
}
