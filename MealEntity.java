package com.example.nutriplan;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "history_table")
public class MealEntity {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String calories;
    public String date;

    public MealEntity(String name, String calories, String date) {
        this.name = name;
        this.calories = calories;
        this.date = date;
    }
}