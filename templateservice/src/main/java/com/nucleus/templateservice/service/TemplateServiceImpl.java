package com.nucleus.templateservice.service;

import com.nucleus.templateservice.dto.*;
import com.nucleus.templateservice.model.*;
import com.nucleus.templateservice.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {
    private final TemplateRepository templateRepository;

    @Override
    public TemplateListResponse getTemplates(List<String> categories, String search, Integer limit, Integer skip) {
        if (limit == null) limit = 20;
        if (skip == null) skip = 0;

        final int finalLimit = limit;
        final int finalSkip = skip;

        // 1. Build the JPA Specification (Dynamic query)
        Specification<Template> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (categories != null && !categories.isEmpty()) {
                // 👇 THE FIX: Join the collection before using 'in'
                Join<Template, String> categoryJoin = root.join("categories");
                predicates.add(categoryJoin.in(categories));
                query.distinct(true); // Prevents duplicate templates if multiple categories match
            }
            if (search != null && !search.isEmpty()) {
                String searchPattern = "%" + search.toLowerCase() + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("name")), searchPattern),
                        cb.like(cb.lower(root.get("author")), searchPattern)
                ));
            }

            if (predicates.isEmpty()) {
                return cb.conjunction(); 
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        // 2. Count total matches for pagination
        long total = templateRepository.count(spec);

        // 3. Fetch paginated data
        int totalToFetch = finalSkip + finalLimit;
        Pageable pageable = PageRequest.of(0, totalToFetch, Sort.by(Sort.Direction.DESC, "usageCount"));
        
        List<Template> templates = templateRepository.findAll(spec, pageable).getContent()
                .stream()
                .skip(finalSkip)
                .limit(finalLimit)
                .collect(Collectors.toList());

        List<TemplateDto> dtos = templates.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return new TemplateListResponse(dtos, total, finalLimit, finalSkip);
    }

    @Override
    public TemplateDto getTemplateById(Long id) {
        Template template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found"));
        return toDto(template);
    }

    @Override
    public List<String> getCategories() {
        return templateRepository.findAll().stream()
                .flatMap(t -> t.getCategories().stream())
                .distinct()
                .collect(Collectors.toList());
    }

    @Override
    public void seedTemplates(List<TemplateDto> dtos) {
        templateRepository.deleteAll();
        List<Template> entities = dtos.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
        templateRepository.saveAll(entities);
    }

    private TemplateDto toDto(Template template) {
        return new TemplateDto(
                template.getId(),
                template.getName(),
                template.getAuthor(),
                template.getPrice(),
                template.getUsageCount(),
                template.getIcon(),
                template.getCategories(),
                template.getColor(),
                template.getDescription()
        );
    }

    private Template toEntity(TemplateDto dto) {
        Template template = new Template();
        template.setName(dto.name());    
        template.setAuthor(dto.author());         
        template.setPrice(dto.price());           
        template.setUsageCount(dto.usageCount());   
        template.setIcon(dto.icon());              
        template.setCategories(dto.categories());      
        template.setColor(dto.color());               
        template.setDescription(dto.description());
        return template;
    }
}