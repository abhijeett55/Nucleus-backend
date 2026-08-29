package com.nucleus.projectservice.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateProjectRequest(
    @NotBlank String templateId,
    @NotBlank String name,
    @NotBlank String visibility,
    @NotBlank String folder,
    @NotBlank String runtime,
    @NotBlank String vmSpec,
    @NotBlank String openIn
) {}