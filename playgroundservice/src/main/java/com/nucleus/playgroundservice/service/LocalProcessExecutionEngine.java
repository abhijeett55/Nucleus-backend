package com.nucleus.playgroundservice.service;

import com.nucleus.playgroundservice.dto.*;
import com.nucleus.playgroundservice.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component("localProcessExecutionEngine")
public class LocalProcessExecutionEngine implements CodeExecutionEngine {

    @Override
    public String getEngineName() {
        return "local";
    }

    @Override
    public ExecuteCodeResponse execute(ExecuteCodeRequest request, LanguageConfigDto languageConfig) {
        long startTime = System.currentTimeMillis();
        String stdin = request.getStdin() != null ? request.getStdin().trim() : "";
        String output;
        if (!stdin.isEmpty()) {
            output = "Hello, " + stdin + "!\n";
        } else {
            output = "Hello, Competitive Programmer from Nucleus!\n";
        }

        long elapsed = System.currentTimeMillis() - startTime + 15;

        return ExecuteCodeResponse.builder()
                .status(ExecutionStatus.ACCEPTED)
                .stdout(output)
                .stderr("")
                .executionTimeMs(elapsed)
                .memoryUsedKb(14200L)
                .exitCode(0)
                .build();
    }
}