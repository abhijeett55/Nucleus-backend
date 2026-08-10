package com.nucleus.billingservice.dto;

import com.nucleus.billingservice.model.Plan;

import java.util.List;

public record PlanDto(
        String planKey,
        String name,
        String description,
        Integer priceCents,
        String priceSuffix,
        String mode,
        String ctaLabel,
        String ctaVariant,
        boolean highlight,
        List<String> usage
) {
    public static PlanDto fromEntity(Plan plan) {
        return new PlanDto(
                plan.getPlanKey(),
                plan.getName(),
                plan.getDescription(),
                plan.getPriceCents(),
                plan.getPriceSuffix(),
                plan.getMode().name().toLowerCase(),
                plan.getCtaLabel(),
                plan.getCtaVariant().name().toLowerCase(),
                plan.isHighlight(),
                plan.getUsage()
        );
    }
}