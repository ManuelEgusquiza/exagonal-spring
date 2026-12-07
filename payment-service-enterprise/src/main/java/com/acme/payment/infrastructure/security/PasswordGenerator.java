package com.acme.payment.infrastructure.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {

        String password =
                new BCryptPasswordEncoder().encode("admin123");

        System.out.println(password);
    }
}
