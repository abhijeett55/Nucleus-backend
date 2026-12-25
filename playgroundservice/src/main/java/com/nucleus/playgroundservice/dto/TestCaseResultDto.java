package com.nucleus.playgroundservice.dto;

import com.nucleus.playgroundservice.model.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestCaseResultDto {
    private String testCaseId;
    private String name;
    private String input;
    private String expectedOutput;
    private String actualOutput;
    private ExecutionStatus status;
    private Long executionTimeMs;
    private Long memoryUsedKb;
    private boolean passed;
    private String errorMessage;
}