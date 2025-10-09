package com.ai.mealplanner.backend.service;

import org.springframework.stereotype.Service;

import com.ai.mealplanner.backend.controller.GenerateRequest;
import com.ai.mealplanner.backend.generation.GenerateDietPlan;
import com.ai.mealplanner.backend.model.DietPlan;

@Service
public class MealPlannerService {
    private final GenerateDietPlan generateDietPlan;

    public MealPlannerService(GenerateDietPlan generateDietPlan) {
        this.generateDietPlan = generateDietPlan;
    }

    public DietPlan generate(GenerateRequest request) {
        return generateDietPlan.generate(request);
    }
}