package com.ai.mealplanner.backend.generation.validation;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AiDayDto {
    @Min(1) @Max(7)
    public Integer dayNumber;

    @Size(min = 4, max = 4)
    @Valid
    public List<AiMealDto> meals;
}

