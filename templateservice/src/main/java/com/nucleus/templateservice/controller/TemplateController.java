package com.nucleus.templateservice.controller;
import com.nucleus.templateservice.dto.*;
import com.nucleus.templateservice.service.*;
import lombok.RequiredArgsConstructor;
import java.util.Arrays;
import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
public class TemplateController {
    private final TemplateService templateService;
    @GetMapping
    public TemplateListResponse getTemplates(
            @RequestParam(required = false) String categories,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "20") Integer limit,
            @RequestParam(defaultValue = "0") Integer skip) {
        List<String> categoryList = (categories != null && !categories.isBlank())
                ? Arrays.asList(categories.split(","))
                : List.of();
        return templateService.getTemplates(categoryList, search, limit, skip);
    }
    @GetMapping("/categories")
    public List<String> getCategoriesIn() {
        return templateService.getCategories();
    }
    @GetMapping("/{id}")
    public TemplateDto getTemplateById(@PathVariable String id) {
        return templateService.getTemplateById(id);
    }
}