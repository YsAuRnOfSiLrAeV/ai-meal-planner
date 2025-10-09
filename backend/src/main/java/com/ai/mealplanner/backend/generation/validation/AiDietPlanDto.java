package com.ai.mealplanner.backend.generation.validation;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AiDietPlanDto {
	@NotNull
	public String preparationStyle;

	@Size(min = 7, max = 7)
	@Valid
	public List<AiDayDto> days;
}