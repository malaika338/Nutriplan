package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HeightSelectActivity extends AppCompatActivity {

    private TextView tvHeightValue, tvHeightUnit, tabInch, tabCm;
    private NumberPicker heightPicker;
    private boolean isInchSelected = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_height_select);

        // UI Linking
        tvHeightValue = findViewById(R.id.tv_height_value);
        tvHeightUnit = findViewById(R.id.tv_height_unit);
        tabInch = findViewById(R.id.tab_inch);
        tabCm = findViewById(R.id.tab_cm);
        heightPicker = findViewById(R.id.height_picker);
        Button btnContinueHeight = findViewById(R.id.btn_continue_height);

        // App khulte hi starting default value text set ho jaye
        tvHeightValue.setText("63");
        tvHeightUnit.setText("inch");

        // --- CONTINUE BUTTON CLICK LISTENER (SharedPreferences Added Here) ---
        btnContinueHeight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. SharedPreferences ka locker open kiya
                SharedPreferences sharedPreferences = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                // 2. Live values ko aapas mein jod kar text banaya (e.g., "63 inch" ya "160 cm")
                String finalHeightStr = tvHeightValue.getText().toString() + " " + tvHeightUnit.getText().toString();

                // 3. "height" key ke sath data save kar diya
                editor.putString("height", finalHeightStr);
                editor.apply();

                // Height page se Weight page par jaane ke liye Intent
                Intent intent = new Intent(HeightSelectActivity.this, WeightSelectActivity.class);
                startActivity(intent);
            }
        });

        // NumberPicker Setup
        heightPicker.setMinValue(30);
        heightPicker.setMaxValue(90);
        heightPicker.setValue(63);
        heightPicker.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);

        // Text Color fix for NumberPicker
        heightPicker.post(() -> setNumberPickerTextColor(heightPicker, Color.BLACK));

        heightPicker.setOnValueChangedListener((picker, oldVal, newVal) -> {
            tvHeightValue.setText(String.valueOf(newVal));
            setNumberPickerTextColor(heightPicker, Color.BLACK);
        });

        // Toggle Logic
        tabInch.setOnClickListener(v -> {
            isInchSelected = true;
            tabInch.setBackgroundColor(Color.parseColor("#22C55E"));
            tabInch.setTextColor(Color.WHITE);
            tabCm.setBackgroundColor(Color.TRANSPARENT);
            tabCm.setTextColor(Color.BLACK);
            tvHeightUnit.setText("inch");
            heightPicker.setMinValue(30);
            heightPicker.setMaxValue(90);
            heightPicker.setValue(63);

            // Value switch hote hi text update ho jaye
            tvHeightValue.setText("63");
        });

        tabCm.setOnClickListener(v -> {
            isInchSelected = false;
            tabCm.setBackgroundColor(Color.parseColor("#22C55E"));
            tabCm.setTextColor(Color.WHITE);
            tabInch.setBackgroundColor(Color.TRANSPARENT);
            tabInch.setTextColor(Color.BLACK);
            tvHeightUnit.setText("cm");
            heightPicker.setMinValue(80);
            heightPicker.setMaxValue(230);
            heightPicker.setValue(160);

            // Value switch hote hi text update ho jaye
            tvHeightValue.setText("160");
        });
    }

    private void setNumberPickerTextColor(NumberPicker numberPicker, int color) {
        for (int i = 0; i < numberPicker.getChildCount(); i++) {
            View child = numberPicker.getChildAt(i);
            if (child instanceof EditText) {
                ((EditText) child).setTextColor(color);
            }
        }
    }
}