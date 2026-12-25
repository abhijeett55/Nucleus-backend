package com.nucleus.authenticationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AuthenticationserviceApplication {

    @Value("${spring.datasource.url}")
    private String dbUrl;

    public static void main(String[] args) {
        SpringApplication.run(AuthenticationserviceApplication.class, args);
    }

    @Bean
    public CommandLineRunner printDbUrl() {
        return args -> {
            System.out.println("==================================================");
            System.out.println("CONNECTING TO DATABASE URL: " + dbUrl);
            System.out.println("==================================================");
        };
    }
}