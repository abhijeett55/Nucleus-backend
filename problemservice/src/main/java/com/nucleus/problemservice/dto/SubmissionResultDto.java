package com.nucleus.problemservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionResultDto {
    private boolean accepted;
    private String status;
    private int passedTestCases;
    private int totalTestCases;
    
    // Optional: execution metrics
    private Integer executionTimeMs;
    private Integer memoryUsedKb;

    // Details of each hidden test case
    private List<TestCaseResultDto> results;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TestCaseResultDto {
        private boolean passed;
        private String input;          // The hidden input tested
        private String expectedOutput; // The expected result
        private String actualOutput;   // What the user's code actually outputted
        private String errorMessage;   // If there was a compilation or runtime error
    }
}