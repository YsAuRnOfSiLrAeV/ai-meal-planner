package com.ai.mealplanner.backend.generation.validation;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.DecimalMin;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AiNutritionDto {
    @NotNull public Double calories;
    @NotNull public Double proteins_g;
    @NotNull public Double fats_g;
    @NotNull public Double carbohydrates_g;
    @NotNull public Double fiber_g;
    @NotNull public Double calcium_mg;
    @NotNull public Double iron_mg;
    @NotNull public Double magnesium_mg;
    @NotNull public Double potassium_mg;
    @NotNull public Double zinc_mg;
    @NotNull public Double phosphorus_mg;

    @NotNull
    public Map<@Pattern(regexp = "^[a-z0-9]+$") String, @NotNull @DecimalMin("0.0") Double> vitamins;
}

