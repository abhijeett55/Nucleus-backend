package com.nucleus.templateservice.service;

import com.nucleus.templateservice.dto.*;
import java.util.*;

public interface TemplateService {
    TemplateListResponse getTemplates(List<String> categories, String search, Integer limit, Integer skip);
    TemplateDto getTemplateById(String id);
    List<String> getCategories();
    void seedTemplates(List<TemplateDto> templates);
}