package com.nucleus.billingservice.repository;

import com.nucleus.billingservice.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlanRepository extends JpaRepository<Plan, String> {

    Optional<Plan> findByPlanKey(String planKey);
    boolean existsByPlanKey(String planKey);
    List<Plan> findByModeOrderBySortOrderAsc(Plan.ToggleMode mode);
    List<Plan> findAllByOrderBySortOrderAsc();
}