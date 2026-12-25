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
public class ProblemDetailDto {
    private Long id;
    private String title;
    private String slug;
    private String difficulty;
    
    // Problem Content
    private String description; // Markdown string
    private String starterCode; // JSON string with boilerplate for each language
    private String videoUrl;
    
    // Topic info
    private String topicName;
    
    // User progress status for this specific problem
    private String status; 
    
    private List<TestCaseDto> publicTestCases;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TestCaseDto {
        private String input;
        private String expectedOutput;
    }
}