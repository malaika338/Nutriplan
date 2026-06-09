package com.example.nutriplan;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class DinnerDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dinner_details);

        // RecyclerView ko link kiya
        RecyclerView recyclerView = findViewById(R.id.recyclerViewDetails);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Data list banayi
        List<Meal> mealList = new ArrayList<>();
        mealList.add(new Meal("Dinner", "Grilled Chicken Pieces", "120 kcal", R.drawable.img_dinner1_jpg));
        mealList.add(new Meal("Dinner", "Soup, Bread", "90 kcal", R.drawable.img_dinner_jpg));
        mealList.add(new Meal("Dinner", "Broccoli, Chicken", "100 kcal", R.drawable.img_dinner2_jpg));
        mealList.add(new Meal("Dinner", "Spaghetti, Keema", "50 kcal", R.drawable.img_dinner4_jpg));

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
            editor.putString("SAVED_DINNER_NAME", meal.getName());
            editor.putString("SAVED_DINNER_DETAILS", meal.getDetails());
            editor.putString("SAVED_DINNER_KCAL", meal.getKcal());
            editor.putInt("SAVED_DINNER_IMAGE", meal.getImageRes());

            editor.apply();

            Toast.makeText(DinnerDetailsActivity.this, meal.getName() + " saved! Total: " + newTotalCalories, Toast.LENGTH_SHORT).show();
            finish(); // Activity band ho jayegi
        }, false, "DinnerDetailsActivity");
        recyclerView.setAdapter(adapter);
    }
}