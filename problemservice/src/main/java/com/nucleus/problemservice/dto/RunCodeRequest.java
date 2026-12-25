package com.nucleus.problemservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class RunCodeRequest {
    private String code;
    private String languageId;
    private List<ProblemDetailDto.TestCaseDto> testCases;
}