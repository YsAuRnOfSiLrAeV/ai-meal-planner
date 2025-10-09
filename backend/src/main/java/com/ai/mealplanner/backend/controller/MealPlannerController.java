package com.ai.mealplanner.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.ai.mealplanner.backend.model.DietPlan;
import com.ai.mealplanner.backend.service.MealPlannerService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MealPlannerController {

	private final MealPlannerService service;

	public MealPlannerController(MealPlannerService service) {
		this.service = service;
	}

	@PostMapping(path = "/plan", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public DietPlan generate(@RequestBody GenerateRequest request) {
		try {
			return service.generate(request);
		} catch (IllegalArgumentException | jakarta.validation.ConstraintViolationException e) {
			throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY, "AI returned invalid/unfinished JSON");
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "AI upstream error");
		}
	}
}
