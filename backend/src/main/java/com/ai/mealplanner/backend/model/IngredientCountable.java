package com.ai.mealplanner.backend.model;

public class IngredientCountable implements Ingredient {
    private String name;
    private Integer quantity;
    private Nutrition nutritionPerUnit;

    public IngredientCountable() {}

    public IngredientCountable(String name, Integer quantity, Nutrition nutritionPerUnit) {
        this.name = name;
        this.quantity = quantity;
        this.nutritionPerUnit = nutritionPerUnit;
    }

    @Override
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Nutrition getNutritionPerUnit() { return nutritionPerUnit; }
    public void setNutritionPerUnit(Nutrition nutritionPerUnit) { this.nutritionPerUnit = nutritionPerUnit; }

    @Override
    public Nutrition getTotalNutrition() {
        if (nutritionPerUnit == null || quantity == null) {
            return new Nutrition();
        }
        return nutritionPerUnit.scale(quantity);
    }
}
