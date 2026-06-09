package com.example.nutriplan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.Room;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView rvHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        // --- 1. Navigation Bar Setup ---
        View navLayout = findViewById(R.id.bottom_navigation);

        if (navLayout != null) {
            // Menu items find karein
            View menuHome = navLayout.findViewById(R.id.menu_home);
            View menuDiet = navLayout.findViewById(R.id.menu_diet);
            View menuHistory = navLayout.findViewById(R.id.menu_history);
            View menuProfile = navLayout.findViewById(R.id.menu_profile);

            // Click Listeners
            menuHome.setOnClickListener(v -> {
                Intent intent = new Intent(HistoryActivity.this, MainActivity3.class);
                startActivity(intent);
                finish(); // Current activity khatam karein
            });

            menuDiet.setOnClickListener(v -> {
                Intent intent = new Intent(HistoryActivity.this, DietPlanActivity.class);
                startActivity(intent);
                finish();
            });

            menuProfile.setOnClickListener(v -> {
                Intent intent = new Intent(HistoryActivity.this, AccountActivity.class);
                startActivity(intent);
                finish();
            });
        }

        rvHistory = findViewById(R.id.rv_history);
        rvHistory.setLayoutManager(new LinearLayoutManager(this));

        loadHistoryFromDatabase();
    }


        private void loadHistoryFromDatabase() {
            new Thread(() -> {
                AppDatabase db = androidx.room.Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "nutriplan-db").build();

                // Data fetch karein
                List<MealEntity> data = db.mealDao().getAllHistory();

                // UI update karein
                runOnUiThread(() -> {
                    // Ab ye 1 argument wala constructor match karega
                    HistoryAdapter adapter = new HistoryAdapter(data);
                    rvHistory.setAdapter(adapter);
                });
            }).start();
        }
}