package com.example.nutriplan;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BreakfastDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breakfast_details);

        // RecyclerView ko link kiya
        RecyclerView recyclerView = findViewById(R.id.recyclerViewDetails);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Data list banayi
        List<Meal> mealList = new ArrayList<>();
        mealList.add(new Meal("Breakfast", "Coffee, Egg", "100 kcal", R.drawable.img_coffee_jpg));
        mealList.add(new Meal("Breakfast", "Omlate, Mixveg", "70 kcal", R.drawable.img_breakfast2_jpg));
        mealList.add(new Meal("Breakfast", "Brown Bread, Banana", "90 kcal", R.drawable.img_breakfast4_jpg));
        mealList.add(new Meal("Breakfast", "Bread, Fried egg, Tomato", "110 kcal", R.drawable.img_breakfast7_jpg));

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
            editor.putString("SAVED_BREAKFAST_NAME", meal.getName());
            editor.putString("SAVED_BREAKFAST_DETAILS", meal.getDetails());
            editor.putString("SAVED_BREAKFAST_KCAL", meal.getKcal());
            editor.putInt("SAVED_BREAKFAST_IMAGE", meal.getImageRes());

            editor.apply();

            Toast.makeText(BreakfastDetailsActivity.this, meal.getName() + " saved! Total: " + newTotalCalories, Toast.LENGTH_SHORT).show();
            finish(); // Activity band ho jayegi
        }, false, "BreakfastDetailsActivity");
        recyclerView.setAdapter(adapter);
    }
}