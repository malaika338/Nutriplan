package com.example.nutriplan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class DietPlanActivity extends AppCompatActivity {

    // Variables
    View menuHome, menuDiet, menuProfile;
    private TextView tvDate;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diet_plan);

        // --- DATE LOGIC ---
        tvDate = findViewById(R.id.tv_date);
        TextView btnPrev = findViewById(R.id.btn_prev);
        TextView btnNext = findViewById(R.id.btn_next);

        calendar = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        updateDateText();

        btnPrev.setText("<");
        btnPrev.setOnClickListener(v -> {
            calendar.add(Calendar.DATE, -1);
            updateDateText();
        });

        btnNext.setText(">");
        btnNext.setOnClickListener(v -> {
            calendar.add(Calendar.DATE, 1);
            updateDateText();
        });
        // --- END DATE LOGIC ---

        // --- NAVIGATION LOGIC ---
        View navLayout = findViewById(R.id.bottom_navigation);
        if (navLayout != null) {
            menuHome = navLayout.findViewById(R.id.menu_home);
            menuDiet = navLayout.findViewById(R.id.menu_diet);
            menuProfile = navLayout.findViewById(R.id.menu_profile);
            View menuHistory = navLayout.findViewById(R.id.menu_history);

            menuHome.setOnClickListener(v -> {
                startActivity(new Intent(DietPlanActivity.this, MainActivity3.class));
                finish();
            });

            menuHistory.setOnClickListener(v -> {
                startActivity(new Intent(DietPlanActivity.this, HistoryActivity.class));
            });

            menuProfile.setOnClickListener(v -> {
                startActivity(new Intent(DietPlanActivity.this, AccountActivity.class));
                finish();
            });
        }

        // --- RECYCLERVIEW LOGIC ---
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<Meal> mealList = new ArrayList<>();
        mealList.add(new Meal("Breakfast", "Oats, Banana, Milk", "320 kcal", R.drawable.img_breakfast_jpg));
        mealList.add(new Meal("Lunch", "Rice, Chicken, Salad", "520 kcal", R.drawable.img_lunch_jpg));
        mealList.add(new Meal("Dinner", "Soup, Bread", "280 kcal", R.drawable.img_dinner_jpg));
        mealList.add(new Meal("Snacks", "Almonds, Apple", "80 kcal", R.drawable.img_snacks_jpg));

        DietPlanAdapter adapter = new DietPlanAdapter(mealList, meal -> {
            if (meal.getName().equals("Breakfast")) {
                startActivity(new Intent(DietPlanActivity.this, BreakfastDetailsActivity.class));
            }
            else if (meal.getName().equals("Lunch")) {
                startActivity(new Intent(DietPlanActivity.this, LunchDetailsActivity.class));
            }
            else if (meal.getName().equals("Dinner")) {
                startActivity(new Intent(DietPlanActivity.this, DinnerDetailsActivity.class));
            }
            else if (meal.getName().equals("Snacks")) {
                startActivity(new Intent(DietPlanActivity.this, SnacksDetailsActivity.class));
            }
        }, true, " ");
        recyclerView.setAdapter(adapter);
        // 1. TextView ko find karein (Import yaad se karna: android.widget.TextView)
        TextView btnOpenReminder = findViewById(R.id.tv_header_reminder);

// 2. Click listener set karein
        btnOpenReminder.setOnClickListener(v -> {
            Intent intent = new Intent(DietPlanActivity.this, ReminderActivity.class);
            startActivity(intent);
        });
    }

    private void updateDateText() {
        tvDate.setText(dateFormat.format(calendar.getTime()));
    }
}