package com.example.nutriplan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private TextView txtProgressStatus;
    private int progressStatus = 0;
    private final Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        new Thread(new Runnable() {
            public void run() {
                while (progressStatus < 100) {
                    progressStatus += 1;
                    // Update UI...
                    try { Thread.sleep(50); } catch (InterruptedException e) { e.printStackTrace(); }
                }
                // Jab 100 ho jaye:
                if (progressStatus == 100) {
                    Intent intent = new Intent(MainActivity.this, MainActivity3.class);
                    startActivity(intent);
                    finish(); // Splash/Loading screen ko band kar dein
                }
            }
        }).start();
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        txtProgressStatus = findViewById(R.id.txt_progress_status);

        startLoadingProgress();
    }

    private void startLoadingProgress() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (progressStatus < 100) {
                    progressStatus += 1;

                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            progressBar.setProgress(progressStatus);
                            txtProgressStatus.setText("Loading " + progressStatus + "%");
                        }
                    });

                    try {
                        Thread.sleep(30);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Intent intent = new Intent(MainActivity.this, IntroActivity.class);
                        startActivity(intent);
                        finish();
                    }
                });
            }
        }).start();
    }
}