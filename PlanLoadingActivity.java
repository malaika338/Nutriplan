package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PlanLoadingActivity extends AppCompatActivity {

    private TextView tvGender, tvAge, tvHeight, tvWeight, tvGoal, tvPercentage;
    private ImageView ivStatusGender, ivStatusAge, ivStatusHeight, ivStatusWeight, ivStatusGoal;
    private ProgressBar progressBar;
    private int progressStatus = 0;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plan_loading);

        // Binding Views
        tvGender = findViewById(R.id.tv_record_gender);
        tvAge = findViewById(R.id.tv_record_age);
        tvHeight = findViewById(R.id.tv_record_height);
        tvWeight = findViewById(R.id.tv_record_weight);
        tvGoal = findViewById(R.id.tv_record_goal);
        tvPercentage = findViewById(R.id.tv_progress_percentage);
        progressBar = findViewById(R.id.progress_bar_horizontal);

        ivStatusGender = findViewById(R.id.iv_status_gender);
        ivStatusAge = findViewById(R.id.iv_status_age);
        ivStatusHeight = findViewById(R.id.iv_status_height);
        ivStatusWeight = findViewById(R.id.iv_status_weight);
        ivStatusGoal = findViewById(R.id.iv_status_goal);

        // Load Data
        SharedPreferences sharedPreferences = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        String savedGender = sharedPreferences.getString("gender", "Female");
        String savedAge = sharedPreferences.getString("age", "17");
        String savedHeight = sharedPreferences.getString("height", "63 inch");
        String savedWeight = sharedPreferences.getString("weight", "58 Kg");
        String savedGoal = sharedPreferences.getString("workout", "Gym Workout");

        // Set UI Text
        if (tvGender != null) tvGender.setText("Gender: " + savedGender);
        if (tvAge != null) tvAge.setText("Age: " + savedAge + " Years");
        if (tvHeight != null) tvHeight.setText("Height: " + savedHeight);
        if (tvWeight != null) tvWeight.setText("Weight: " + savedWeight);
        if (tvGoal != null) tvGoal.setText("Workout: " + savedGoal);

        // Set Status Green Ticks
        int greenColor = android.graphics.Color.parseColor("#22C55E");
        setTick(ivStatusGender, greenColor);
        setTick(ivStatusAge, greenColor);
        setTick(ivStatusHeight, greenColor);
        setTick(ivStatusWeight, greenColor);
        setTick(ivStatusGoal, greenColor);

        // Progress Animation
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (progressStatus < 100) {
                    progressStatus += 1;
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            if (progressBar != null) progressBar.setProgress(progressStatus);
                            if (tvPercentage != null) tvPercentage.setText(progressStatus + "%");
                        }
                    });
                    try {
                        Thread.sleep(35);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // 100% hone par MainActivity3 kholne ka code
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Intent intent = new Intent(PlanLoadingActivity.this, MainActivity3.class);
                        startActivity(intent);
                        finish();
                    }
                });
            }
        }).start();
        // --- REGISTRATION SESSION SAVE ---
        SharedPreferences sp = getSharedPreferences("UserSession", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        editor.putBoolean("isRegistrationComplete", true);
        editor.apply();
    }

    private void setTick(ImageView imageView, int color) {
        if (imageView != null) {
            imageView.setImageResource(android.R.drawable.checkbox_on_background);
            imageView.setColorFilter(color);
        }
    }
}