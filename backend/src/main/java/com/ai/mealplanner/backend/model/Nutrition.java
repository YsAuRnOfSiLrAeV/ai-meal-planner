package com.ai.mealplanner.backend.model;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Nutrition {
    private Double calories;
    private Double proteins_g;
    private Double fats_g;
    private Double carbohydrates_g;
    private Double fiber_g;

    private Double calcium_mg;
    private Double iron_mg;
    private Double magnesium_mg;
    private Double potassium_mg;
    private Double zinc_mg;
    private Double phosphorus_mg;

    private Map<String, Double> vitamins = new HashMap<>();

    public Nutrition() {}

    public Double getCalories() { return calories; }
    public void setCalories(Double calories) { this.calories = calories; }

    public Double getProteins_g() { return proteins_g; }
    public void setProteins_g(Double proteins_g) { this.proteins_g = proteins_g; }

    public Double getFats_g() { return fats_g; }
    public void setFats_g(Double fats_g) { this.fats_g = fats_g; }

    public Double getCarbohydrates_g() { return carbohydrates_g; }
    public void setCarbohydrates_g(Double carbohydrates_g) { this.carbohydrates_g = carbohydrates_g; }

    public Double getFiber_g() { return fiber_g; }
    public void setFiber_g(Double fiber_g) { this.fiber_g = fiber_g; }

    public Double getCalcium_mg() { return calcium_mg; }
    public void setCalcium_mg(Double calcium_mg) { this.calcium_mg = calcium_mg; }

    public Double getIron_mg() { return iron_mg; }
    public void setIron_mg(Double iron_mg) { this.iron_mg = iron_mg; }

    public Double getMagnesium_mg() { return magnesium_mg; }
    public void setMagnesium_mg(Double magnesium_mg) { this.magnesium_mg = magnesium_mg; }

    public Double getPotassium_mg() { return potassium_mg; }
    public void setPotassium_mg(Double potassium_mg) { this.potassium_mg = potassium_mg; }

    public Double getZinc_mg() { return zinc_mg; }
    public void setZinc_mg(Double zinc_mg) { this.zinc_mg = zinc_mg; }

    public Double getPhosphorus_mg() { return phosphorus_mg; }
    public void setPhosphorus_mg(Double phosphorus_mg) { this.phosphorus_mg = phosphorus_mg; }

    public Map<String, Double> getVitamins() {
        return Collections.unmodifiableMap(vitamins);
    }
    public void setVitamins(Map<String, Double> vitamins) {
        this.vitamins = vitamins == null ? new HashMap<>() : new HashMap<>(vitamins);
    }
    public void putVitamin(String key, Double value) {
        if (key != null && value != null) this.vitamins.put(key, value);
    }

    public Nutrition plus(Nutrition other) {
        if (other == null) return this;

        Nutrition r = new Nutrition();
        r.calories = safeAdd(this.calories, other.calories);
        r.proteins_g = safeAdd(this.proteins_g, other.proteins_g);
        r.fats_g = safeAdd(this.fats_g, other.fats_g);
        r.carbohydrates_g = safeAdd(this.carbohydrates_g, other.carbohydrates_g);
        r.fiber_g = safeAdd(this.fiber_g, other.fiber_g);

        r.calcium_mg = safeAdd(this.calcium_mg, other.calcium_mg);
        r.iron_mg = safeAdd(this.iron_mg, other.iron_mg);
        r.magnesium_mg = safeAdd(this.magnesium_mg, other.magnesium_mg);
        r.potassium_mg = safeAdd(this.potassium_mg, other.potassium_mg);
        r.zinc_mg = safeAdd(this.zinc_mg, other.zinc_mg);
        r.phosphorus_mg = safeAdd(this.phosphorus_mg, other.phosphorus_mg);

        Map<String, Double> merged = new HashMap<>(this.vitamins);
        other.vitamins.forEach((k, v) -> merged.merge(k, v, (a, b) -> safeAdd(a, b)));
        r.vitamins = merged;

        return r;
    }

    private static Double safeAdd(Double a, Double b) {
        if (a == null) return b;
        if (b == null) return a;
        return java.math.BigDecimal.valueOf(a)
            .add(java.math.BigDecimal.valueOf(b))
            .doubleValue();
    }

    public Nutrition scale(double factor) {
        Nutrition r = new Nutrition();
        r.setCalories(safeMultiply(getCalories(), factor));
        r.setProteins_g(safeMultiply(getProteins_g(), factor));
        r.setFats_g(safeMultiply(getFats_g(), factor));
        r.setCarbohydrates_g(safeMultiply(getCarbohydrates_g(), factor));
        r.setFiber_g(safeMultiply(getFiber_g(), factor));

        r.setCalcium_mg(safeMultiply(getCalcium_mg(), factor));
        r.setIron_mg(safeMultiply(getIron_mg(), factor));
        r.setMagnesium_mg(safeMultiply(getMagnesium_mg(), factor));
        r.setPotassium_mg(safeMultiply(getPotassium_mg(), factor));
        r.setZinc_mg(safeMultiply(getZinc_mg(), factor));
        r.setPhosphorus_mg(safeMultiply(getPhosphorus_mg(), factor));

        Map<String, Double> scaledVitamins = new HashMap<>();
        getVitamins().forEach((k, v) -> {
            Double s = safeMultiply(v, factor);
            if (s != null) scaledVitamins.put(k, s);
        });
        r.setVitamins(scaledVitamins);

        return r;
    }

    private static Double safeMultiply(Double a, double factor) {
        if (a == null) return null;
        return BigDecimal.valueOf(a)
            .multiply(BigDecimal.valueOf(factor))
            .doubleValue();
    }
}