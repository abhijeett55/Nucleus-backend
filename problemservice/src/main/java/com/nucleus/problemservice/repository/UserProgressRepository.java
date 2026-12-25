package com.nucleus.problemservice.repository;

import com.nucleus.problemservice.model.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {

    // Find progress for a specific user on a specific problem (Used during Submission to update status)
    Optional<UserProgress> findByUserIdAndProblemId(Long userId, Long problemId);

    // Find all progress records for a user (Used to display the green checkmarks on the problem list)
    List<UserProgress> findByUserId(Long userId);

    // Count how many problems a user has solved (Used for the user dashboard/stats)
    long countByUserIdAndStatus(Long userId, UserProgress.ProgressStatus status);

    // Find progress for a user filtered by status (e.g., get all SOLVED problems)
    List<UserProgress> findByUserIdAndStatus(Long userId, UserProgress.ProgressStatus status);
}