package com.nucleus.templateservice.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateDto {
    private String id;
    private String name;
    private String author;
    private String price;
    private Integer usageCount;
    private String icon;
    private String category;
    private String color;
    private String description;
}