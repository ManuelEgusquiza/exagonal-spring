package com.acme.payment.domain.port.output;

import com.acme.payment.application.query.PagedResponse;
import com.acme.payment.application.query.PaymentQuery;
import com.acme.payment.application.query.SearchPaymentsQuery;
import com.acme.payment.domain.aggregate.Payment;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PaymentQueryRepositoryPort {

    Mono<PagedResponse<PaymentQuery>> findByServiceCodeAndStatus(
            SearchPaymentsQuery query);
}
