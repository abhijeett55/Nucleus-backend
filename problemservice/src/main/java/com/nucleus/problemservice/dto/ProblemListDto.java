package com.nucleus.problemservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProblemListDto {
    private Long id;
    private String title;
    private String slug;
    private String difficulty; // "EASY", "MEDIUM", "HARD"
    
    // Topic info
    private String topicName;
    private String topicSlug;
    
    // User progress status (null if user is not logged in)
    // Values: "TODO", "ATTEMPTED", "SOLVED"
    private String status; 
}