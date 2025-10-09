package com.ai.mealplanner.backend.generation.validation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.AssertTrue;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AiIngredientUncountableDto extends AiIngredientDto {
    @Min(1) @Max(500)
    public Integer mass_g;

    @Valid @NotNull
    public AiNutritionDto nutritionPer100g;

    @AssertTrue
    public boolean isValidShape() {
        return mass_g != null && nutritionPer100g != null;
    }
}

