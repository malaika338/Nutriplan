package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences; // Import add kiya gaya hai
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GenderSelectActivity extends AppCompatActivity {

    private TextView btnFemale, btnMale;
    private String selectedGender = "Female"; // Default selection matches UI

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gender_select);

        btnFemale = findViewById(R.id.btn_female);
        btnMale = findViewById(R.id.btn_male);
        Button btnContinue = findViewById(R.id.btn_continue_gender);

        btnFemale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedGender = "Female";
                btnFemale.setBackgroundResource(R.drawable.bg_page_indicator_active);
                btnFemale.setTextColor(getIntentColor(0xFFFFFFFF));

                btnMale.setBackgroundResource(R.drawable.bg_page_indicator_inactive);
                btnMale.setTextColor(getIntentColor(0xFF0F172A));
            }
        });

        btnMale.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedGender = "Male";
                btnMale.setBackgroundResource(R.drawable.bg_page_indicator_active);
                btnMale.setTextColor(getIntentColor(0xFFFFFFFF));

                btnFemale.setBackgroundResource(R.drawable.bg_page_indicator_inactive);
                btnFemale.setTextColor(getIntentColor(0xFF0F172A));
            }
        });

        // --- CONTINUE BUTTON CLICK LISTENER (SharedPreferences Added Here) ---
        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 1. Toast message
                Toast.makeText(GenderSelectActivity.this, "Selected: " + selectedGender, Toast.LENGTH_SHORT).show();

                // 2. SharedPreferences ka locker open kiya aur data save kiya
                SharedPreferences sharedPreferences = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();

                // "gender" key ke sath user ka select kiya hua gender save hoga
                editor.putString("gender", selectedGender);
                editor.apply(); // Data save ho gaya

                // 3. HeightSelectActivity ko open karne ke liye Intent
                Intent intent = new Intent(GenderSelectActivity.this, HeightSelectActivity.class);
                startActivity(intent);
            }
        });
    }

    private int getIntentColor(int color) {
        return color;
    }
}