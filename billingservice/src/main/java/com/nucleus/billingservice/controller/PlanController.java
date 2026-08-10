package com.nucleus.billingservice.controller;

import com.nucleus.billingservice.dto.PlanDto;
import com.nucleus.billingservice.model.Plan;
import com.nucleus.billingservice.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    @GetMapping
    public List<PlanDto> getPlans(@RequestParam(defaultValue = "sdk") String mode) {
        Plan.ToggleMode toggleMode = Plan.ToggleMode.valueOf(mode.toUpperCase());
        return planService.getPlansByMode(toggleMode);
    }

    @GetMapping("/{planKey}")
    public PlanDto getPlan(@PathVariable String planKey) {
        return planService.getPlanByKey(planKey);
    }
}