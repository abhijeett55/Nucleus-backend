package com.nucleus.problemservice.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nucleus.problemservice.dto.seed.SeedProblemDto;
import com.nucleus.problemservice.dto.seed.SeedTestCaseDto;
import com.nucleus.problemservice.model.*;
import com.nucleus.problemservice.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ProblemRepository problemRepository;
    private final TopicRepository topicRepository;
    private final TestCaseRepository testCaseRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        if (problemRepository.count() > 0) {
            System.out.println("⚠️ Database already has problems. Skipping Seeder.");
            return;
        }

        // 1. Read the JSON file from resources/seed/problems.json
        InputStream inputStream = new ClassPathResource("seed/problems.json").getInputStream();
        List<SeedProblemDto> seedProblems = objectMapper.readValue(inputStream, new TypeReference<>() {});

        // 2. Keep track of topics we create so we don't duplicate them
        Map<String, Topic> topicMap = new HashMap<>();

        for (SeedProblemDto dto : seedProblems) {
            // Setup or get the Topic
            Topic topic = topicMap.computeIfAbsent(dto.getTopicName(), name -> 
                topicRepository.findBySlug(name.toLowerCase().replace(" ", "-"))
                    .orElseGet(() -> topicRepository.save(Topic.builder()
                            .name(name)
                            .slug(name.toLowerCase().replace(" ", "-"))
                            .displayOrder(topicMap.size() + 1)
                            .build()))
            );

            // Convert the Language Map to a JSON String for the database
            String starterCodeJson = objectMapper.writeValueAsString(dto.getStarterCode());

            // Save the Problem
            Problem problem = problemRepository.save(Problem.builder()
                    .title(dto.getTitle())
                    .slug(dto.getSlug())
                    .difficulty(Problem.Difficulty.valueOf(dto.getDifficulty().toUpperCase()))
                    .description(dto.getDescription())
                    .starterCode(starterCodeJson)
                    .topic(topic)
                    .build());

            // Save the Test Cases
            if (dto.getTestCases() != null) {
                for (SeedTestCaseDto tc : dto.getTestCases()) {
                    testCaseRepository.save(TestCase.builder()
                            .problem(problem)
                            .input(tc.getInput())
                            .expectedOutput(tc.getExpectedOutput())
                            .isHidden(tc.isHidden())
                            .build());
                }
            }
        }

        System.out.println("✅ Successfully seeded " + seedProblems.size() + " problems from JSON!");
    }
}