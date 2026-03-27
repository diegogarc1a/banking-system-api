package com.banking.user.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * SecurityConfig - Security configuration for User Service
 * 
 * En un ambiente real de banco:
 * - Se agregaría Spring Security con más capas
 * - Se implementaría RBAC (Role-Based Access Control)
 * - Se usaría OAuth2/OpenID Connect
 * - Se integraría con sistemas de auditoría
 */
@Configuration
public class SecurityConfig {

    /**
     * Password encoder using BCrypt
     * BCrypt es el estándar en la industria para encriptar passwords
     * Es resistente a ataques de fuerza bruta
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12); // Strength of 12 iterations
    }
}