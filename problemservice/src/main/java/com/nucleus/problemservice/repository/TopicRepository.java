package com.nucleus.problemservice.repository;

import com.nucleus.problemservice.model.Topic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Long> {
    
    // Fetch a topic by its URL-friendly slug (e.g., "arrays-and-hashing")
    Optional<Topic> findBySlug(String slug);

    // Fetch all topics sorted by the display order (useful for the frontend sidebar)
    List<Topic> findAllByOrderByDisplayOrderAsc();
}