package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class GoalSelectActivity extends AppCompatActivity {

    private LinearLayout cardLose, cardGain, cardMaintain;
    private TextView tvLoseTitle, tvGainTitle, tvMaintainTitle;
    private ImageView ivLoseIcon, ivGainIcon, ivMaintainIcon;
    private String selectedGoal = "lose"; // Default selection status

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_goal_select);

        // 🔥 FIXED MISTAKE 1: Cards ko initialize kiya (Inki vajah se crash ho raha tha)
        cardLose = findViewById(R.id.card_lose_weight);       // Agar XML mein id different hai toh wo id yahan likhein
        cardGain = findViewById(R.id.card_gain_weight);       // Agar XML mein id different hai toh wo id yahan likhein
        cardMaintain = findViewById(R.id.card_maintain_weight); // Agar XML mein id different hai toh wo id yahan likhein

        // ImageViews Initialization
        ivLoseIcon = findViewById(R.id.iv_lose_icon);
        ivGainIcon = findViewById(R.id.iv_gain_icon);
        ivMaintainIcon = findViewById(R.id.iv_maintain_icon);

        // TextViews Initialization
        tvLoseTitle = findViewById(R.id.tv_lose_title);
        tvGainTitle = findViewById(R.id.tv_gain_title);
        tvMaintainTitle = findViewById(R.id.tv_maintain_title);

        Button btnContinueGoal = findViewById(R.id.btn_continue_goal);

        // 2. Click Listeners Management (Ab crash nahi hoga safely chalega)
        if (cardLose != null) {
            cardLose.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedGoal = "lose";
                    updateGoalSelectionUI(1);
                }
            });
        }

        if (cardGain != null) {
            cardGain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedGoal = "gain";
                    updateGoalSelectionUI(2);
                }
            });
        }

        if (cardMaintain != null) {
            cardMaintain.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectedGoal = "maintain";
                    updateGoalSelectionUI(3);
                }
            });
        }

        // 3. Continue Button Click Action
        if (btnContinueGoal != null) {
            btnContinueGoal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SharedPreferences sharedPreferences = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();

                    String goalText = "Lose weight";
                    if (selectedGoal.equals("gain")) {
                        goalText = "Gain weight";
                    } else if (selectedGoal.equals("maintain")) {
                        goalText = "Maintain weight";
                    }

                    // 🔥 FIXED MISTAKE 2: Ab actual user readable text save hoga jo plan screen par dikhega
                    editor.putString("workout", goalText);
                    editor.apply();

                    // Intent trigger toward PlanLoadingActivity
                    Intent intent = new Intent(GoalSelectActivity.this, PlanLoadingActivity.class);
                    startActivity(intent);
                }
            });
        }

        // Initial default interface select option 1 trigger
        updateGoalSelectionUI(1);
    }

    // 4. Standalone UI Modifier Method
    private void updateGoalSelectionUI(int selectedCode) {
        // Null checks lagaye taake agar koi view na mile toh app crash na ho
        if (cardLose == null || cardGain == null || cardMaintain == null) return;
        if (tvLoseTitle == null || tvGainTitle == null || tvMaintainTitle == null) return;
        if (ivLoseIcon == null || ivGainIcon == null || ivMaintainIcon == null) return;

        // Sabhi items ko normal state mein reset karein
        cardLose.setBackgroundResource(R.drawable.bg_workout_card_normal);
        cardGain.setBackgroundResource(R.drawable.bg_workout_card_normal);
        cardMaintain.setBackgroundResource(R.drawable.bg_workout_card_normal);

        tvLoseTitle.setTextColor(Color.parseColor("#1E293B"));
        tvGainTitle.setTextColor(Color.parseColor("#1E293B"));
        tvMaintainTitle.setTextColor(Color.parseColor("#1E293B"));

        ivLoseIcon.setColorFilter(Color.parseColor("#64748B"));
        ivGainIcon.setColorFilter(Color.parseColor("#64748B"));
        ivMaintainIcon.setColorFilter(Color.parseColor("#64748B"));

        ivLoseIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0F000000")));
        ivGainIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0F000000")));
        ivMaintainIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#0F000000")));

        // Jo click hua hai usko highlight karein
        if (selectedCode == 1) {
            cardLose.setBackgroundResource(R.drawable.bg_workout_card_selected);
            tvLoseTitle.setTextColor(Color.WHITE);
            ivLoseIcon.setColorFilter(Color.WHITE);
            ivLoseIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        } else if (selectedCode == 2) {
            cardGain.setBackgroundResource(R.drawable.bg_workout_card_selected);
            tvGainTitle.setTextColor(Color.WHITE);
            ivGainIcon.setColorFilter(Color.WHITE);
            ivGainIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        } else if (selectedCode == 3) {
            cardMaintain.setBackgroundResource(R.drawable.bg_workout_card_selected);
            tvMaintainTitle.setTextColor(Color.WHITE);
            ivMaintainIcon.setColorFilter(Color.WHITE);
            ivMaintainIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#33FFFFFF")));
        }
    }
}