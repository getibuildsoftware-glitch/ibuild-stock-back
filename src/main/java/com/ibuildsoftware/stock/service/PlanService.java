package com.ibuildsoftware.stock.service;

import com.ibuildsoftware.stock.enun.PlanType;
import com.ibuildsoftware.stock.model.Plan;
import com.ibuildsoftware.stock.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<Plan> findAllByAtive(Boolean ative) {
        return planRepository.findAllByAtive(ative);
    }

    public List<Plan> findAllByPlanType(PlanType planType) {
        return planRepository.findAllByPlanType(planType);
    }

    public Optional<Plan> findByName(String name) {
        return planRepository.findByName(name);
    }

    public void deleteById(Long id) {
        planRepository.deleteById(id);
    }
}
