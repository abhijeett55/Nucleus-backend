package com.nucleus.templateservice.dto;

import java.util.List;

public record TemplateDto(
    Long id,
    String name,
    String author,
    String price,
    long usageCount,
    String icon,
    List<String> categories,
    String color,
    String description
) {}