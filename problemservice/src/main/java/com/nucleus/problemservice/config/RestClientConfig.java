package com.nucleus.problemservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Bean
    public RestClient playgroundRestClient() {
        return RestClient.builder()
                .baseUrl("http://localhost:8085/api/playground")
                .build();
    }
}