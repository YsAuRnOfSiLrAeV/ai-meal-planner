package com.ai.mealplanner.backend.model;

import java.util.List;

public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private Double bodyMass;
    private Double leanBodyMass;
    private List<String> alergies;
    private Gender gender;
    private Aim aim;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Double getBodyMass() { return bodyMass; }
    public void setBodyMass(Double bodyMass) { this.bodyMass = bodyMass; }

    public Double getLeanBodyMass() { return leanBodyMass; }
    public void setLeanBodyMass(Double leanBodyMass) { this.leanBodyMass = leanBodyMass; }

    public List<String> getAlergies() { return alergies; }
    public void setAlergies(List<String> alergies) { this.alergies = alergies; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public Aim getAim() { return aim; }
    public void setAim(Aim aim) { this.aim = aim; }
}
