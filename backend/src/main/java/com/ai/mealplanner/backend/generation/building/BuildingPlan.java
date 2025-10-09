package com.ai.mealplanner.backend.generation.building;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.ai.mealplanner.backend.controller.GenerateRequest;
import com.ai.mealplanner.backend.generation.validation.AiDietPlanDto;
import com.ai.mealplanner.backend.generation.validation.AiIngredientCountableDto;
import com.ai.mealplanner.backend.generation.validation.AiIngredientUncountableDto;
import com.ai.mealplanner.backend.generation.validation.AiNutritionDto;
import com.ai.mealplanner.backend.model.Aim;
import com.ai.mealplanner.backend.model.DietDay;
import com.ai.mealplanner.backend.model.DietPlan;
import com.ai.mealplanner.backend.model.Gender;
import com.ai.mealplanner.backend.model.Ingredient;
import com.ai.mealplanner.backend.model.IngredientCountable;
import com.ai.mealplanner.backend.model.IngredientUncountable;
import com.ai.mealplanner.backend.model.Meal;
import com.ai.mealplanner.backend.model.Nutrition;

@Component
public class BuildingPlan {
    
    public DietPlan build(AiDietPlanDto aiDietPlanDto) {
        DietPlan dietPlan = new DietPlan();

        List<DietDay> days = new ArrayList<>();
        for (int i = 0; i < aiDietPlanDto.days.size(); i++) {
            DietDay dietDay = new DietDay();
            dietDay.setDayOfWeek(i + 1);
            
            List<Meal> meals = new ArrayList<>();
            for (int j = 0; j < aiDietPlanDto.days.get(i).meals.size(); j++) {
                Meal meal = new Meal();
                meal.setMealNumber(j + 1);
                meal.setName(aiDietPlanDto.days.get(i).meals.get(j).name);

                List<Ingredient> ingredients = new ArrayList<>();
                for (int k = 0; k < aiDietPlanDto.days.get(i).meals.get(j).ingredients.size(); k++) {
                    var aiIng = aiDietPlanDto.days.get(i).meals.get(j).ingredients.get(k);

                    if (aiIng instanceof AiIngredientCountableDto c) {
                        IngredientCountable ingredient = new IngredientCountable(
                            c.name,
                            c.quantity == null ? null : c.quantity,
                            mapNutrition(c.nutritionPerUnit)
                        );
                        ingredients.add(ingredient);
                    } else if (aiIng instanceof AiIngredientUncountableDto u) {
                        IngredientUncountable ingredient = new IngredientUncountable(
                            u.name,
                            u.mass_g == null ? null : u.mass_g.doubleValue(),
                            mapNutrition(u.nutritionPer100g)
                        );
                        ingredients.add(ingredient);
                    }
                }
                meal.setIngredients(ingredients);
                meals.add(meal);
            }
            dietDay.setMeals(meals);
            days.add(dietDay);
        }
        dietPlan.setDays(days);
        
        return dietPlan;
    }

    private Nutrition mapNutrition(AiNutritionDto n) {
        if (n == null) return null;
        Nutrition r = new Nutrition();
        r.setCalories(n.calories);
        r.setProteins_g(n.proteins_g);
        r.setFats_g(n.fats_g);
        r.setCarbohydrates_g(n.carbohydrates_g);
        r.setFiber_g(n.fiber_g);
        r.setCalcium_mg(n.calcium_mg);
        r.setIron_mg(n.iron_mg);
        r.setMagnesium_mg(n.magnesium_mg);
        r.setPotassium_mg(n.potassium_mg);
        r.setZinc_mg(n.zinc_mg);
        r.setPhosphorus_mg(n.phosphorus_mg);
        r.setVitamins(n.vitamins);
        return r;
    }

