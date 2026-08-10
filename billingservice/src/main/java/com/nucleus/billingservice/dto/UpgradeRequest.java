package com.nucleus.billingservice.dto;

import jakarta.validation.constraints.NotBlank;

public record UpgradeRequest(
        @NotBlank(message = "planKey is required")
        String planKey
) {}