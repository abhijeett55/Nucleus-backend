package com.nucleus.templateservice.repository;

import com.nucleus.templateservice.model.*;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TemplateRepository extends MongoRepository<Template, String> {
    List<Template> findByCategory(String category);
    List<Template> findByNameContainingIgnoreCaseOrAuthorContainingIgnoreCase(String name, String author);
    List<Template> findByCategoryAndNameContainingIgnoreCase(String category, String name);
    List<Template> findByCategoryAndAuthorContainingIgnoreCase(String category, String author);
    
}