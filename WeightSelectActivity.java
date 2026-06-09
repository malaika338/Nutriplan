package com.example.nutriplan;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class WeightSelectActivity extends AppCompatActivity {

    private boolean isKgSelected = true;

    // Starting configurations (Base settings)
    private double baseWeight = 40.0;
    private SeekBar weightSeekBar;
    private TextView tvWeightDisplay, tvLastWeightVal, tvBmiNumber, tvBmiStatus, tvStatusBadge;
    private TextView tabLbs, tabKg;
    private TextView scaleNum1, scaleNum2, scaleNum3, scaleNum4, scaleNum5;
    private List<View> colorBars;

    // MISTAKE 1 FIXED: Button ko yahan declare kar diya hai
    private Button btnContinueWeight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weight_select);

        // Views Initialization
        weightSeekBar = findViewById(R.id.weight_seekbar);
        tvWeightDisplay = findViewById(R.id.tv_weight_display);
        tvLastWeightVal = findViewById(R.id.tv_last_weight_val);
        tvBmiNumber = findViewById(R.id.tv_bmi_number);
        tvBmiStatus = findViewById(R.id.tv_bmi_status);
        tvStatusBadge = findViewById(R.id.tv_status_badge);

        // Button initialization code link kiya
        btnContinueWeight = findViewById(R.id.btn_continue_weight); // XML wali ID confirm kar lein

        tabLbs = findViewById(R.id.tab_lbs);
        tabKg = findViewById(R.id.tab_kg);

        scaleNum1 = findViewById(R.id.scale_num1);
        scaleNum2 = findViewById(R.id.scale_num2);
        scaleNum3 = findViewById(R.id.scale_num3);
        scaleNum4 = findViewById(R.id.scale_num4);
        scaleNum5 = findViewById(R.id.scale_num5);

        colorBars = new ArrayList<>();
        colorBars.add(findViewById(R.id.bar1));
        colorBars.add(findViewById(R.id.bar2));
        colorBars.add(findViewById(R.id.bar3));
        colorBars.add(findViewById(R.id.bar4));
        colorBars.add(findViewById(R.id.bar5));
        colorBars.add(findViewById(R.id.bar6));

        // --- LBS TAB CLICK LISTENER ---
        tabLbs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isKgSelected) {
                    isKgSelected = false;
                    tabLbs.setBackgroundColor(Color.parseColor("#22C55E"));
                    tabLbs.setTextColor(Color.parseColor("#FFFFFF"));
                    tabKg.setBackground(null);
                    tabKg.setTextColor(Color.parseColor("#64748B"));

                    baseWeight = 90.0;
                    weightSeekBar.setMax(260);
                    scaleNum1.setText("90");
                    scaleNum2.setText("155");
                    scaleNum3.setText("220");
                    scaleNum4.setText("285");
                    scaleNum5.setText("350+");

                    weightSeekBar.setProgress(0);
                    updateWeightUI(0);
                }
            }
        });

        // --- KG TAB CLICK LISTENER ---
        tabKg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isKgSelected) {
                    isKgSelected = true;
                    tabKg.setBackgroundColor(Color.parseColor("#22C55E"));
                    tabKg.setTextColor(Color.parseColor("#FFFFFF"));
                    tabLbs.setBackground(null);
                    tabLbs.setTextColor(Color.parseColor("#64748B"));

                    baseWeight = 40.0;
                    weightSeekBar.setMax(120);
                    scaleNum1.setText("40");
                    scaleNum2.setText("70");
                    scaleNum3.setText("100");
                    scaleNum4.setText("130");
                    scaleNum5.setText("160+");

                    weightSeekBar.setProgress(0);
                    updateWeightUI(0);
                }
            }
        });

        // --- SEEKBAR ACTION TRACKER ---
        weightSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateWeightUI(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // --- CONTINUE BUTTON CLICK LISTENER ---
        btnContinueWeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                android.content.SharedPreferences sharedPreferences = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                android.content.SharedPreferences.Editor editor = sharedPreferences.edit();

                // MISTAKE 2 FIXED: Ab display par se LIVE weight text uthakar save karega!
                String liveWeightSelected = tvWeightDisplay.getText().toString();

                editor.putString("weight", liveWeightSelected);
                editor.putString("weight_goal", liveWeightSelected); // Isko aap target screen ke mutabik badal sakti hain
                editor.apply();

                Intent intent = new Intent(WeightSelectActivity.this, WorkoutSelectActivity.class);
                startActivity(intent);
            }
        });

        // App open hote hi default setup
        weightSeekBar.setProgress(0);
        updateWeightUI(0);
    }

    // Real-time UI text update aur calculation function
    private void updateWeightUI(int progress) {
        double currentWeight = baseWeight + progress;
        String unit = isKgSelected ? "Kg" : "Lbs";

        tvWeightDisplay.setText(String.format(Locale.US, "%.1f %s", currentWeight, unit));
        tvLastWeightVal.setText(String.format(Locale.US, "%.1f %s", currentWeight, unit));

        double heightInMeters = 1.65;
        double bmi;
        if (isKgSelected) {
            bmi = currentWeight / (heightInMeters * heightInMeters);
        } else {
            bmi = (currentWeight * 0.453592) / (heightInMeters * heightInMeters);
        }
        tvBmiNumber.setText(String.format(Locale.US, "%.1f", bmi));

        for (View bar : colorBars) {
            if (bar != null) bar.setAlpha(0.3f);
        }

        if (bmi < 16.0) {
            tvBmiStatus.setText("Your BMI shows you are severe underweight");
            tvStatusBadge.setText("Severe Underweight");
            tvStatusBadge.setTextColor(Color.parseColor("#7C3AED"));
            tvStatusBadge.setBackgroundColor(Color.parseColor("#F3E8FF"));
            if (colorBars.get(0) != null) colorBars.get(0).setAlpha(1.0f);
        }
        else if (bmi >= 16.0 && bmi < 18.5) {
            tvBmiStatus.setText("Your BMI shows you are underweight");
            tvStatusBadge.setText("Underweight");
            tvStatusBadge.setTextColor(Color.parseColor("#2563EB"));
            tvStatusBadge.setBackgroundColor(Color.parseColor("#DBEAFE"));
            if (colorBars.get(1) != null) colorBars.get(1).setAlpha(1.0f);
        }
        else if (bmi >= 18.5 && bmi < 25.0) {
            tvBmiStatus.setText("Your BMI shows you are normal");
            tvStatusBadge.setText("Normal weight");
            tvStatusBadge.setTextColor(Color.parseColor("#059669"));
            tvStatusBadge.setBackgroundColor(Color.parseColor("#D1FAE5"));
            if (colorBars.get(2) != null) colorBars.get(2).setAlpha(1.0f);
        }
        else if (bmi >= 25.0 && bmi < 30.0) {
            tvBmiStatus.setText("Your BMI shows you are overweight");
            tvStatusBadge.setText("Overweight");
            tvStatusBadge.setTextColor(Color.parseColor("#D97706"));
            tvStatusBadge.setBackgroundColor(Color.parseColor("#FEF3C7"));
            if (colorBars.get(3) != null) colorBars.get(3).setAlpha(1.0f);
        }
        else if (bmi >= 30.0 && bmi < 35.0) {
            tvBmiStatus.setText("Your BMI shows you are obese");
            tvStatusBadge.setText("Obese");
            tvStatusBadge.setTextColor(Color.parseColor("#EA580C"));
            tvStatusBadge.setBackgroundColor(Color.parseColor("#FFEDD5"));
            if (colorBars.get(4) != null) colorBars.get(4).setAlpha(1.0f);
        }
        else {
            tvBmiStatus.setText("Your BMI shows you are extremely obese");
            tvStatusBadge.setText("Extremely Obese");
            tvStatusBadge.setTextColor(Color.parseColor("#DC2626"));
            tvStatusBadge.setBackgroundColor(Color.parseColor("#FEE2E2"));
            if (colorBars.get(5) != null) colorBars.get(5).setAlpha(1.0f);
        }
    }
}