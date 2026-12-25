package com.nucleus.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class GatewaySecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        return http
                .csrf(ServerHttpSecurity.CsrfSpec::disable)
                .authorizeExchange(exchanges -> exchanges
                        .pathMatchers(HttpMethod.OPTIONS).permitAll()
                        
                        // Permit public endpoints
                        .pathMatchers("/api/auth/login", 
                                      "/api/auth/signup", 
                                      "/oauth2/**", 
                                      "/login/**").permitAll()
                        .pathMatchers(HttpMethod.GET, "/api/templates/**").permitAll()
                        .pathMatchers("/api/playground/**").permitAll()
                        .pathMatchers(HttpMethod.GET, "/api/problems/**").permitAll()
                        // All other requests must be authenticated
                        .anyExchange().authenticated()
                )
                .build();
    }
}