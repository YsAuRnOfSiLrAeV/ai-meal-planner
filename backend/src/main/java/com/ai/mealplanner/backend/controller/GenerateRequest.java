package com.ai.mealplanner.backend.controller;

import com.ai.mealplanner.backend.model.Aim;
import com.ai.mealplanner.backend.model.Gender;
import com.ai.mealplanner.backend.model.PreparationStyle;

public class GenerateRequest {
    private Gender gender;
    private Double bodyMass;
    private Double leanBodyMass;
    private String allergies;
    private Aim aim;
    private PreparationStyle preparationStyle;

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public Double getBodyMass() { return bodyMass; }
    public void setBodyMass(Double bodyMass) { this.bodyMass = bodyMass; }

    public Double getLeanBodyMass() { return leanBodyMass; }
    public void setLeanBodyMass(Double leanBodyMass) { this.leanBodyMass = leanBodyMass; }

    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }

    public Aim getAim() { return aim; }
    public void setAim(Aim aim) { this.aim = aim; }

    public PreparationStyle getPreparationStyle() { return preparationStyle; }
    public void setPreparationStyle(PreparationStyle preparationStyle) { this.preparationStyle = preparationStyle; }
}


