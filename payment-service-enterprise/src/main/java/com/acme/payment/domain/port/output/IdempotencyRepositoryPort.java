package com.acme.payment.domain.port.output;

import com.acme.payment.domain.model.IdempotencyRecord;
import reactor.core.publisher.Mono;

public interface IdempotencyRepositoryPort {

    Mono<IdempotencyRecord> findByKey(String key);
    Mono<IdempotencyRecord> save(IdempotencyRecord record);
    Mono<Void> deleteByKey(String key);
}

