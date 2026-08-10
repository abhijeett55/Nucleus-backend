package com.nucleus.billingservice.repository;

import com.nucleus.billingservice.model.Plan;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PlanRepository extends MongoRepository<Plan, String> {
    List<Plan> findByModeOrderBySortOrderAsc(Plan.ToggleMode mode);
    Optional<Plan> findByPlanKey(String planKey);
}