package com.nucleus.problemservice.repository;

import com.nucleus.problemservice.model.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestCaseRepository extends JpaRepository<TestCase, Long> {

    // Fetch ALL test cases (both public and hidden) for a problem (Used during Submission)
    List<TestCase> findByProblemId(Long problemId);

    // Fetch ONLY public test cases (Used when displaying the problem detail page)
    List<TestCase> findByProblemIdAndIsHiddenFalse(Long problemId);

    // Fetch ONLY hidden test cases (Used strictly for the judge)
    List<TestCase> findByProblemIdAndIsHiddenTrue(Long problemId);
}