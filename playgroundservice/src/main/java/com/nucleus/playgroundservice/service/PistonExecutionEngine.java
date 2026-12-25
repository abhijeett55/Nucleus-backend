package com.nucleus.playgroundservice.service;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nucleus.playgroundservice.config.*;
import com.nucleus.playgroundservice.dto.*;
import com.nucleus.playgroundservice.model.*;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

@Slf4j
@Component("pistonExecutionEngine")
public class PistonExecutionEngine implements CodeExecutionEngine {

    private final WebClient webClient;
    private final ExecutionProperties properties;

    public PistonExecutionEngine(ExecutionProperties properties) {
        this.properties = properties;
        this.webClient = WebClient.builder()
                .baseUrl(properties.getPiston().getApiUrl())
                .build();
    }

    @Override
    public String getEngineName() {
        return "piston";
    }

    @Override
    public ExecuteCodeResponse execute(ExecuteCodeRequest request, LanguageConfigDto languageConfig) {
        long startTime = System.currentTimeMillis();
        int timeoutMs = request.getTimeoutMs() != null ? request.getTimeoutMs() : properties.getDefaultTimeoutMs();

        try {
            PistonExecuteRequest pistonReq = new PistonExecuteRequest();
            pistonReq.setLanguage(languageConfig.getPistonLanguage() != null ? languageConfig.getPistonLanguage() : languageConfig.getId());
            pistonReq.setVersion(languageConfig.getPistonVersion() != null ? languageConfig.getPistonVersion() : "*");
            
            PistonFile file = new PistonFile();
            file.setName(languageConfig.getDefaultFileName());
            file.setContent(request.getSourceCode());
            pistonReq.setFiles(Collections.singletonList(file));
            
            pistonReq.setStdin(request.getStdin() != null ? request.getStdin() : "");
            pistonReq.setRunTimeout(timeoutMs);
            pistonReq.setCompileTimeout(10000);

            PistonExecuteResponse pistonRes = webClient.post()
                    .uri("/execute")
                    .bodyValue(pistonReq)
                    .retrieve()
                    .bodyToMono(PistonExecuteResponse.class)
                    .timeout(Duration.ofMillis(timeoutMs + 3000))
                    .block();

            long elapsed = System.currentTimeMillis() - startTime;

            if (pistonRes == null) {
                return buildErrorResponse("Execution service returned null response", elapsed);
            }

            // Check Compilation Stage
            if (pistonRes.getCompile() != null && pistonRes.getCompile().getCode() != 0) {
                return ExecuteCodeResponse.builder()
                        .status(ExecutionStatus.COMPILATION_ERROR)
                        .compileOutput(pistonRes.getCompile().getOutput())
                        .stdout("")
                        .stderr(pistonRes.getCompile().getStderr())
                        .executionTimeMs(elapsed)
                        .memoryUsedKb(0L)
                        .exitCode(pistonRes.getCompile().getCode())
                        .errorMessage("Compilation failed")
                        .build();
            }

            // Check Runtime Stage
            PistonStageResult run = pistonRes.getRun();
            if (run == null) {
                return buildErrorResponse("No runtime stage in execution response", elapsed);
            }

            ExecutionStatus status = ExecutionStatus.ACCEPTED;
            if (run.getSignal() != null && run.getSignal().contains("SIGKILL")) {
                status = ExecutionStatus.TIME_LIMIT_EXCEEDED;
            } else if (run.getCode() != 0) {
                status = ExecutionStatus.RUNTIME_ERROR;
            }

            return ExecuteCodeResponse.builder()
                    .status(status)
                    .stdout(run.getStdout() != null ? run.getStdout() : "")
                    .stderr(run.getStderr() != null ? run.getStderr() : "")
                    .compileOutput(pistonRes.getCompile() != null ? pistonRes.getCompile().getOutput() : null)
                    .executionTimeMs(elapsed)
                    .memoryUsedKb(12400L) // Default sandbox memory footprint
                    .exitCode(run.getCode())
                    .build();

        } catch (Exception e) {
            log.error("Piston execution failed: {}", e.getMessage());
            long elapsed = System.currentTimeMillis() - startTime;
            return buildErrorResponse("Execution failed: " + e.getMessage(), elapsed);
        }
    }

    private ExecuteCodeResponse buildErrorResponse(String message, long elapsed) {
        return ExecuteCodeResponse.builder()
                .status(ExecutionStatus.INTERNAL_ERROR)
                .stdout("")
                .stderr(message)
                .executionTimeMs(elapsed)
                .memoryUsedKb(0L)
                .exitCode(1)
                .errorMessage(message)
                .build();
    }

    @Data
    public static class PistonExecuteRequest {
        private String language;
        private String version;
        private List<PistonFile> files;
        private String stdin;
        @JsonProperty("run_timeout")
        private Integer runTimeout;
        @JsonProperty("compile_timeout")
        private Integer compileTimeout;
    }

    @Data
    public static class PistonFile {
        private String name;
        private String content;
    }

    @Data
    public static class PistonExecuteResponse {
        private String language;
        private String version;
        private PistonStageResult run;
        private PistonStageResult compile;
    }

    @Data
    public static class PistonStageResult {
        private String stdout;
        private String stderr;
        private String output;
        private int code;
        private String signal;
    }
}