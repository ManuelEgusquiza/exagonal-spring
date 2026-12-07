package com.acme.payment.domain.port.output;

import reactor.core.publisher.Mono;

import java.util.Set;

public interface CurrentUserPort {
    Mono<String> getUsername();
    Mono<Set<String>> getRoles();
}