    public String cpfcValuesAreValid(DietPlan dietPlan, GenerateRequest request) {
        String cpfcValid = "";

        double targetCalories;
        double targetProteins_g;
        double targetFats_g;
        double targetCarbohydrates_g;

        double receivedCalories = dietPlan.getNutrition().getCalories() / 7;
        double receivedProteins_g = dietPlan.getNutrition().getProteins_g() / 7;
        double receivedFats_g = dietPlan.getNutrition().getFats_g() / 7;
        double receivedCarbohydrates_g = dietPlan.getNutrition().getCarbohydrates_g() / 7;

        if (request.getAim() == Aim.HYPERTROPHY && request.getGender() == Gender.MALE) {
            targetCalories = (370 + 21.6 * request.getLeanBodyMass()) * 1.55;
            targetProteins_g = request.getLeanBodyMass() * 1.8;
            targetFats_g = request.getBodyMass() * 0.9;
            targetCarbohydrates_g = (targetCalories - (targetProteins_g * 4 + targetFats_g * 9)) / 4;
        }
        else if (request.getAim() == Aim.HYPERTROPHY && request.getGender() == Gender.FEMALE) {
            targetCalories = (370 + 21.6 * request.getLeanBodyMass()) * 1.50;
            targetProteins_g = request.getLeanBodyMass() * 1.8;
            targetFats_g = request.getBodyMass() * 0.9;
            targetCarbohydrates_g = (targetCalories - (targetProteins_g * 4 + targetFats_g * 9)) / 4;
        }
        else if (request.getAim() == Aim.STRENGTH && request.getGender() == Gender.MALE) {
            targetCalories = (370 + 21.6 * request.getLeanBodyMass()) * 1.55;
            targetProteins_g = request.getLeanBodyMass() * 1.8;
            targetFats_g = request.getBodyMass() * 1.0;
            targetCarbohydrates_g = (targetCalories - (targetProteins_g * 4 + targetFats_g * 9)) / 4;
        }
        else if (request.getAim() == Aim.STRENGTH && request.getGender() == Gender.FEMALE) {
            targetCalories = (370 + 21.6 * request.getLeanBodyMass()) * 1.50;
            targetProteins_g = request.getLeanBodyMass() * 1.8;
            targetFats_g = request.getBodyMass() * 1.0;
            targetCarbohydrates_g = (targetCalories - (targetProteins_g * 4 + targetFats_g * 9)) / 4;
        }
        else if (request.getAim() == Aim.RECOVERY && request.getGender() == Gender.MALE) {
            targetCalories = (370 + 21.6 * request.getLeanBodyMass()) * 1.35;
            targetProteins_g = request.getLeanBodyMass() * 1.6;
            targetFats_g = request.getBodyMass() * 1.1;
            targetCarbohydrates_g = (targetCalories - (targetProteins_g * 4 + targetFats_g * 9)) / 4;
        }
        else {
            targetCalories = (370 + 21.6 * request.getLeanBodyMass()) * 1.35;
            targetProteins_g = request.getLeanBodyMass() * 1.6;
            targetFats_g = request.getBodyMass() * 1.0;
            targetCarbohydrates_g = (targetCalories - (targetProteins_g * 4 + targetFats_g * 9)) / 4;
        }

        if (Math.abs(receivedCalories - targetCalories) > targetCalories * 0.15) {
            if ((receivedCalories - targetCalories) > 0) {
                cpfcValid = cpfcValid + "Calories are greater than the target. Your target calories (average within a week) are " + targetCalories + " per day." + "And you generated in average " + receivedCalories + " per day. Regenerate the diet plan.";
            }
            else {
                cpfcValid = cpfcValid + "Calories are less than the target. Your target calories (average within a week) are " + targetCalories + " per day." + "And you generated in average " + receivedCalories + " per day. Regenerate the diet plan.";
            }
        }
        if (Math.abs(receivedProteins_g - targetProteins_g) > targetProteins_g * 0.15) {
            if ((receivedProteins_g - targetProteins_g) > 0) {
                cpfcValid = cpfcValid + "Proteins are greater than the target. Your target proteins (average within a week) are " + targetProteins_g + " per day." + "And you generated in average " + receivedProteins_g + " per day. Regenerate the diet plan.";
            }
            else {
                cpfcValid = cpfcValid + "Proteins are less than the target. Your target proteins (average within a week) are " + targetProteins_g + " per day." + "And you generated in average " + receivedProteins_g + " per day. Regenerate the diet plan.";
            }
        }
        if (Math.abs(receivedFats_g - targetFats_g) > targetFats_g * 0.15) {
            if ((receivedFats_g - targetFats_g) > 0) {
                cpfcValid = cpfcValid + "Fats are greater than the target. Your target fats (average within a week) are " + targetFats_g + " per day." + "And you generated in average " + receivedFats_g + " per day. Regenerate the diet plan.";
            }
            else {
                cpfcValid = cpfcValid + "Fats are less than the target. Your target fats (average within a week) are " + targetFats_g + " per day." + "And you generated in average " + receivedFats_g + " per day. Regenerate the diet plan.";
            }
        }
        if (Math.abs(receivedCarbohydrates_g - targetCarbohydrates_g) > targetCarbohydrates_g * 0.15) {
            if ((receivedCarbohydrates_g - targetCarbohydrates_g) > 0) {
                cpfcValid = cpfcValid + "Carbohydrates are greater than the target. Your target carbohydrates (average within a week) are " + targetCarbohydrates_g + " per day." + "And you generated in average " + receivedCarbohydrates_g + " per day. Regenerate the diet plan.";
            }
            else {
                cpfcValid = cpfcValid + "Carbohydrates are less than the target. Your target carbohydrates (average within a week) are " + targetCarbohydrates_g + " per day." + "And you generated in average " + receivedCarbohydrates_g + " per day. Regenerate the diet plan.";
            }
        }

        if (cpfcValid.isBlank()) {
            cpfcValid = "OK";
        }

        return cpfcValid;
    }
}