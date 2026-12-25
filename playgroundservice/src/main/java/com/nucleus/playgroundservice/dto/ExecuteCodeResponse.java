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
public class ExecuteCodeResponse {
    private ExecutionStatus status;
    private String stdout;
    private String stderr;
    private String compileOutput;
    private Long executionTimeMs;
    private Long memoryUsedKb;
    private Integer exitCode;
    private String errorMessage;
}