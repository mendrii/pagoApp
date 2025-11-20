package com.example.PagoApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.annotation.Configuration;

@Configuration

public class SecuriryConfig {
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Deshabilitar CSRF para el webhook
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/pagos/confirmar").permitAll() // El webhook de Flow es público
                .requestMatchers("/api/pagos/iniciar").authenticated() // Iniciar pago requiere que el usuario esté logueado
                .anyRequest().authenticated()
            );
            // ... resto de tu configuración de JWT, etc.
        return http.build();
    }
}

