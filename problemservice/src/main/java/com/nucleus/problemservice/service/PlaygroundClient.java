package com.nucleus.problemservice.service;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Slf4j
@Service
public class PlaygroundClient {

    private final RestClient restClient;

    public PlaygroundClient() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8085/api/playground") // Direct call to playground service
                .build();
    }

    public ExecutionResponse executeCode(String languageId, String code, String stdin) {
        try {
            ExecuteRequest request = new ExecuteRequest(languageId, code, stdin, 5000);

            return restClient.post()
                    .uri("/execute")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(ExecutionResponse.class);
                    
        } catch (Exception e) {
            log.error("Failed to communicate with Playground Service: {}", e.getMessage());
            // Return a failed execution response if the service is down
            ExecutionResponse errorRes = new ExecutionResponse();
            errorRes.setStatus("RUNTIME_ERROR");
            errorRes.setStderr("Execution Service is currently unavailable. Please try again later.");
            return errorRes;
        }
    }

    // Inner DTOs to match the playgroundservice request/response
    @Data
    public static class ExecuteRequest {
        private String languageId;
        private String sourceCode;
        private String stdin;
        private Integer timeoutMs;

        public ExecuteRequest(String languageId, String sourceCode, String stdin, Integer timeoutMs) {
            this.languageId = languageId;
            this.sourceCode = sourceCode;
            this.stdin = stdin;
            this.timeoutMs = timeoutMs;
        }
    }

    @Data
    public static class ExecutionResponse {
        private String status;
        private String stdout;
        private String stderr;
        private String compileOutput;
        private Integer executionTimeMs;
        private Integer memoryUsedKb;
        private Integer exitCode;
    }
}