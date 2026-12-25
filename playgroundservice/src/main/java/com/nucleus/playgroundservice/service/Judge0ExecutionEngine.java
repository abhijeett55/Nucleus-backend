package com.nucleus.playgroundservice.service;

import com.nucleus.playgroundservice.config.*;
import com.nucleus.playgroundservice.dto.*;
import com.nucleus.playgroundservice.model.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;

@Slf4j
@Component("judge0ExecutionEngine")
public class Judge0ExecutionEngine implements CodeExecutionEngine {

    private final WebClient webClient;
    private final ExecutionProperties properties;

    public Judge0ExecutionEngine(ExecutionProperties properties) {
        this.properties = properties;
        WebClient.Builder builder = WebClient.builder()
                .baseUrl(properties.getJudge0().getApiUrl());
        
        if (properties.getJudge0().getApiKey() != null && !properties.getJudge0().getApiKey().isEmpty()) {
            builder.defaultHeader("X-RapidAPI-Key", properties.getJudge0().getApiKey())
                   .defaultHeader("X-RapidAPI-Host", "judge0-ce.p.rapidapi.com");
        }
        this.webClient = builder.build();
    }

    @Override
    public String getEngineName() {
        return "judge0";
    }

    @Override
    public ExecuteCodeResponse execute(ExecuteCodeRequest request, LanguageConfigDto languageConfig) {
        long startTime = System.currentTimeMillis();
        int timeoutMs = request.getTimeoutMs() != null ? request.getTimeoutMs() : properties.getDefaultTimeoutMs();
        
        if (languageConfig.getJudge0Id() == null) {
            return ExecuteCodeResponse.builder()
                    .status(ExecutionStatus.INTERNAL_ERROR)
                    .stdout("")
                    .stderr("Judge0 language ID not configured for " + languageConfig.getName())
                    .executionTimeMs(0L)
                    .memoryUsedKb(0L)
                    .exitCode(1)
                    .build();
        }

        try {
            Judge0SubmissionRequest subReq = new Judge0SubmissionRequest();
            subReq.setLanguageId(languageConfig.getJudge0Id());
            subReq.setSourceCode(encodeBase64(request.getSourceCode()));
            subReq.setStdin(encodeBase64(request.getStdin() != null ? request.getStdin() : ""));
            subReq.setCpuTimeLimit((double) timeoutMs / 1000.0);

            Judge0SubmissionResponse subRes = webClient.post()
                    .uri("/submissions?base64_encoded=true&wait=true")
                    .bodyValue(subReq)
                    .retrieve()
                    .bodyToMono(Judge0SubmissionResponse.class)
                    .timeout(Duration.ofMillis(timeoutMs + 4000))
                    .block();

            long elapsed = System.currentTimeMillis() - startTime;

            if (subRes == null) {
                return ExecuteCodeResponse.builder()
                        .status(ExecutionStatus.INTERNAL_ERROR)
                        .stderr("Judge0 returned empty response")
                        .executionTimeMs(elapsed)
                        .memoryUsedKb(0L)
                        .exitCode(1)
                        .build();
            }

            String stdout = decodeBase64(subRes.getStdout());
            String stderr = decodeBase64(subRes.getStderr());
            String compileOutput = decodeBase64(subRes.getCompileOutput());

            ExecutionStatus status = mapJudge0Status(subRes.getStatus() != null ? subRes.getStatus().getId() : 0);

            long memoryKb = subRes.getMemory() != null ? subRes.getMemory() : 0L;
            long timeMs = subRes.getTime() != null ? (long) (subRes.getTime() * 1000) : elapsed;

            return ExecuteCodeResponse.builder()
                    .status(status)
                    .stdout(stdout)
                    .stderr(stderr)
                    .compileOutput(compileOutput)
                    .executionTimeMs(timeMs)
                    .memoryUsedKb(memoryKb)
                    .exitCode(subRes.getExitCode() != null ? subRes.getExitCode() : 0)
                    .build();

        } catch (Exception e) {
            log.error("Judge0 execution failed: {}", e.getMessage());
            long elapsed = System.currentTimeMillis() - startTime;
            return ExecuteCodeResponse.builder()
                    .status(ExecutionStatus.INTERNAL_ERROR)
                    .stderr("Judge0 error: " + e.getMessage())
                    .executionTimeMs(elapsed)
                    .memoryUsedKb(0L)
                    .exitCode(1)
                    .build();
        }
    }

    private String encodeBase64(String text) {
        if (text == null) return "";
        return Base64.getEncoder().encodeToString(text.getBytes(StandardCharsets.UTF_8));
    }

    private String decodeBase64(String encoded) {
        if (encoded == null || encoded.isEmpty()) return "";
        try {
            return new String(Base64.getDecoder().decode(encoded.trim()), StandardCharsets.UTF_8);
        } catch (Exception e) {
            return encoded;
        }
    }

    private ExecutionStatus mapJudge0Status(int statusId) {
        return switch (statusId) {
            case 3 -> ExecutionStatus.ACCEPTED;
            case 4 -> ExecutionStatus.WRONG_ANSWER;
            case 5 -> ExecutionStatus.TIME_LIMIT_EXCEEDED;
            case 6 -> ExecutionStatus.COMPILATION_ERROR;
            case 7, 8, 9, 10, 11, 12 -> ExecutionStatus.RUNTIME_ERROR;
            default -> ExecutionStatus.INTERNAL_ERROR;
        };
    }

    @Data
    public static class Judge0SubmissionRequest {
        private int languageId;
        private String sourceCode;
        private String stdin;
        private Double cpuTimeLimit;
    }

    @Data
    public static class Judge0SubmissionResponse {
        private String stdout;
        private String stderr;
        private String compileOutput;
        private String message;
        private Double time;
        private Long memory;
        private Integer exitCode;
        private Judge0Status status;
    }

    @Data
    public static class Judge0Status {
        private int id;
        private String description;
    }
}