package com.example.nutriplan;

import android.content.Intent;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private TextView txtHello;
    private final String fullText = "HELLO";
    private int index = 0;
    private final Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        txtHello = findViewById(R.id.txt_hello);
        LinearLayout btnGoogle = findViewById(R.id.btn_google);
        TextView txtCreateAccount = findViewById(R.id.txt_create_account);

        startTypewriterEffect();

        btnGoogle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Google Signing In...", Toast.LENGTH_SHORT).show();
            }
        });

        txtCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, ProfileSetupActivity.class);
                startActivity(intent);
            }
        });
    }

    private void startTypewriterEffect() {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                if (index <= fullText.length()) {
                    txtHello.setText(fullText.substring(0, index));

                    Shader textShader = new LinearGradient(0, 0, 0, txtHello.getTextSize(),
                            new int[]{0xFF8BC34A, 0xFFFFEB3B, 0xFFE91E63},
                            null, Shader.TileMode.CLAMP);
                    txtHello.getPaint().setShader(textShader);
                    txtHello.invalidate();

                    index++;
                    handler.postDelayed(this, 150);
                }
            }
        };
        handler.post(runnable);
    }
}