package com.ai.mealplanner.backend.model;

import java.util.List;

public class DietPlan {
    private Aim aim;
    private Nutrition nutrition;
    private PreparationStyle preparationStyle;
    private List<DietDay> days;

    public DietPlan() {}
    public DietPlan(Aim aim, PreparationStyle preparationStyle, List<DietDay> days) {
        this.aim = aim;
        this.days = days;
        computeNutrition();
    }

    public Aim getAim() { return aim; }
    public void setAim(Aim aim) { this.aim = aim; } 

    public PreparationStyle getPreparationStyle() { return preparationStyle; }
    public void setPreparationStyle(PreparationStyle preparationStyle) { this.preparationStyle = preparationStyle; }

    public List<DietDay> getDays() { return days; }
    public void setDays(List<DietDay> days) { this.days = days; computeNutrition(); }

    public Nutrition getNutrition() { return nutrition; }
    private void computeNutrition() {
        Nutrition total = new Nutrition();
        if (days == null) return;
        for (DietDay day : days) {
            total = total.plus(day.getNutrition());
        }
        this.nutrition = total;
    }
}
