package com.ai.mealplanner.backend.generation.validation;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.EXISTING_PROPERTY, property = "type", visible = true)
@JsonSubTypes({
	@JsonSubTypes.Type(value = AiIngredientCountableDto.class, name = "COUNTABLE"),
	@JsonSubTypes.Type(value = AiIngredientUncountableDto.class, name = "UNCOUNTABLE")
})
public abstract class AiIngredientDto {
	@NotNull
	public String type;

	@NotBlank
	public String name;
}