package com.nucleus.problemservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserStatsDto {
    private long totalSolved;
    private long totalProblems;
    private long easySolved;
    private long mediumSolved;
    private long hardSolved;
}