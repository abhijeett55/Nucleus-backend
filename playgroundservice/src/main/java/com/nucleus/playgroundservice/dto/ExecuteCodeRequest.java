package com.nucleus.playgroundservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExecuteCodeRequest {
    private String languageId;
    private String sourceCode;
    private String stdin;
    private String expectedOutput;
    private Integer timeoutMs;
    private Integer memoryLimitMb;
}