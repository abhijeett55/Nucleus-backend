package com.nucleus.templateservice.service;
import com.nucleus.templateservice.dto.*;
import com.nucleus.templateservice.model.*;
import com.nucleus.templateservice.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {
    private final TemplateRepository templateRepository;
    private final MongoTemplate mongoTemplate;

    @Override
    public TemplateListResponse getTemplates(List<String> categories, String search, Integer limit, Integer skip) {
        Query query = new Query();
        Criteria criteria = new Criteria();

        if (categories != null && !categories.isEmpty()) {
            criteria = criteria.and("categories").in(categories);   // fixed field name
        }
        if (search != null && !search.isEmpty()) {
            Criteria searchCriteria = new Criteria().orOperator(
                Criteria.where("name").regex(search, "i"),
                Criteria.where("author").regex(search, "i")
            );
            criteria = criteria.andOperator(searchCriteria);
        }
        query.addCriteria(criteria);

        long total = mongoTemplate.count(query, Template.class);
        if (limit == null) limit = 20;
        if (skip == null) skip = 0;
        query.with(Sort.by(Sort.Direction.DESC, "usageCount"));
        query.skip(skip).limit(limit);

        List<Template> templates = mongoTemplate.find(query, Template.class);
        List<TemplateDto> dtos = templates.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return new TemplateListResponse(dtos, total, limit, skip);
    }

    @Override
    public TemplateDto getTemplateById(String id) {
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
        template.setName(dto.getName());
        template.setAuthor(dto.getAuthor());
        template.setPrice(dto.getPrice());
        template.setUsageCount(dto.getUsageCount());
        template.setIcon(dto.getIcon());
        template.setCategories(dto.getCategories());
        template.setColor(dto.getColor());
        template.setDescription(dto.getDescription());
        return template;
    }
}