package com.nucleus.problemservice.service;

import com.nucleus.problemservice.dto.*;
import com.nucleus.problemservice.exception.ProblemNotFoundException;
import com.nucleus.problemservice.model.*;
import com.nucleus.problemservice.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProblemServiceImpl implements ProblemService {

    private final ProblemRepository problemRepository;
    private final TopicRepository topicRepository;
    private final TestCaseRepository testCaseRepository;
    private final UserProgressRepository userProgressRepository;
    private final PlaygroundClient playgroundClient;

    @Override
    public List<TopicDto> getAllTopics() {
        return topicRepository.findAllByOrderByDisplayOrderAsc().stream()
                .map(topic -> TopicDto.builder()
                        .id(topic.getId())
                        .name(topic.getName())
                        .slug(topic.getSlug())
                        .displayOrder(topic.getDisplayOrder())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public List<ProblemListDto> getAllProblems(Long userId) {
        List<Problem> problems = problemRepository.findAllByOrderByIdAsc();
        
        // Fetch user progress if logged in
        Map<Long, String> progressMap = Map.of();
        if (userId != null) {
            progressMap = userProgressRepository.findByUserId(userId).stream()
                    .collect(Collectors.toMap(p -> p.getProblem().getId(), p -> p.getStatus().name()));
        }

        final Map<Long, String> finalProgressMap = progressMap;

        return problems.stream().map(problem -> {
            String status = finalProgressMap.getOrDefault(problem.getId(), "TODO");
            return ProblemListDto.builder()
                    .id(problem.getId())
                    .title(problem.getTitle())
                    .slug(problem.getSlug())
                    .difficulty(problem.getDifficulty() != null ? problem.getDifficulty().name() : "UNKNOWN")
                    .topicName(problem.getTopic() != null ? problem.getTopic().getName() : "General")
                    .topicSlug(problem.getTopic() != null ? problem.getTopic().getSlug() : "general")
                    .status(status)
                    .build();
        }).collect(Collectors.toList());
    }

    @Override
    public ProblemDetailDto getProblemBySlug(String slug, Long userId) {
        Problem problem = problemRepository.findBySlug(slug)
                .orElseThrow(() -> new ProblemNotFoundException("Problem not found: " + slug));

        // Fetch ONLY public test cases (isHidden = false)
        List<TestCase> publicTestCases = testCaseRepository.findByProblemIdAndIsHiddenFalse(problem.getId());

        String status = "TODO";
        if (userId != null) {
            Optional<UserProgress> progress = userProgressRepository.findByUserIdAndProblemId(userId, problem.getId());
            if (progress.isPresent()) {
                status = progress.get().getStatus().name();
            }
        }

        return ProblemDetailDto.builder()
                .id(problem.getId())
                .title(problem.getTitle())
                .slug(problem.getSlug())
                .difficulty(problem.getDifficulty() != null ? problem.getDifficulty().name() : "UNKNOWN") 
                .description(problem.getDescription())
                .starterCode(problem.getStarterCode())
                .videoUrl(problem.getVideoUrl())
                .topicName(problem.getTopic() != null ? problem.getTopic().getName() : "General")
                .status(status)
                .publicTestCases(publicTestCases.stream()
                        .map(tc -> ProblemDetailDto.TestCaseDto.builder()
                                .input(tc.getInput())
                                .expectedOutput(tc.getExpectedOutput())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
    
    @Override
    public SubmissionResultDto runSolution(String slug, RunCodeRequest request) {
        // Just verify the problem exists
        problemRepository.findBySlug(slug)
                .orElseThrow(() -> new ProblemNotFoundException("Problem not found: " + slug));

        List<SubmissionResultDto.TestCaseResultDto> results = new ArrayList<>();
        boolean allPassed = true;
        int passedCount = 0;
        int maxExecutionTime = 0;

        // Loop through the test cases sent from the frontend
        for (ProblemDetailDto.TestCaseDto tc : request.getTestCases()) {
            PlaygroundClient.ExecutionResponse response = playgroundClient.executeCode(
                    request.getLanguageId(), 
                    request.getCode(), 
                    tc.getInput()
            );

            String actualOutput = response.getStdout() != null ? response.getStdout().trim() : "";
            String expectedOutput = tc.getExpectedOutput().trim();
            boolean passed = actualOutput.equals(expectedOutput) && "SUCCESS".equals(response.getStatus());
            
            if (passed) passedCount++;
            else allPassed = false;

            if (response.getExecutionTimeMs() != null) {
                maxExecutionTime = Math.max(maxExecutionTime, response.getExecutionTimeMs());
            }

            results.add(SubmissionResultDto.TestCaseResultDto.builder()
                    .passed(passed)
                    .input(tc.getInput())
                    .expectedOutput(expectedOutput)
                    .actualOutput(actualOutput)
                    .errorMessage(response.getStderr() != null ? response.getStderr() : response.getCompileOutput())
                    .build());
        }

        return SubmissionResultDto.builder()
                .accepted(allPassed)
                .status(allPassed ? "ACCEPTED" : "WRONG_ANSWER")
                .passedTestCases(passedCount)
                .totalTestCases(request.getTestCases().size())
                .executionTimeMs(maxExecutionTime)
                .results(results)
                .build();
    }

    @Override
    public SubmissionResultDto submitSolution(String slug, SubmitCodeRequest request, Long userId) {
        Problem problem = problemRepository.findBySlug(slug)
                .orElseThrow(() -> new ProblemNotFoundException("Problem not found: " + slug));

        // Fetch ONLY hidden test cases (isHidden = true)
        List<TestCase> hiddenTestCases = testCaseRepository.findByProblemIdAndIsHiddenTrue(problem.getId());
        
        List<SubmissionResultDto.TestCaseResultDto> results = new ArrayList<>();
        boolean allPassed = true;
        int passedCount = 0;
        int maxExecutionTime = 0;

        // Run code against each hidden test case sequentially
        for (TestCase tc : hiddenTestCases) {
            
            // Call playground service to execute the code
            PlaygroundClient.ExecutionResponse response = playgroundClient.executeCode(
                    request.getLanguageId(), 
                    request.getCode(), 
                    tc.getInput()
            );

            // Safely extract stdout and trim to prevent trailing newline issues
            String actualOutput = response.getStdout() != null ? response.getStdout().trim() : "";
            String expectedOutput = tc.getExpectedOutput().trim();
            
            // Check if execution succeeded AND output matches expected
            boolean passed = actualOutput.equals(expectedOutput) && "SUCCESS".equals(response.getStatus());
            
            if (passed) {
                passedCount++;
            } else {
                allPassed = false;
            }

            if (response.getExecutionTimeMs() != null) {
                maxExecutionTime = Math.max(maxExecutionTime, response.getExecutionTimeMs());
            }

            // Compile the result for this specific test case
            results.add(SubmissionResultDto.TestCaseResultDto.builder()
                    .passed(passed)
                    .input(tc.getInput())
                    .expectedOutput(expectedOutput)
                    .actualOutput(actualOutput)
                    .errorMessage(response.getStderr() != null ? response.getStderr() : response.getCompileOutput())
                    .build());
        }

        // Update User Progress (Only if user is logged in)
        if (userId != null) {
            UserProgress progress = userProgressRepository.findByUserIdAndProblemId(userId, problem.getId())
                    .orElse(UserProgress.builder()
                            .userId(userId)
                            .problem(problem)
                            .build());

            progress.setSubmittedCode(request.getCode());
            progress.setLanguageId(request.getLanguageId());
            
            if (allPassed) {
                progress.setStatus(UserProgress.ProgressStatus.SOLVED);
                progress.setSolvedAt(Instant.now());
            } else if (progress.getStatus() != UserProgress.ProgressStatus.SOLVED) {
                // Only downgrade to ATTEMPTED if they haven't already SOLVED it
                progress.setStatus(UserProgress.ProgressStatus.ATTEMPTED);
            }
            userProgressRepository.save(progress);
        }

        // Return the final aggregated result
        return SubmissionResultDto.builder()
                .accepted(allPassed)
                .status(allPassed ? "ACCEPTED" : "WRONG_ANSWER")
                .passedTestCases(passedCount)
                .totalTestCases(hiddenTestCases.size())
                .executionTimeMs(maxExecutionTime)
                .results(results)
                .build();
    }
}