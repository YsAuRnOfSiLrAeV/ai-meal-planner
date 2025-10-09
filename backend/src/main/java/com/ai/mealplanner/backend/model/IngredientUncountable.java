package com.ai.mealplanner.backend.model;

public class IngredientUncountable implements Ingredient {
    private String name;
    private Double mass_g;
    private Nutrition nutritionPer100g;

    public IngredientUncountable() {}

    public IngredientUncountable(String name, Double mass_g, Nutrition nutritionPer100g) {
        this.name = name;
        this.mass_g = mass_g;
        this.nutritionPer100g = nutritionPer100g;
    }

    @Override
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getMass_g() { return mass_g; }
    public void setMass_g(Double mass_g) { this.mass_g = mass_g; }

    public Nutrition getNutritionPer100g() { return nutritionPer100g; }
    public void setNutritionPer100g(Nutrition nutritionPer100g) { this.nutritionPer100g = nutritionPer100g; }

    @Override
    public Nutrition getTotalNutrition() {
        if (nutritionPer100g == null || mass_g == null) {
            return new Nutrition();
        }
        double factor = mass_g / 100.0;
        return nutritionPer100g.scale(factor);
    }
}
