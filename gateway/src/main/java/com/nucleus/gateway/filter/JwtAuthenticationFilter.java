package com.nucleus.gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.List;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Value("${jwt.secret}")
    private String jwtSecret;

    private Key signingKey;

    // Gateway-facing paths (before StripPrefix). Add only what must work without a token.
    private static final List<String> PUBLIC_PATHS = List.of(
            "/api/auth/login",
            "/api/auth/signup",
            "/api/auth/refresh",
            "/oauth2/",
            "/login/",
            "/api/problems",          // GET problem list
            "/api/billing/api/plans", // GET pricing plans (if pricing is public)
            "/api/templates", // adjust to the real public template listing path
            "/api/projects"    // only if project listing is truly public
    );

    @PostConstruct
    void init() {
        this.signingKey = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        if (exchange.getRequest().getMethod() == HttpMethod.OPTIONS) {
            return chain.filter(exchange);
        }

        String path = exchange.getRequest().getURI().getPath();
        boolean isPublic = PUBLIC_PATHS.stream().anyMatch(path::startsWith);

        // Always strip client-supplied identity headers
        ServerHttpRequest.Builder requestBuilder = exchange.getRequest().mutate();
        requestBuilder.headers(h -> {
            h.remove("X-User-Email");
            h.remove("X-User-Id");
        });

        String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

        // No token: allow only public paths, anonymously
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            if (isPublic) {
                return chain.filter(exchange.mutate().request(requestBuilder.build()).build());
            }
            return onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        // Token present: validate and inject identity regardless of public/protected
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(signingKey)
                    .build()
                    .parseClaimsJws(authHeader.substring(7))
                    .getBody();

            String email = claims.getSubject();
            Object userIdObj = claims.get("userId");

            if (email != null) requestBuilder.header("X-User-Email", email);
            if (userIdObj != null) requestBuilder.header("X-User-Id", String.valueOf(userIdObj));

            return chain.filter(exchange.mutate().request(requestBuilder.build()).build());
        } catch (Exception e) {
            // Invalid/expired token
            if (isPublic) {
                // Option A: treat as anonymous
                return chain.filter(exchange.mutate().request(requestBuilder.build()).build());
                // Option B: strict → return onError(exchange, HttpStatus.UNAUTHORIZED);
            }
            return onError(exchange, HttpStatus.UNAUTHORIZED);
        }
    }

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus status) {
        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
        byte[] body = ("{\"error\":\"" + status.getReasonPhrase() + "\"}")
                .getBytes(StandardCharsets.UTF_8);
        return exchange.getResponse()
                .writeWith(Mono.just(exchange.getResponse().bufferFactory().wrap(body)));
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}