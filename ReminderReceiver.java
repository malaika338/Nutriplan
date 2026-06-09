package com.example.nutriplan;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class ReminderReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Yahan notification ka code aayega
        Toast.makeText(context, "Water Reminder: Time to drink water!", Toast.LENGTH_LONG).show();
    }
}