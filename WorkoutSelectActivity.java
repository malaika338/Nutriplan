package com.example.nutriplan; // APNA BALA PACKAGE NAME RAKHIYEGA AGAR ALAG HAI TOH

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WorkoutSelectActivity extends AppCompatActivity {

    private LinearLayout cardLight, cardMedium, cardHeavy;
    private TextView tvLightTitle, tvLightDesc, tvMediumTitle, tvMediumDesc, tvHeavyTitle, tvHeavyDesc;
    private ImageView ivLightIcon, ivMediumIcon, ivHeavyIcon;
    private TextView tvBmrValue, tvMultiplierValue, tvTdeeValue;

    private double userBmr = 1538.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_select);

        // Layout Views Mapping Setup
        cardLight = findViewById(R.id.card_option_light);
        cardMedium = findViewById(R.id.card_option_medium);
        cardHeavy = findViewById(R.id.card_option_heavy);

        tvLightTitle = findViewById(R.id.tv_light_title);
        tvLightDesc = findViewById(R.id.tv_light_desc);
        tvMediumTitle = findViewById(R.id.tv_medium_title);
        tvMediumDesc = findViewById(R.id.tv_medium_desc);
        tvHeavyTitle = findViewById(R.id.tv_heavy_title);
        tvHeavyDesc = findViewById(R.id.tv_heavy_desc);

        ivLightIcon = findViewById(R.id.iv_light_icon);
        ivMediumIcon = findViewById(R.id.iv_medium_icon);
        ivHeavyIcon = findViewById(R.id.iv_heavy_icon);

        tvBmrValue = findViewById(R.id.tv_bmr_value);
        tvMultiplierValue = findViewById(R.id.tv_multiplier_value);
        tvTdeeValue = findViewById(R.id.tv_tdee_value);

        Button btnContinue = findViewById(R.id.btn_continue_workout);

        // Click Management Trigger listeners
        cardLight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateSelectionUI(1);
            }
        });

        cardMedium.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateSelectionUI(2);
            }
        });

        cardHeavy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateSelectionUI(3);
            }
        });

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. SharedPreferences ko sahi tarike se call karna (S aur P Capital)
                android.content.SharedPreferences sharedPref = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                android.content.SharedPreferences.Editor editor = sharedPref.edit();

                // 2. Is page ka selected workout value save karein (Example: Agar aapke variable ka naam selectedWorkout hai)
                // Agar aapke variable ka naam alag hai, toh "selectedWorkout" ki jagah wo naam likhein.
                editor.putString("workout", "Gym Workout");
                editor.apply(); // Data permanently save karne ke liye

                // 3. Perfect Intent to move to PlanLoadingActivity
                Intent intent = new Intent(WorkoutSelectActivity.this, GoalSelectActivity.class);
                startActivity(intent);
            }
        });

        // Initial launch screen configuration (Option 1 selected by default)
        updateSelectionUI(1);
    }

    private void updateSelectionUI(int selectedOption) {
        // Clear background borders to neutral unselected modes
        cardLight.setBackgroundResource(R.drawable.bg_workout_card_normal);
        cardMedium.setBackgroundResource(R.drawable.bg_workout_card_normal);
        cardHeavy.setBackgroundResource(R.drawable.bg_workout_card_normal);

        tvLightTitle.setTextColor(Color.parseColor("#1E293B"));
        tvLightDesc.setTextColor(Color.parseColor("#64748B"));
        tvMediumTitle.setTextColor(Color.parseColor("#1E293B"));
        tvMediumDesc.setTextColor(Color.parseColor("#64748B"));
        tvHeavyTitle.setTextColor(Color.parseColor("#1E293B"));
        tvHeavyDesc.setTextColor(Color.parseColor("#64748B"));

        ivLightIcon.setColorFilter(Color.parseColor("#64748B"));
        ivMediumIcon.setColorFilter(Color.parseColor("#64748B"));
        ivHeavyIcon.setColorFilter(Color.parseColor("#64748B"));

        ivLightIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0F000000")));
        ivMediumIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0F000000")));
        ivHeavyIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0F000000")));

        double multiplier = 1.2;

        // Custom Highlight operations based on card click triggers
        if (selectedOption == 1) {
            multiplier = 1.2;
            cardLight.setBackgroundResource(R.drawable.bg_workout_card_selected);
            tvLightTitle.setTextColor(Color.WHITE);
            tvLightDesc.setTextColor(Color.parseColor("#E2E8F0"));
            ivLightIcon.setColorFilter(Color.WHITE);
            ivLightIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        } else if (selectedOption == 2) {
            multiplier = 1.375;
            cardMedium.setBackgroundResource(R.drawable.bg_workout_card_selected);
            tvMediumTitle.setTextColor(Color.WHITE);
            tvMediumDesc.setTextColor(Color.parseColor("#E2E8F0"));
            ivMediumIcon.setColorFilter(Color.WHITE);
            ivMediumIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        } else if (selectedOption == 3) {
            multiplier = 1.55;
            cardHeavy.setBackgroundResource(R.drawable.bg_workout_card_selected);
            tvHeavyTitle.setTextColor(Color.WHITE);
            tvHeavyDesc.setTextColor(Color.parseColor("#E2E8F0"));
            ivHeavyIcon.setColorFilter(Color.WHITE);
            ivHeavyIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        }

        // Live math evaluation and summary numbers print
        int finalTdee = (int) (userBmr * multiplier);

        tvBmrValue.setText((int)userBmr + " cals");
        tvMultiplierValue.setText(multiplier + " cals");
        tvTdeeValue.setText(finalTdee + " cals");
    }
}