package com.nucleus.problemservice.service;

import com.nucleus.problemservice.dto.*;
import java.util.List;

public interface ProblemService {
    List<TopicDto> getAllTopics();
    List<ProblemListDto> getAllProblems(Long userId);
    ProblemDetailDto getProblemBySlug(String slug, Long userId);
    SubmissionResultDto submitSolution(String slug, SubmitCodeRequest request, Long userId);
    SubmissionResultDto runSolution(String slug, RunCodeRequest request);
}