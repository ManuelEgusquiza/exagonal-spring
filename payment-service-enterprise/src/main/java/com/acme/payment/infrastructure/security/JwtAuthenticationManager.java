package com.acme.payment.infrastructure.security;

import com.acme.payment.infrastructure.security.persistence.UserDocument;
import com.acme.payment.infrastructure.security.persistence.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import static org.springframework.data.mongodb.core.aggregation.ArrayOperators.Filter.filter;


@Component
@RequiredArgsConstructor
public class JwtAuthenticationManager implements ReactiveAuthenticationManager {

    private final UserRepository repository;

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        String username = authentication.getName();

        return repository
                .findByUsername(username)
                /*.switchIfEmpty(Mono.error(new BadCredentialsException(
                                        "Usuario no existe")))*/
                .filter(UserDocument::isStatus)
                .switchIfEmpty(Mono
                        .error(new DisabledException("Usuario deshabilitado")))
                .map(user ->
                        new UsernamePasswordAuthenticationToken(
                                authentication.getPrincipal(),
                                authentication.getCredentials(),
                                authentication.getAuthorities()
                        )
                );
    }
}
