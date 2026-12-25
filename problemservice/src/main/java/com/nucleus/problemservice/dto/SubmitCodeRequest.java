package com.nucleus.problemservice.dto;

import lombok.Data;

@Data
public class SubmitCodeRequest {
    private String code;       // The actual code written by the user
    private String languageId; // e.g., "java", "python", "cpp"
}