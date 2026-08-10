package com.nucleus.billingservice.service;

import com.nucleus.billingservice.dto.PlanDto;
import com.nucleus.billingservice.exception.PlanNotFoundException;
import com.nucleus.billingservice.model.Plan;
import com.nucleus.billingservice.repository.PlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    @Override
    public List<PlanDto> getPlansByMode(Plan.ToggleMode mode) {
        return planRepository.findByModeOrderBySortOrderAsc(mode).stream()
                .map(PlanDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public PlanDto getPlanByKey(String planKey) {
        Plan plan = planRepository.findByPlanKey(planKey)
                .orElseThrow(() -> new PlanNotFoundException("No plan found with key: " + planKey));
        return PlanDto.fromEntity(plan);
    }
}