package com.nucleus.templateservice.dto;

import lombok.*;
import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TemplateListResponse {
    private List<TemplateDto> templates;
    private long total;
    private int limit;
    private int skip;
}