package com.nucleus.problemservice.dto.seed;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class SeedProblemDto {
    private String title;
    private String slug;
    private String difficulty;
    private String topicName;
    private String description;
    private Map<String, String> starterCode; // Maps language -> code
    private List<SeedTestCaseDto> testCases;
}