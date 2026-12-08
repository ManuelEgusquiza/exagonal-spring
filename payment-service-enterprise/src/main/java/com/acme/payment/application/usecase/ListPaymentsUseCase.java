package com.acme.payment.application.usecase;

import com.acme.payment.application.query.PagedResponse;
import com.acme.payment.application.query.SearchPaymentsQuery;
import com.acme.payment.application.query.PaymentQuery;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ListPaymentsUseCase {

    //Flux<PaymentQuery> findAll(SearchPaymentsQuery query);

    Mono<PagedResponse<PaymentQuery>> findAll(
            SearchPaymentsQuery query);
}
