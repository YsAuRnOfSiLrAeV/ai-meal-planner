package com.ai.mealplanner.backend.generation.validation;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AiMealDto {
    @Min(1) @Max(4)
    public Integer mealNumber;

    @NotBlank
    public String name;

    @Size(min = 1, max = 7)
    @Valid
    public List<AiIngredientDto> ingredients;
}
