package com.acme.payment.infrastructure.adapter.input.rest.exception;

import com.acme.payment.domain.exception.DuplicateRequestException;
import com.acme.payment.application.exception.InvalidCurrencyException;
import com.acme.payment.domain.exception.PaymentNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebInputException;

import java.net.URI;
import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(InvalidCurrencyException.class)
    public ProblemDetail handleMoneyBadRequest(InvalidCurrencyException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Currency invalid");
        problem.setDetail(ex.getMessage());
        problem.setType(URI.create(
                "https://api.payment/errors/payment-not-found")
        );
        return problem;
    }
    @ExceptionHandler(UpdatePaymentRequestPaymentIdMappingException.class)
    public ProblemDetail handleMoneyBadRequest(UpdatePaymentRequestPaymentIdMappingException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("PaymentId invalid");
        problem.setDetail(ex.getMessage());
        problem.setType(URI.create(
                "https://api.payment/errors/payment-not-found")
        );
        return problem;
    }



    @ExceptionHandler(CreatePaymentReponseMappingException.class)
    public ProblemDetail handleMoneyBadRequest(CreatePaymentReponseMappingException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Currency invalid");
        problem.setDetail(ex.getMessage());
        problem.setType(URI.create("https://api.payment/errors/payment-not-found"));
        return problem;
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ProblemDetail handleNotFound(PaymentNotFoundException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problem.setTitle("Payment not found");
        problem.setDetail(ex.getMessage());
        problem.setType(URI.create(
                        "https://api.payment/errors/payment-not-found")
        );
        return problem;
    }

    @ExceptionHandler(DuplicateRequestException.class)
    public ProblemDetail handleDuplicate(DuplicateRequestException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.CONFLICT);
        problem.setTitle("Duplicate request");
        problem.setDetail(ex.getMessage());
        problem.setType(URI.create(
                        "https://api.payment/errors/idempotency-conflict")
        );
        return problem;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleValidation(IllegalArgumentException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Validation error");
        problem.setDetail(ex.getMessage());
        return problem;
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public ProblemDetail handleValidation(WebExchangeBindException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Validation error");
        problem.setDetail(ex.getMessage());
        problem.setProperty(
                "errors",
                ex.getFieldErrors()
                        .stream()
                        .map(error -> new ValidationError(
                                        error.getField(),
                                        error.getDefaultMessage())
                        )
                        .toList()
        );
        return problem;
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleInvalidPayload(
            HttpMessageNotReadableException ex) {

        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        problem.setTitle("Formato de solicitud inválido");
        problem.setDetail("Uno o más campos contienen valores inválidos.");

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(ServerWebInputException.class)
    public ResponseEntity<ProblemDetail> handleServerWebInputException(
            ServerWebInputException ex) {

        Throwable root = ex.getMostSpecificCause();

        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problem.setTitle("Bad Request");

        if (root != null) {
            problem.setDetail(root.getMessage());
        } else {
            problem.setDetail(ex.getReason());
        }
        problem.setType(URI.create("https://dominio.payment.com"));
      //  problem.setTitle("Bad Request, formato de solicitud inválido");
      //  problem.setDetail(ex.getReason());

        return ResponseEntity.badRequest().body(problem);
    }




    @ExceptionHandler(Exception.class)
    public ProblemDetail handleUnexpected(Exception ex) {
        ProblemDetail problem =
                ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);
        problem.setTitle("Unexpected error");
        problem.setDetail(ex.getMessage());
        return problem;
    }
}
