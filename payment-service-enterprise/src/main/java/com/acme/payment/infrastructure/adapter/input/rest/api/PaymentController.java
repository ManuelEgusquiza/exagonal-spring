package com.acme.payment.infrastructure.adapter.input.rest.api;

import com.acme.payment.api.ApiApi;
import com.acme.payment.api.model.*;
import com.acme.payment.application.query.PagedResponse;
import com.acme.payment.application.query.SearchPaymentsQuery;
import com.acme.payment.application.usecase.*;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.CreatePaymentCommandMapper;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.ListPaymentStatusCommandMapper;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.PaymentRestMapper;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.UpdatePaymentCommandMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PaymentController implements ApiApi {

    private final CreatePaymentUseCase createPaymentUseCase;
    private final UpdatePaymentUseCase updatePaymentUseCase;
    private final CreatePaymentCommandMapper createPaymentCommandMapper;
    private final UpdatePaymentCommandMapper updatePaymentCommandMapper;
    private final PaymentRestMapper paymentRestMapper;
    private final ListPaymentsUseCase listPaymentsUseCase;
    private final ListPaymentStatusCommandMapper listPaymentStatusCommandMapper;

    @Override
    public Mono<ResponseEntity<PaymentResponse>> createPayment(
            UUID xCorrelationId,
            String idempotencyKey,
            Mono<CreatePaymentRequest> createPaymentRequest,
            ServerWebExchange exchange) {

        return createPaymentRequest
                .map(createPaymentCommandMapper::toCommand)
                .flatMap(command ->
                        createPaymentUseCase.create(idempotencyKey, command))
                .map(paymentRestMapper::toResponse)
                .map(ResponseEntity::ok);
    }

    @Override
    public Mono<ResponseEntity<PaymentResponse>> updatePayment(
            String paymentId,
            String idempotencyKey,
            UUID xCorrelationId,
            Mono<UpdatePaymentRequest> updatePaymentRequest,
            ServerWebExchange exchange) {

        return updatePaymentRequest
                .map(updateRequest
                        -> updatePaymentCommandMapper.toCommand(updateRequest, paymentId))
                .flatMap(updatePaymentUseCase::update)
                .map(paymentRestMapper::toResponse)
                .map(ResponseEntity::ok);
    }


    public Mono<ResponseEntity<PagedPaymentResponse>> getPayments(
            String serviceCode,
            PaymentStatus status,
            Integer page,
            Integer size,
            ServerWebExchange exchange
    ) {

        SearchPaymentsQuery query =
                new SearchPaymentsQuery(
                        serviceCode,
                        listPaymentStatusCommandMapper.toDomainStatus(status),
                        page,
                        size
                );

        return listPaymentsUseCase.findAll(query)
                .map(result -> {

                    PagedPaymentResponse response = new PagedPaymentResponse();

                    response.setContent(
                            result.content()
                                    .stream()
                                    .map(paymentRestMapper::toResponse)
                                    .toList()
                    );

                    response.setPage(result.page());
                    response.setSize(result.size());
                    response.setTotalElements(result.totalElements());
                    response.setTotalPages(result.totalPages());

                    return ResponseEntity.ok(response);
                });
    }

}