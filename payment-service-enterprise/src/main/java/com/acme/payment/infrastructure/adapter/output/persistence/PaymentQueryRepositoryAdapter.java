package com.acme.payment.infrastructure.adapter.output.persistence;


import com.acme.payment.application.query.PagedResponse;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.query.SearchPaymentsQuery;
import com.acme.payment.domain.port.output.PaymentQueryRepositoryPort;
import com.acme.payment.infrastructure.persistence.document.PaymentDocument;
import com.acme.payment.infrastructure.persistence.mapper.PaymentDocumentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PaymentQueryRepositoryAdapter implements PaymentQueryRepositoryPort {

    private final ReactiveMongoTemplate mongoTemplate;

    @Override
    public Mono<PagedResponse<PaymentQuery>> findByServiceCodeAndStatus(SearchPaymentsQuery query) {

        Query mongoQuery = new Query();

        if (query.serviceCode() != null) {
            mongoQuery.addCriteria(
                    Criteria.where("serviceCode")
                            .is(query.serviceCode())
            );
        }

        if (query.status() != null) {
            mongoQuery.addCriteria(
                    Criteria.where("status")
                            .is(query.status().name())
            );
        }

        Query countQuery = Query.of(mongoQuery);

        mongoQuery.with(PageRequest.of(query.page(), query.size()));

        Mono<List<PaymentQuery>> contentMono =
                mongoTemplate.find(
                                mongoQuery,
                                PaymentDocument.class
                        )
                        .map(PaymentDocumentMapper::toQuery)
                        .collectList();

        Mono<Long> totalMono =
                mongoTemplate.count(
                        countQuery,
                        PaymentDocument.class
                );

        return Mono.zip(contentMono, totalMono)
                .map(tuple -> {

                    List<PaymentQuery> content = tuple.getT1();
                    long totalElements = tuple.getT2();

                    int totalPages = (int) Math.ceil((double) totalElements / query.size());

                    return new PagedResponse<>(
                            content,
                            query.page(),
                            query.size(),
                            totalElements,
                            totalPages
                    );
                });
    }
}
