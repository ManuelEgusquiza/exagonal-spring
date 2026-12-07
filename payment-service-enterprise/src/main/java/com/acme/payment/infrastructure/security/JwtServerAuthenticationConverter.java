package com.acme.payment.infrastructure.security;

import io.jsonwebtoken.Claims;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.server.authentication.ServerAuthenticationConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.List;

@Component
public class JwtServerAuthenticationConverter implements ServerAuthenticationConverter {

  private final JwtService jwtService;

    public JwtServerAuthenticationConverter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

  @Override
  public Mono<Authentication> convert(ServerWebExchange exchange) {
   try {
     System.out.println("exchange = " + exchange);
        String authorization =
                exchange.getRequest()
                        .getHeaders()
                        .getFirst(HttpHeaders.AUTHORIZATION);

        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return Mono.empty();
        }

        String token = authorization.substring(7);
        Claims claims = jwtService.validateToken(token);

        /*List<String> roles =
                claims.get(
                        "roles",
                        List.class
                );*/

        @SuppressWarnings("unchecked")
        List<String> roles =
                (List<String>) claims.get("roles");
        //Porque Spring Security no trabaja con: List<String>
         // trabaja con:  Collection<GrantedAuthority>  Por eso se envuelven los roles en: SimpleGrantedAuthority
        Collection<GrantedAuthority>
                authorities = roles.stream()
                               .map(role -> (GrantedAuthority)
                                new SimpleGrantedAuthority(role))
                               .toList();

           // Se crea un objeto Authentication.
            return Mono.just(
                    new UsernamePasswordAuthenticationToken(
                            claims.getSubject(),
                            token,
                            authorities));



        } catch (Exception ex) {
            return Mono.empty();
        }
    }
}
