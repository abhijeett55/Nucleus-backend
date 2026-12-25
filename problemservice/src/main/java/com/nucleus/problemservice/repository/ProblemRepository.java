package com.nucleus.problemservice.repository;

import com.nucleus.problemservice.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {

    // Fetch a specific problem by its slug (e.g., "two-sum")
    Optional<Problem> findBySlug(String slug);

    // Fetch all problems belonging to a specific topic
    List<Problem> findByTopicId(Long topicId);

    // Fetch all problems belonging to a topic slug (e.g., all problems in "arrays-and-hashing")
    List<Problem> findByTopicSlug(String topicSlug);

    // Fetch all problems sorted by difficulty or ID (useful for the full problem list)
    List<Problem> findAllByOrderByIdAsc();
}