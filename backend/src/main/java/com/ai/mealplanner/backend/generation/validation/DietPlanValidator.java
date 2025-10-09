package com.ai.mealplanner.backend.generation.validation;

import java.util.Set;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;

@Component
public class DietPlanValidator {

	private final ObjectMapper objectMapper;
	private final Validator validator;

	public DietPlanValidator(ObjectMapper objectMapper, Validator validator) {
		this.objectMapper = objectMapper;
		this.validator = validator;
	}

	public AiDietPlanDto parseAndValidate(String json) {
		String cleaned = cleanAiJson(json);
		AiDietPlanDto dto = parse(cleaned);
		validate(dto);
		return dto;
	}

	private String cleanAiJson(String s) {
		if (s == null) return null;
		String t = s.trim();
	
		if (t.startsWith("```")) {
			int nl = t.indexOf('\n');
			if (nl > 0) {
				t = t.substring(nl + 1).trim();
			}
		}
		if (t.endsWith("```")) {
			t = t.substring(0, t.length() - 3).trim();
		}
		return t;
	}

	private AiDietPlanDto parse(String json) {
		try {
			return objectMapper.readValue(json, AiDietPlanDto.class);
		} catch (JsonProcessingException e) {
			throw new IllegalArgumentException("Failed to parse AI response JSON", e);
		}
	}

	private void validate(AiDietPlanDto dto) {
		Set<ConstraintViolation<AiDietPlanDto>> violations = validator.validate(dto);
		if (!violations.isEmpty()) {
			throw new ConstraintViolationException("AI response failed validation", violations);
		}
	}
}