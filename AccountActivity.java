package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.widget.ImageView;
public class AccountActivity extends AppCompatActivity {

    // 1. Declare ALL variables here (heightView aur goalView add kar diye hain)
    TextView nameView, genderView, ageView, weightView, heightView, goalView;
    LinearLayout resetBtn, signoutBtn;
    View menuHome, menuSearch, menuProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account);

        // Views ko connect karein
        nameView = findViewById(R.id.profile_name);
        genderView = findViewById(R.id.txt_gender);
        ageView = findViewById(R.id.txt_age);
        weightView = findViewById(R.id.txt_weight);
        heightView = findViewById(R.id.txt_height); // Ab error nahi aayega
        goalView = findViewById(R.id.txt_goal);     // Ab error nahi aayega
        resetBtn = findViewById(R.id.btn_reset);
        signoutBtn = findViewById(R.id.btn_singout);

        // Navigation Initialization
        View navLayout = findViewById(R.id.bottom_navigation);
        if (navLayout != null) {
            menuHome = navLayout.findViewById(R.id.menu_home);
            menuSearch = navLayout.findViewById(R.id.menu_diet);
            menuProfile = navLayout.findViewById(R.id.menu_profile);
            View menuHistory = navLayout.findViewById(R.id.menu_history);

            menuHome.setOnClickListener(v -> {
                startActivity(new Intent(AccountActivity.this, MainActivity3.class));
                finish();
            });
            menuHistory.setOnClickListener(v -> {
                startActivity(new Intent(AccountActivity.this, HistoryActivity.class));
            });
            menuSearch.setOnClickListener(v -> {
                startActivity(new Intent(AccountActivity.this, DietPlanActivity.class));
                finish();
            });
        }

        // Reset Button Logic
        resetBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(AccountActivity.this)
                    .setTitle("Reset All Data")
                    .setMessage("Are you sure you want to reset all your app data?")
                    .setPositiveButton("Reset", (dialog, which) -> clearDataAndRestart())
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        // Sign Out Button Logic
        signoutBtn.setOnClickListener(v -> {
            new AlertDialog.Builder(AccountActivity.this)
                    .setTitle("Sign Out")
                    .setMessage("Are you sure you want to sign out?")
                    .setPositiveButton("Sign Out", (dialog, which) -> clearDataAndRestart())
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .show();
        });

        loadUserData();
        // --- YAHAN ADD KAREIN (Profile Pic Load Logic) ---
        ImageView profilePic = findViewById(R.id.profile_image); // XML mein ID change kar lein
        SharedPreferences sp = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        String imageUriString = sp.getString("profile_pic_uri", null);

        if (imageUriString != null) {
            profilePic.setImageURI(Uri.parse(imageUriString));
        }
        // Share App
        findViewById(R.id.btn_share).setOnClickListener(v -> {
            Intent sendIntent = new Intent();
            sendIntent.setAction(Intent.ACTION_SEND);
            sendIntent.putExtra(Intent.EXTRA_TEXT, "NutriPlan app download karein!");
            sendIntent.setType("text/plain");
            startActivity(Intent.createChooser(sendIntent, "Share via"));
        });

// Facebook
        findViewById(R.id.btn_facebook).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.facebook.com/"));
            startActivity(intent);
        });

// Twitter
        findViewById(R.id.btn_twitter).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/"));
            startActivity(intent);
        });
        // History button ka ID check karein (jo XML mein rakha tha)
        LinearLayout btnHistory = findViewById(R.id.btn_view_history);

        btnHistory.setOnClickListener(v -> {
            Intent intent = new Intent(AccountActivity.this, HistoryActivity.class);
            startActivity(intent);
        });
    }


    private void clearDataAndRestart() {
        // Yaad rakhein: Har jaga "UserRegistrationData" hi use karna hai
        SharedPreferences sp = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        sp.edit().clear().apply();
        Intent intent = new Intent(AccountActivity.this, ProfileSetupActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }

    private void loadUserData() {
        SharedPreferences sp = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);

        String name = sp.getString("name", "Mili Khan");
        String age = sp.getString("age", "22");
        String weight = sp.getString("weight", "55");
        String height = sp.getString("height", "160 cm");
        String goal = sp.getString("workout", "Lose weight");

        nameView.setText(name);
        ageView.setText(age + " Years");
        weightView.setText(weight + " kg");
        heightView.setText(height);
        goalView.setText(goal);
    }
}