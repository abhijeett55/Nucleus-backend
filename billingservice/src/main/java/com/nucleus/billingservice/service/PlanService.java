package com.nucleus.billingservice.service;

import com.nucleus.billingservice.dto.PlanDto;
import com.nucleus.billingservice.model.Plan;

import java.util.List;

public interface PlanService {
    List<PlanDto> getPlansByMode(Plan.ToggleMode mode);
    PlanDto getPlanByKey(String planKey);
}