package com.nucleus.playgroundservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BatchTestCaseRequest {
    private String languageId;
    private String sourceCode;
    private List<TestCaseDto> testCases;
    private Integer timeoutMs;
    private Integer memoryLimitMb;
}