package com.example.nutriplan;

public class Meal {
    private String name, details, kcal;
    private int imageRes;

    public Meal(String name, String details, String kcal, int imageRes) {
        this.name = name;
        this.details = details;
        this.kcal = kcal;
        this.imageRes = imageRes;
    }
    // Getters
    public String getName() { return name; }
    public String getDetails() { return details; }
    public String getKcal() { return kcal; }
    public int getImageRes() { return imageRes; }
}
