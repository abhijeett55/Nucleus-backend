package com.nucleus.problemservice.controller;

import com.nucleus.problemservice.dto.*;
import com.nucleus.problemservice.service.ProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService problemService;

    // Fetch all topics for the sidebar
    @GetMapping("/topics")
    public ResponseEntity<List<TopicDto>> getAllTopics() {
        return ResponseEntity.ok(problemService.getAllTopics());
    }

    // Fetch all problems (lightweight list)
    @GetMapping
    public ResponseEntity<List<ProblemListDto>> getAllProblems(
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {
        // If userId is null, they are a guest. If not, we return their progress.
        return ResponseEntity.ok(problemService.getAllProblems(userId));
    }

    // Fetch specific problem details
    @GetMapping("/{slug}")
    public ResponseEntity<ProblemDetailDto> getProblemBySlug(
            @PathVariable String slug,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {
        return ResponseEntity.ok(problemService.getProblemBySlug(slug, userId));
    }

    @PostMapping("/{slug}/run")
    public ResponseEntity<SubmissionResultDto> runSolution(
            @PathVariable String slug,
            @RequestBody RunCodeRequest request) {
        return ResponseEntity.ok(problemService.runSolution(slug, request));
    }
    
    // Submit code for judging against hidden test cases
    @PostMapping("/{slug}/submit")
    public ResponseEntity<SubmissionResultDto> submitSolution(
            @PathVariable String slug,
            @RequestBody SubmitCodeRequest request,
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {
        return ResponseEntity.ok(problemService.submitSolution(slug, request, userId));
    }
}