package com.acme.payment.infrastructure.security;

import com.acme.payment.infrastructure.security.dto.LoginRequest;
import com.acme.payment.infrastructure.security.dto.LoginResponse;
import com.acme.payment.infrastructure.security.persistence.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public Mono<LoginResponse> login(@RequestBody LoginRequest request) {
        return userRepository
                .findByUsername(request.username())
                .switchIfEmpty(
                        Mono.error(new BadCredentialsException(
                                        "Invalid credentials")))
                .flatMap(user -> {
                    if (!passwordEncoder.matches(request.password(), user.getPassword())) {
                        return Mono.error(
                                new BadCredentialsException("Invalid credentials"));
                    }

                    String token =  jwtService.generateToken(
                                    user.getUsername(),
                                    user.getRoles());

                    return Mono.just(new LoginResponse(token));
                });
    }
}
