package com.ai.mealplanner.backend.generation;

import org.springframework.stereotype.Component;

import com.ai.mealplanner.backend.generation.ai.AiClient;
import com.ai.mealplanner.backend.generation.ai.PlanAiRequestBuilder;
import com.ai.mealplanner.backend.generation.building.BuildingPlan;
import com.ai.mealplanner.backend.generation.validation.AiDietPlanDto;
import com.ai.mealplanner.backend.generation.validation.DietPlanValidator;
import com.ai.mealplanner.backend.controller.GenerateRequest;
import com.ai.mealplanner.backend.model.DietPlan;

@Component
public class GenerateDietPlan {

	private final DietPlanValidator dietPlanValidator;
	private final PlanAiRequestBuilder promptBuilder;
	private final AiClient aiClient;
	private final BuildingPlan buildingPlan;

	public GenerateDietPlan(PlanAiRequestBuilder promptBuilder, AiClient aiClient, DietPlanValidator dietPlanValidator, BuildingPlan buildingPlan) {
		this.promptBuilder = promptBuilder;
		this.aiClient = aiClient;
		this.dietPlanValidator = dietPlanValidator;
		this.buildingPlan = buildingPlan;
	}

	public DietPlan generate(GenerateRequest request) {
		String basePrompt = promptBuilder.buildPrompt(request);
		System.out.println(basePrompt); // TODO: remove
		String json = aiClient.chat(basePrompt);
		System.out.println(json); // TODO: remove

		AiDietPlanDto aiDietPlanDto = dietPlanValidator.parseAndValidate(json);
		DietPlan dietPlan = buildingPlan.build(aiDietPlanDto);
		dietPlan.setAim(request.getAim()); 
		dietPlan.setPreparationStyle(request.getPreparationStyle());
		String cpfcValid = buildingPlan.cpfcValuesAreValid(dietPlan, request);

		// int i = 0;
		// while (!cpfcValid.equals("OK") && i < 2) {
		// 	String prompt = basePrompt + "\n" + cpfcValid;
		// 	json = aiClient.chat(prompt);
		// 	aiDietPlanDto = dietPlanValidator.parseAndValidate(json);
		// 	dietPlan = buildingPlan.build(aiDietPlanDto);
		// 	dietPlan.setAim(request.getAim()); 
		// 	dietPlan.setPreparationStyle(request.getPreparationStyle());
		// 	cpfcValid = buildingPlan.cpfcValuesAreValid(dietPlan, request);
		// 	i++;
		// }
		
		return dietPlan;
	}
}
