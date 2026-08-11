package com.nucleus.templateservice.repository;
import com.nucleus.templateservice.model.*;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TemplateRepository extends MongoRepository<Template, String> {
    List<Template> findByCategoriesIn(List<String> categories);
    List<Template> findByNameContainingIgnoreCaseOrAuthorContainingIgnoreCase(String name, String author);
    List<Template> findByCategoriesInAndNameContainingIgnoreCase(List<String> categories, String name);
    List<Template> findByCategoriesInAndAuthorContainingIgnoreCase(List<String> categories, String author);
}