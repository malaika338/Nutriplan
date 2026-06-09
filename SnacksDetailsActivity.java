package com.example.nutriplan;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class SnacksDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_snacks_details);

        // RecyclerView ko link kiya
        RecyclerView recyclerView = findViewById(R.id.recyclerViewDetails);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Data list banayi
        List<Meal> mealList = new ArrayList<>();
        mealList.add(new Meal("Snacks", "Fruits", "50 kcal", R.drawable.img_snacks1));
        mealList.add(new Meal("Snacks", "Russian Salad, Macaroni", "110 kcal", R.drawable.img_snacks3));
        mealList.add(new Meal("Snacks", "Pastry, Strawberry", "100 kcal", R.drawable.img_snacks2));
        mealList.add(new Meal("Snacks", "Almonds, Apple", "80 kcal", R.drawable.img_snacks_jpg));

        // Adapter set kiya
        DietPlanAdapter adapter = new DietPlanAdapter(mealList, meal -> {
            SharedPreferences prefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();

            // 1. Purani calories uthayein
            int oldTotalCalories = prefs.getInt("saved_calories", 0);

            // 2. Meal ki calories ko number mein convert karein
            String kcalString = meal.getKcal().replaceAll("[^0-9]", "");
            int mealCalories = Integer.parseInt(kcalString);

            // 3. Purani aur nayi calories ko jama (add) karein
            int newTotalCalories = oldTotalCalories + mealCalories;

            // 4. Sab kuch save karein
            editor.putInt("saved_calories", newTotalCalories);
            editor.putString("SAVED_SNACKS_NAME", meal.getName());
            editor.putString("SAVED_SNACKS_DETAILS", meal.getDetails());
            editor.putString("SAVED_SNACKS_KCAL", meal.getKcal());
            editor.putInt("SAVED_SNACKS_IMAGE", meal.getImageRes());

            editor.apply();

            Toast.makeText(SnacksDetailsActivity.this, meal.getName() + " saved! Total: " + newTotalCalories, Toast.LENGTH_SHORT).show();
            finish(); // Activity band ho jayegi
        }, false, "SnacksDetailsActivity");
        recyclerView.setAdapter(adapter);
    }
}