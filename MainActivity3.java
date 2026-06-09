package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.widget.ImageView;
import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.ai.client.generativeai.type.Content;
import com.google.common.util.concurrent.ListenableFuture;

public class MainActivity3 extends AppCompatActivity {

    private TextView tvWelcomeName, tvWaterCount, tvBmiScore, tvBmiStatus, tvCalories, tvRemaining, tvViewAll;
    private ProgressBar calorieProgress;
    private Button btnAddWater;
    private LinearLayout menuHome, menuSearch, menuProfile;

    private int waterGlasses = 0;
    private int totalCalories = 0;
    private final int DAILY_LIMIT = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        View navLayout = findViewById(R.id.bottom_navigation);
        if (navLayout != null) {
            menuHome = navLayout.findViewById(R.id.menu_home);
            menuSearch = navLayout.findViewById(R.id.menu_diet);
            menuProfile = navLayout.findViewById(R.id.menu_profile);
            View menuHistory = navLayout.findViewById(R.id.menu_history);

            menuHome.setOnClickListener(v -> {});
            menuSearch.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity3.this, DietPlanActivity.class));
            });
            menuHistory.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity3.this, HistoryActivity.class));
            });
            menuProfile.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity3.this, AccountActivity.class));
            });
        }

        tvWelcomeName = findViewById(R.id.tv_welcome_name);
        tvWaterCount = findViewById(R.id.tv_water_count);
        tvBmiScore = findViewById(R.id.tv_bmi_score);
        tvBmiStatus = findViewById(R.id.tv_bmi_status);
        tvCalories = findViewById(R.id.tv_calories_consumed);
        tvRemaining = findViewById(R.id.tv_remaining_calories);
        calorieProgress = findViewById(R.id.calorie_progress);
        btnAddWater = findViewById(R.id.btn_add_water);

        // --- View All Button Initialization ---
        tvViewAll = findViewById(R.id.tvViewAll);
        if (tvViewAll != null) {
            tvViewAll.setOnClickListener(v -> {
                Toast.makeText(this, "Generating your AI Diet Plan...", Toast.LENGTH_SHORT).show();
                generateAIDietPlan();
            });
        }

        SharedPreferences regPrefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        SharedPreferences prefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);

        String savedName = regPrefs.getString("name", "Mili");
        tvWelcomeName.setText("Hello, " + savedName + " 👋");

        totalCalories = prefs.getInt("saved_calories", 0);
        waterGlasses = prefs.getInt("saved_water", 0);

        String todayDate = java.text.SimpleDateFormat.getDateInstance().format(new java.util.Date());
        String lastSavedDate = prefs.getString("last_date", "");

        if (!todayDate.equals(lastSavedDate)) {
            totalCalories = 0;
            waterGlasses = 0;
            prefs.edit().putInt("saved_calories", 0).putInt("saved_water", 0).putString("last_date", todayDate).apply();
        }

        calorieProgress.setMax(DAILY_LIMIT);
        calorieProgress.setProgress(totalCalories);
        tvCalories.setText(totalCalories + " / " + DAILY_LIMIT + " kcal");
        tvRemaining.setText((DAILY_LIMIT - totalCalories) + " kcal remaining");
        tvWaterCount.setText(waterGlasses + " / 8");

        calculateAndShowBMI();

        if (btnAddWater != null) {
            btnAddWater.setOnClickListener(v -> {
                if (waterGlasses < 8) {
                    waterGlasses++;
                    tvWaterCount.setText(waterGlasses + " / 8");
                    prefs.edit().putInt("saved_water", waterGlasses).apply();
                } else {
                    Toast.makeText(this, "Great! Target achieved!", Toast.LENGTH_SHORT).show();
                }
            });
        }

        findViewById(R.id.card_breakfast).setOnClickListener(v -> addCalories(320));
        findViewById(R.id.card_lunch).setOnClickListener(v -> addCalories(520));
        findViewById(R.id.card_dinner).setOnClickListener(v -> addCalories(450));
        findViewById(R.id.card_snacks).setOnClickListener(v -> addCalories(450));
    }

    private void generateAIDietPlan() {
        // 1. UI par loading dikhayein taake user ko pata chale kaam ho raha hai
        Toast.makeText(this, "Generating your plan, please wait...", Toast.LENGTH_LONG).show();

        new Thread(() -> {
            try {
                // 2. BuildConfig se API Key lein (Ensure karein ke build.gradle mein config set ho)
                String apiKey = BuildConfig.GEMINI_API_KEY;

                if (apiKey == null || apiKey.isEmpty()) {
                    throw new Exception("API Key is missing. Check your gradle configuration.");
                }

                GenerativeModel gm = new GenerativeModel("gemini-1.5-flash", apiKey);
                GenerativeModelFutures model = GenerativeModelFutures.from(gm);

                // 3. User ka data bhej kar prompt ko specific banayein
                String bmi = tvBmiScore.getText().toString();
                String prompt = "Create a healthy 1-day diet plan for a user with a BMI of " + bmi + ". Give the output in a simple, readable format.";

                Content content = new Content.Builder()
                        .addText(prompt)
                        .build();

                ListenableFuture<GenerateContentResponse> responseFuture = model.generateContent(content);
                GenerateContentResponse response = responseFuture.get();
                String result = response.getText();

                // 4. Result show karein
                runOnUiThread(() -> {
                    android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(MainActivity3.this);
                    builder.setTitle("Your Personalized Diet Plan");
                    builder.setMessage(result);
                    builder.setPositiveButton("OK", null);
                    builder.show();
                });

            } catch (Exception e) {
                e.printStackTrace(); // Yeh Logcat mein detail batayega
                runOnUiThread(() -> Toast.makeText(this, "Error: Unable to connect to AI. Please check your internet.", Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences prefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        // ... (Baaki code same rahega)
        TextView bName = findViewById(R.id.card_breakfast_name);
        TextView bDetails = findViewById(R.id.card_breakfast_name_eat);
        TextView bKcal = findViewById(R.id.card_breakfast_kcal);
        ImageView bImg = findViewById(R.id.iv_breakfast);

        if (bDetails != null) bDetails.setText(prefs.getString("BREAKFAST_DETAILS" ,prefs.getString("SAVED_BREAKFAST_DETAILS", "Oats, Banana, Milk")));
        if (bKcal != null) bKcal.setText(prefs.getString("BREAKFAST_KCAL",prefs.getString("SAVED_BREAKFAST_KCAL", "320 kcal")));
        if (bImg != null) bImg.setImageResource(prefs.getInt("SAVED_BREAKFAST_IMAGE", R.drawable.img_breakfast_jpg));

        TextView lName = findViewById(R.id.card_lunch_name);
        TextView lDetails = findViewById(R.id.card_lunch_name_eat);
        TextView lKcal = findViewById(R.id.card_lunch_kcal);
        ImageView lImg = findViewById(R.id.iv_lunch);

        if (lDetails != null) lDetails.setText(prefs.getString("LUNCH_DETAILS" ,prefs.getString("SAVED_LUNCH_DETAILS", "Rice, Chicken Salad")));
        if (lKcal != null) lKcal.setText(prefs.getString("LUNCH_DETAILS" ,prefs.getString("SAVED_LUNCH_KCAL", "520 kcal")));
        if (lImg != null) lImg.setImageResource(prefs.getInt("SAVED_LUNCH_IMAGE", R.drawable.img_lunch_jpg));

        TextView dName = findViewById(R.id.card_dinner_name);
        TextView dDetails = findViewById(R.id.card_dinner_name_eat);
        TextView dKcal = findViewById(R.id.card_dinner_kcal);
        ImageView dImg = findViewById(R.id.iv_dinner);

        if (dDetails != null) dDetails.setText(prefs.getString("DINNER_DETAILS" ,prefs.getString("SAVED_DINNER_DETAILS", "Soup, Bread")));
        if (dKcal != null) dKcal.setText(prefs.getString("DINNER_DETAILS" ,prefs.getString("SAVED_DINNER_KCAL", "450 kcal")));
        if (dImg != null) dImg.setImageResource(prefs.getInt("SAVED_DINNER_IMAGE", R.drawable.img_dinner_jpg));

        TextView eName = findViewById(R.id.card_snacks_name);
        TextView eDetails = findViewById(R.id.card_snacks_name_eat);
        TextView eKcal = findViewById(R.id.card_snacks_kcal);
        ImageView eImg = findViewById(R.id.iv_snacks);

        if (eDetails != null) eDetails.setText(prefs.getString("SNACKS_DETAILS" ,prefs.getString("SAVED_SNACKS_DETAILS", "Almonds, Apple")));
        if (eKcal != null) eKcal.setText(prefs.getString("SNACKS_DETAILS" ,prefs.getString("SAVED_SNACKS_KCAL", "450 kcal")));
        if (eImg != null) eImg.setImageResource(prefs.getInt("SAVED_SNACKS_IMAGE", R.drawable.img_snacks_jpg));

loadProfileImage();

    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) loadProfileImage();
    }

    private void loadProfileImage() {
        ImageView profilePic = findViewById(R.id.iv_user_profile);
        SharedPreferences sp = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        String imageUriString = sp.getString("profile_pic_uri", null);
        if (imageUriString != null) {
            try {
                profilePic.setImageURI(Uri.parse(imageUriString));
            } catch (Exception e) {
                profilePic.setImageResource(R.drawable.profile_avator);
            }
        }
    }

    private void calculateAndShowBMI() {
        SharedPreferences regPrefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        String weightStr = regPrefs.getString("weight", "40.0");
        String heightStr = regPrefs.getString("height", "160 cm");
        try {
            float weight = Float.parseFloat(weightStr.replaceAll("[^0-9.]", ""));
            float heightVal = Float.parseFloat(heightStr.replaceAll("[^0-9.]", ""));
            float heightCm = heightStr.contains("inch") ? heightVal * 2.54f : heightVal;
            float heightM = heightCm / 100;
            float bmi = weight / (heightM * heightM);
            tvBmiScore.setText(String.format("%.1f", bmi));
            if (bmi < 18.5) tvBmiStatus.setText("Underweight");
            else if (bmi < 25) tvBmiStatus.setText("Normal");
            else if (bmi < 30) tvBmiStatus.setText("Overweight");
            else tvBmiStatus.setText("Obese");
        } catch (Exception e) {
            tvBmiScore.setText("N/A");
        }
    }

    private void addCalories(int amount) {
        totalCalories += amount;
        if (totalCalories > DAILY_LIMIT) totalCalories = DAILY_LIMIT;
        tvCalories.setText(totalCalories + " / " + DAILY_LIMIT + " kcal");
        calorieProgress.setProgress(totalCalories);
        tvRemaining.setText((DAILY_LIMIT - totalCalories) + " kcal remaining");
        SharedPreferences prefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        prefs.edit().putInt("saved_calories", totalCalories).apply();
    }
    // MainActivity3.java ke andar ye add karein
    public void refreshCalories() {
        SharedPreferences prefs = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
        totalCalories = prefs.getInt("saved_calories", 0);

        // UI Update
        tvCalories.setText(totalCalories + " / " + DAILY_LIMIT + " kcal");
        calorieProgress.setProgress(totalCalories);
        tvRemaining.setText((DAILY_LIMIT - totalCalories) + " kcal remaining");
    }
}