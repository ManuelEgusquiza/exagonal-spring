package com.acme.payment.infrastructure.adapter.input.rest.api;

import com.acme.payment.api.ApiApi;
import com.acme.payment.api.model.CreatePaymentRequest;
import com.acme.payment.api.model.PaymentResponse;
import com.acme.payment.application.usecase.*;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.CreatePaymentCommandMapper;
import com.acme.payment.infrastructure.adapter.input.rest.mapper.PaymentRestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PaymentController implements ApiApi {

   private final CreatePaymentUseCase createUseCase;
   private final CreatePaymentCommandMapper createPaymentCommandMapper;
   private final PaymentRestMapper  paymentRestMapper;

    @Override
    public Mono<ResponseEntity<PaymentResponse>> createPayment(
                                                UUID xCorrelationId,
                                                String idempotencyKey,
                                                Mono<CreatePaymentRequest> createPaymentRequest,
                                                ServerWebExchange exchange) {

        return createPaymentRequest
                .map(createPaymentCommandMapper::toCommand)
                .flatMap(command ->
                        createUseCase.create(idempotencyKey, command))
                .map(paymentRestMapper::toResponse)
                .map(ResponseEntity::ok);
    }
}
