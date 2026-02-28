package com.example.FB20260227_orden_produccion.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Desactivamos esto para que Postman pueda enviar datos
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().authenticated() // ¡ESTA ES LA REGLA! Todo requiere estar autenticado
                );

        return http.build();
    }
}
