package com.ai.mealplanner.backend.model;

import java.util.ArrayList;
import java.util.List;

public class DietDay {
    private Integer dayOfWeek;
    private List<Meal> meals = new ArrayList<>();
    private Nutrition nutrition;

    public DietDay() {}
    public DietDay(Integer dayOfWeek, List<Meal> meals) {
        this.dayOfWeek = dayOfWeek;
        if (meals != null){
            this.meals = new ArrayList<>(meals);
            computeNutrition();
        }
    }

    public Integer getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(Integer dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public List<Meal> getMeals() { return meals; }
    public void setMeals(List<Meal> meals) { this.meals = meals; computeNutrition(); }

    public Nutrition getNutrition() { return nutrition; }
    private void computeNutrition() {
        Nutrition total = new Nutrition();
        if (meals == null) return;
        for (Meal meal : meals) {
            total = total.plus(meal.getNutrition());
        }
        this.nutrition = total;
    }
}
