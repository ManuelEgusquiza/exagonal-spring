package com.acme.payment.infrastructure.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.SecurityWebFiltersOrder;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.AuthenticationWebFilter;

@Configuration
@EnableWebFluxSecurity
@RequiredArgsConstructor
public class SecurityConfiguration {

    private final JwtAuthenticationManager authenticationManager;
    private final JwtServerAuthenticationConverter converter;

    @Bean
    public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityWebFilterChain securityFilterChain(ServerHttpSecurity http) {

        AuthenticationWebFilter jwtFilter = new AuthenticationWebFilter(authenticationManager);

        jwtFilter.setServerAuthenticationConverter(converter);

        return http.csrf(ServerHttpSecurity
                        .CsrfSpec::disable)
                .formLogin(ServerHttpSecurity
                        .FormLoginSpec::disable)
                .httpBasic(ServerHttpSecurity
                        .HttpBasicSpec::disable)
                .addFilterAt(jwtFilter,SecurityWebFiltersOrder.AUTHENTICATION)

                .authorizeExchange(exchanges ->
                        exchanges.pathMatchers(
                                        "/api/v1/auth/**")
                                .permitAll()
                                .pathMatchers(
                                        "/swagger-ui/**")
                                .permitAll()
                                .pathMatchers(
                                        "/v3/api-docs/**")
                                .permitAll()
                                .pathMatchers(
                                        HttpMethod.GET,
                                        "/api/v1/payments/**")
                                .hasAnyRole(
                                        "VIEWER",
                                        "OPERATOR",
                                        "ADMIN")
                                .pathMatchers(
                                        HttpMethod.POST,
                                        "/api/v1/payments/**")
                                .hasAnyRole("OPERATOR",
                                        "ADMIN")
                                .pathMatchers(
                                        HttpMethod.PUT,
                                        "/api/v1/payments/**")
                                .hasRole("ADMIN")
                                .pathMatchers(
                                        HttpMethod.DELETE,
                                        "/api/v1/payments/**")
                                .hasRole("ADMIN")
                                .pathMatchers(
                                        HttpMethod.OPTIONS,
                                        "/**"
                                )
                                .permitAll()
                                .anyExchange()
                                .authenticated())
                .build();
    }
}
