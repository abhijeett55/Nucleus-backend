package com.nucleus.problemservice.controller;

import com.nucleus.problemservice.dto.UserStatsDto;
import com.nucleus.problemservice.model.UserProgress;
import com.nucleus.problemservice.repository.ProblemRepository;
import com.nucleus.problemservice.repository.UserProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stats")
@RequiredArgsConstructor
public class ProgressController {

    private final UserProgressRepository userProgressRepository;
    private final ProblemRepository problemRepository;

    @GetMapping("/stats")
    public ResponseEntity<UserStatsDto> getUserStats(
            @RequestHeader(value = "X-User-Id", required = false) Long userId) {

        long totalProblems = problemRepository.count();

        // If not logged in, return zeros
        if (userId == null) {
            return ResponseEntity.ok(UserStatsDto.builder()
                    .totalSolved(0).totalProblems(totalProblems)
                    .easySolved(0).mediumSolved(0).hardSolved(0)
                    .build());
        }

        // Get all solved problems for this user
        List<UserProgress> solvedProgress = userProgressRepository
                .findByUserIdAndStatus(userId, UserProgress.ProgressStatus.SOLVED);

        // Count them by difficulty
        long easy = solvedProgress.stream().filter(p -> p.getProblem().getDifficulty().name().equals("EASY")).count();
        long medium = solvedProgress.stream().filter(p -> p.getProblem().getDifficulty().name().equals("MEDIUM")).count();
        long hard = solvedProgress.stream().filter(p -> p.getProblem().getDifficulty().name().equals("HARD")).count();

        return ResponseEntity.ok(UserStatsDto.builder()
                .totalSolved(solvedProgress.size())
                .totalProblems(totalProblems)
                .easySolved(easy)
                .mediumSolved(medium)
                .hardSolved(hard)
                .build());
    }
}