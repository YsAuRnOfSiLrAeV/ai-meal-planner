package com.ai.mealplanner.backend.generation.validation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AiIngredientCountableDto extends AiIngredientDto {
    @Min(1) @Max(25)
    public Integer quantity;

    @Valid @NotNull
    public AiNutritionDto nutritionPerUnit;

    @AssertTrue
    public boolean isValidShape() {
        return quantity != null && nutritionPerUnit != null;
    }
}
