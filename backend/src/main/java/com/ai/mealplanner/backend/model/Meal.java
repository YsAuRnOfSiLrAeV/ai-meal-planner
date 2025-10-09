package com.ai.mealplanner.backend.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Meal {
    private Integer mealNumber;
    private String name;
    private List<Ingredient> ingredients = new ArrayList<>();
    private Nutrition nutrition;

    public Meal() {}
    public Meal(Integer mealNumber, String name, List<Ingredient> ingredients) {
        this.mealNumber = mealNumber;
        this.name = name;
        if (ingredients != null){
            this.ingredients = new ArrayList<>(ingredients);
            computeNutrition();
        }
    }

    public Integer getMealNumber() { return mealNumber; }
    public void setMealNumber(Integer mealNumber) { this.mealNumber = mealNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Ingredient> getIngredients() { return Collections.unmodifiableList(ingredients); }
    public void setIngredients(List<Ingredient> ingredients) { this.ingredients = ingredients; computeNutrition(); }

    public Nutrition getNutrition() { return nutrition; }

    private void computeNutrition() {
        Nutrition total = new Nutrition();
        if (ingredients == null) return;
        for (Ingredient ing : ingredients) {
            total = total.plus(ing.getTotalNutrition());
        }
        this.nutrition = total;
    }
}
