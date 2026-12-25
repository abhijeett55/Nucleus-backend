package com.nucleus.problemservice.dto.seed;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class SeedTestCaseDto {
    private String input;
    private String expectedOutput;
    @JsonProperty("isHidden") 
    private boolean isHidden;
}