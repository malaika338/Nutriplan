package com.example.nutriplan;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ReminderActivity extends AppCompatActivity {

    private int selectedTimeInMinutes = 0; // Time store karne ke liye variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder);

        // 1. Back button
        ImageView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        // 2. Buttons initialize karna
        Button btn4H = findViewById(R.id.btn_4h);
        Button btn2H = findViewById(R.id.btn_2h);
        Button btn1H = findViewById(R.id.btn_1h);
        Button btn30M = findViewById(R.id.btn_30m);
        Button btn15M = findViewById(R.id.btn_15m);
        Button btnStart = findViewById(R.id.btn_start);
        Button btnStop = findViewById(R.id.btn_stop);

        // 3. Time selection logic (Time update hota rahega)
        btn4H.setOnClickListener(v -> { selectedTimeInMinutes = 240; showToast("4 Hours"); });
        btn2H.setOnClickListener(v -> { selectedTimeInMinutes = 120; showToast("2 Hours"); });
        btn1H.setOnClickListener(v -> { selectedTimeInMinutes = 60; showToast("1 Hour"); });
        btn30M.setOnClickListener(v -> { selectedTimeInMinutes = 30; showToast("30 Minutes"); });
        btn15M.setOnClickListener(v -> { selectedTimeInMinutes = 15; showToast("15 Minutes"); });

        // 4. Start Reminder Logic (AlarmManager)
        btnStart.setOnClickListener(v -> {
            if (selectedTimeInMinutes > 0) {
                AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                Intent intent = new Intent(this, ReminderReceiver.class);
                PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

                // Ye line add karna zaroori hai!
                long triggerTime = System.currentTimeMillis() + (selectedTimeInMinutes * 60 * 1000L);

                if (alarmManager != null) {
                    try {
                        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
                        Toast.makeText(this, "Reminder set for " + selectedTimeInMinutes + " minutes", Toast.LENGTH_SHORT).show();
                    } catch (SecurityException e) {
                        Toast.makeText(this, "Please allow Alarm permission in Settings!", Toast.LENGTH_SHORT).show();
                    }
                }
            } else {
                Toast.makeText(this, "Pehle time select karein!", Toast.LENGTH_SHORT).show();
            }
        });
        // 5. Stop Reminder Logic
        // 5. Stop Reminder Logic
        btnStop.setOnClickListener(v -> {
            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            Intent intent = new Intent(this, ReminderReceiver.class);
            // PendingIntent same wahi hona chahiye jo start karte waqt banaya tha
            PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);

            if (alarmManager != null) {
                // Alarm cancel karne ke liye ye command hai
                alarmManager.cancel(pendingIntent);
                Toast.makeText(this, "Reminder Stopped!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showToast(String time) {
        Toast.makeText(this, "Reminder set for: " + time, Toast.LENGTH_SHORT).show();
    }
}