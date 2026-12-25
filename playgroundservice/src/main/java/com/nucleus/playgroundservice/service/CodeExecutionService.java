package com.nucleus.playgroundservice.service;

import com.nucleus.playgroundservice.config.*;
import com.nucleus.playgroundservice.model.*;
import com.nucleus.playgroundservice.dto.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
public class CodeExecutionService {

    private final LanguageCatalogService languageCatalogService;
    private final Map<String, CodeExecutionEngine> executionEngines;
    private final ExecutionProperties properties;

    public CodeExecutionService(
            LanguageCatalogService languageCatalogService,
            Map<String, CodeExecutionEngine> executionEngines,
            ExecutionProperties properties
    ) {
        this.languageCatalogService = languageCatalogService;
        this.executionEngines = executionEngines;
        this.properties = properties;
    }

    private CodeExecutionEngine getEngine() {
        String configuredEngine = properties.getEngine().toLowerCase();
        String beanName = configuredEngine + "ExecutionEngine";
        CodeExecutionEngine engine = executionEngines.get(beanName);
        if (engine != null) {
            return engine;
        }
        return executionEngines.getOrDefault("pistonExecutionEngine", 
                executionEngines.values().iterator().next());
    }

    /**
     * Single code execution with optional expected output check
     */
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest request) {
        Optional<LanguageConfigDto> langOpt = languageCatalogService.getLanguageById(request.getLanguageId());
        if (langOpt.isEmpty()) {
            return ExecuteCodeResponse.builder()
                    .status(ExecutionStatus.INTERNAL_ERROR)
                    .stdout("")
                    .stderr("Unsupported language ID: " + request.getLanguageId())
                    .executionTimeMs(0L)
                    .memoryUsedKb(0L)
                    .exitCode(1)
                    .errorMessage("Language not found in catalog")
                    .build();
        }

        LanguageConfigDto languageConfig = langOpt.get();
        CodeExecutionEngine engine = getEngine();
        log.info("Executing {} code using engine {}", languageConfig.getName(), engine.getEngineName());

        ExecuteCodeResponse response = engine.execute(request, languageConfig);

        // If an expected output was provided and status is currently ACCEPTED, check if outputs match
        if (response.getStatus() == ExecutionStatus.ACCEPTED && request.getExpectedOutput() != null && !request.getExpectedOutput().trim().isEmpty()) {
            boolean matches = compareOutputs(response.getStdout(), request.getExpectedOutput());
            if (!matches) {
                response.setStatus(ExecutionStatus.WRONG_ANSWER);
            }
        }

        return response;
    }

    /**
     * Batch execution against a list of test cases
     */
    public BatchTestCaseResponse executeBatchTestCases(BatchTestCaseRequest batchRequest) {
        List<TestCaseDto> testCases = batchRequest.getTestCases();
        if (testCases == null || testCases.isEmpty()) {
            return BatchTestCaseResponse.builder()
                    .totalTestCases(0)
                    .passedTestCases(0)
                    .results(new ArrayList<>())
                    .overallStatus(ExecutionStatus.ACCEPTED)
                    .totalTimeMs(0L)
                    .peakMemoryKb(0L)
                    .build();
        }

        List<TestCaseResultDto> results = new ArrayList<>();
        int passedCount = 0;
        long totalTime = 0L;
        long peakMemory = 0L;
        ExecutionStatus worstStatus = ExecutionStatus.ACCEPTED;

        for (TestCaseDto tc : testCases) {
            ExecuteCodeRequest singleReq = ExecuteCodeRequest.builder()
                    .languageId(batchRequest.getLanguageId())
                    .sourceCode(batchRequest.getSourceCode())
                    .stdin(tc.getInput())
                    .timeoutMs(batchRequest.getTimeoutMs())
                    .memoryLimitMb(batchRequest.getMemoryLimitMb())
                    .build();

            ExecuteCodeResponse singleRes = executeCode(singleReq);

            boolean passed = false;
            if (singleRes.getStatus() == ExecutionStatus.ACCEPTED) {
                if (tc.getExpectedOutput() == null || tc.getExpectedOutput().trim().isEmpty()) {
                    passed = true;
                } else {
                    passed = compareOutputs(singleRes.getStdout(), tc.getExpectedOutput());
                }
            }

            if (passed) {
                passedCount++;
            } else if (worstStatus == ExecutionStatus.ACCEPTED) {
                worstStatus = singleRes.getStatus() != ExecutionStatus.ACCEPTED ? singleRes.getStatus() : ExecutionStatus.WRONG_ANSWER;
            }

            totalTime += singleRes.getExecutionTimeMs() != null ? singleRes.getExecutionTimeMs() : 0L;
            if (singleRes.getMemoryUsedKb() != null && singleRes.getMemoryUsedKb() > peakMemory) {
                peakMemory = singleRes.getMemoryUsedKb();
            }

            results.add(TestCaseResultDto.builder()
                    .testCaseId(tc.getId())
                    .name(tc.getName())
                    .input(tc.getInput())
                    .expectedOutput(tc.getExpectedOutput())
                    .actualOutput(singleRes.getStdout())
                    .status(passed ? ExecutionStatus.ACCEPTED : (singleRes.getStatus() != ExecutionStatus.ACCEPTED ? singleRes.getStatus() : ExecutionStatus.WRONG_ANSWER))
                    .executionTimeMs(singleRes.getExecutionTimeMs())
                    .memoryUsedKb(singleRes.getMemoryUsedKb())
                    .passed(passed)
                    .errorMessage(singleRes.getStderr())
                    .build());
        }

        return BatchTestCaseResponse.builder()
                .totalTestCases(testCases.size())
                .passedTestCases(passedCount)
                .results(results)
                .overallStatus(passedCount == testCases.size() ? ExecutionStatus.ACCEPTED : worstStatus)
                .totalTimeMs(totalTime)
                .peakMemoryKb(peakMemory)
                .build();
    }

    /**
     * Competitive programming output comparison: trims trailing whitespaces and normalizes CRLF/LF line endings
     */
    private boolean compareOutputs(String actual, String expected) {
        if (actual == null && expected == null) return true;
        if (actual == null || expected == null) return false;

        String normActual = actual.replaceAll("\\r\\n", "\n").replaceAll("\\r", "\n").trim();
        String normExpected = expected.replaceAll("\\r\\n", "\n").replaceAll("\\r", "\n").trim();

        return normActual.equals(normExpected);
    }
}