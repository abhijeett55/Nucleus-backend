package com.nucleus.templateservice.dto;

import java.util.List;

public record TemplateListResponse(
    List<TemplateDto> templates,
    long total,
    int limit,
    int skip
) {}