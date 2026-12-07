package com.acme.payment.infrastructure.adapter.output.persistence;


import com.acme.payment.domain.exception.DuplicateRequestException;
import com.acme.payment.domain.model.IdempotencyRecord;
import com.acme.payment.infrastructure.persistence.document.IdempotencyDocument;
import com.acme.payment.infrastructure.persistence.mapper.IdempotencyDocumentMapper;
import com.acme.payment.infrastructure.persistence.repository.MongoIdempotencyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;


@Component
@RequiredArgsConstructor
public class IdempotencyRepositoryAdapter implements com.acme.payment.domain.port.output.IdempotencyRepository {
    private final MongoIdempotencyRepository repository;
    private final IdempotencyDocumentMapper mapper;

    @Override
    public Mono<IdempotencyRecord> findByKey(String key) {
        return repository
                .findById(key)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<IdempotencyRecord> save(IdempotencyRecord record) {

        return repository.save(mapper.toDocument(record))
                .map(mapper::toDomain)
                .onErrorMap(DuplicateRequestException.class,
                        ex -> new DuplicateRequestException("Duplicate Idempotency Key"));
    }

    @Override
    public Mono<Void> deleteByKey(String key) {
        return repository.deleteById(key);
    }
}
