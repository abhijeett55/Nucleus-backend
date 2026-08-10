package com.nucleus.billingservice.seed;

import com.nucleus.billingservice.model.Plan;
import com.nucleus.billingservice.repository.PlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Profile("!test") // don't run against the test DB / mocked context
public class PlanSeedLoader implements CommandLineRunner {

    private final PlanRepository planRepository;

    @Override
    public void run(String... args) {
        if (planRepository.count() > 0) {
            return; // already seeded
        }

        planRepository.saveAll(List.of(
                Plan.builder()
                        .planKey("build")
                        .name("Build")
                        .description("For learning and experimenting")
                        .priceCents(0)
                        .mode(Plan.ToggleMode.SDK)
                        .ctaLabel("Continue on Build")
                        .ctaVariant(Plan.CtaVariant.NEUTRAL)
                        .highlight(false)
                        .usage(List.of("Up to 40 hours of monthly VM credits", "Unlimited Sandboxes & Devboxes"))
                        .sortOrder(1)
                        .build(),

                Plan.builder()
                        .planKey("build-editor")
                        .name("Build")
                        .description("For learning and experimenting")
                        .priceCents(0)
                        .mode(Plan.ToggleMode.EDITOR)
                        .ctaLabel("Continue on Build")
                        .ctaVariant(Plan.CtaVariant.NEUTRAL)
                        .highlight(false)
                        .usage(List.of("Up to 40 hours of monthly VM credits", "Unlimited Sandboxes & Devboxes"))
                        .sortOrder(1)
                        .build(),

                Plan.builder()
                        .planKey("pro")
                        .name("Pro")
                        .description("Pay as you go with a monthly subscription")
                        .priceCents(1200)
                        .priceSuffix("per month\nper workspace")
                        .mode(Plan.ToggleMode.EDITOR)
                        .ctaLabel("Start your Pro plan")
                        .ctaVariant(Plan.CtaVariant.ACCENT)
                        .highlight(true)
                        .usage(List.of("Start from 100 hours of monthly VM credits", "Unlimited Sandboxes & Devboxes"))
                        .sortOrder(2)
                        .build(),

                Plan.builder()
                        .planKey("scale")
                        .name("Scale")
                        .description("Use CodeSandbox SDK with higher limits")
                        .priceCents(17000)
                        .priceSuffix("per month\nper workspace")
                        .mode(Plan.ToggleMode.SDK)
                        .ctaLabel("Start your Scale plan")
                        .ctaVariant(Plan.CtaVariant.ACCENT)
                        .highlight(true)
                        .usage(List.of("Start from 1,000 hours of monthly VM credits", "Unlimited Sandboxes & Devboxes"))
                        .sortOrder(2)
                        .build(),

                Plan.builder()
                        .planKey("enterprise")
                        .name("Enterprise")
                        .description("Cloud development & code execution at scale")
                        .priceCents(null) // Custom pricing
                        .mode(Plan.ToggleMode.SDK)
                        .ctaLabel("Contact us")
                        .ctaVariant(Plan.CtaVariant.HIGHLIGHT)
                        .highlight(false)
                        .usage(List.of("Custom VM credit allocation", "Dedicated infrastructure & support"))
                        .sortOrder(3)
                        .build()
        ));

        System.out.println("Plan seed data loaded successfully!");
    }
}