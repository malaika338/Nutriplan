package com.example.nutriplan;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LunchDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lunch_details);

        // RecyclerView ko link kiya
        RecyclerView recyclerView = findViewById(R.id.recyclerViewDetails);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Data list banayi
        List<Meal> mealList = new ArrayList<>();
        mealList.add(new Meal("Lunch", "Vegetables, Grilled Chicken", "700 kcal", R.drawable.img_lunch1_jpg));
        mealList.add(new Meal("Lunch", "Grilled Fries", "50 kcal", R.drawable.img_lunch6_jpg));
        mealList.add(new Meal("Lunch", "Vegetables, Fruit Salad", "80 kcal", R.drawable.img_lunch2_jpg));
        mealList.add(new Meal("Lunch", "Boiled Egg, Potato", "60 kcal", R.drawable.img_lunch7_jpg));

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
            editor.putInt("saved_calories", newTotalCalories); // Ye line zaroori thi!
            editor.putString("SAVED_LUNCH_NAME", meal.getName());
            editor.putString("SAVED_LUNCH_DETAILS", meal.getDetails());
            editor.putString("SAVED_LUNCH_KCAL", meal.getKcal());
            editor.putInt("SAVED_LUNCH_IMAGE", meal.getImageRes());

            editor.apply();

            Toast.makeText(LunchDetailsActivity.this, meal.getName() + " saved! Total: " + newTotalCalories, Toast.LENGTH_SHORT).show();
            finish(); // Activity band ho jayegi
        }, false, "LunchDetailsActivity");
        recyclerView.setAdapter(adapter);
    }
}