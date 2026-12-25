package com.nucleus.playgroundservice.dto;

import com.nucleus.playgroundservice.model.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BatchTestCaseResponse {
    private int totalTestCases;
    private int passedTestCases;
    private List<TestCaseResultDto> results;
    private ExecutionStatus overallStatus;
    private long totalTimeMs;
    private long peakMemoryKb;
}