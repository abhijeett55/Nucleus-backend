package com.nucleus.problemservice.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nucleus.problemservice.dto.seed.SeedProblemDto;
import com.nucleus.problemservice.dto.seed.SeedTestCaseDto;
import com.nucleus.problemservice.model.Problem;
import com.nucleus.problemservice.model.TestCase;
import com.nucleus.problemservice.model.Topic;
import com.nucleus.problemservice.repository.ProblemRepository;
import com.nucleus.problemservice.repository.TestCaseRepository;
import com.nucleus.problemservice.repository.TopicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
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
        // Load all JSON files under resources/seed/
        Resource[] resources = new PathMatchingResourcePatternResolver()
                .getResources("classpath:seed/*.json");

        List<SeedProblemDto> seedProblems = new ArrayList<>();

        for (Resource resource : resources) {
            try (InputStream inputStream = resource.getInputStream()) {
                JsonNode root = objectMapper.readTree(inputStream);

                if (root.isArray()) {
                    seedProblems.addAll(
                            objectMapper.convertValue(root, new TypeReference<List<SeedProblemDto>>() {})
                    );
                } else {
                    seedProblems.add(objectMapper.treeToValue(root, SeedProblemDto.class));
                }
                System.out.println("📄 Loaded seed file: " + resource.getFilename());
            }
        }

        Map<String, Topic> topicMap = new HashMap<>();
        int nextTopicOrder = (int) topicRepository.count() + 1;
        int addedCount = 0;

        for (SeedProblemDto dto : seedProblems) {
            // Skip if this problem slug already exists in DB
            if (problemRepository.findBySlug(dto.getSlug()).isPresent()) {
                System.out.println("⏭️ Skipping existing problem: " + dto.getSlug());
                continue;
            }

            String topicSlug = dto.getTopicName().toLowerCase().replace(" ", "-");

            // Reuse topic if already loaded in this run or already in DB
            final int order = nextTopicOrder;
            boolean[] createdNewTopic = {false};

            Topic topic = topicMap.computeIfAbsent(dto.getTopicName(), name ->
                    topicRepository.findBySlug(topicSlug)
                            .orElseGet(() -> {
                                createdNewTopic[0] = true;
                                return topicRepository.save(Topic.builder()
                                        .name(name)
                                        .slug(topicSlug)
                                        .displayOrder(order)
                                        .build());
                            })
            );

            if (createdNewTopic[0]) {
                nextTopicOrder++;
            }

            String starterCodeJson = objectMapper.writeValueAsString(dto.getStarterCode());

            Problem problem = problemRepository.save(Problem.builder()
                    .title(dto.getTitle())
                    .slug(dto.getSlug())
                    .difficulty(Problem.Difficulty.valueOf(dto.getDifficulty().toUpperCase()))
                    .description(dto.getDescription())
                    .starterCode(starterCodeJson)
                    .topic(topic)
                    .build());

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

            addedCount++;
            System.out.println("✅ Seeded problem: " + dto.getSlug());
        }

        if (addedCount == 0) {
            System.out.println("ℹ️ No new problems to seed. Database is up to date.");
        } else {
            System.out.println("✅ Successfully seeded " + addedCount + " new problems!");
        }
    }
}