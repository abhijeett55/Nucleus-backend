package com.nucleus.templateservice.repository;

import com.nucleus.templateservice.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TemplateRepository extends JpaRepository<Template, Long>, JpaSpecificationExecutor<Template> {
    List<Template> findByCategoriesIn(List<String> categories);
    List<Template> findByNameContainingIgnoreCaseOrAuthorContainingIgnoreCase(String name, String author);
}