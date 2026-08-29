package com.nucleus.projectservice.dto;

import java.time.Instant;

public record ProjectDto(
    String id,
    String templateId,
    String name,
    String visibility,
    String folder,
    String runtime,
    String vmSpec,
    String openIn,
    String ownerId,
    Instant createdAt
) {}