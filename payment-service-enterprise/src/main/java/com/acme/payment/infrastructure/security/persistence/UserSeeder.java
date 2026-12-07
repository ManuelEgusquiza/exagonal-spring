package com.acme.payment.infrastructure.security.persistence;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import reactor.core.publisher.Mono;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class UserSeeder {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner seedAdmin() {

        return args -> {
            userRepository.findByUsername("admin")
                    .switchIfEmpty(
                            Mono.defer(() ->
                            userRepository.save(
                                    UserDocument.builder()
                                            .username("admin")
                                            .password(passwordEncoder.encode(
                                                            "admin123"))
                                            .status(true)
                                            .roles(List.of("ROLE_ADMIN"))
                                            .build()
                            )
                        )
                    )
                    .doOnNext(user ->
                            System.out.println("USUARIO: " + user))
                    .doOnError(Throwable::printStackTrace)
                    .subscribe();
        };
    }
}