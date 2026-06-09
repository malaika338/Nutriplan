package com.example.nutriplan;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri; // Ye import add kiya
import android.os.Bundle;
import android.provider.MediaStore; // Ye import add kiya
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView; // Ye import add kiya
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.Nullable; // Ye import add kiya
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Calendar;

public class ProfileSetupActivity extends AppCompatActivity {

    // Naya variable
    private ImageView imgProfile;
    private FrameLayout frameProfile;
    private static final int PICK_IMAGE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_setup);

        // Purane elements
        EditText etFullName = findViewById(R.id.et_full_name);
        Spinner spinnerMonth = findViewById(R.id.spinner_month);
        Spinner spinnerYear = findViewById(R.id.spinner_year);
        Button btnContinue = findViewById(R.id.btn_continue);

        // FrameLayout aur ImageView find karein
        frameProfile = findViewById(R.id.frame_profile_container);
        imgProfile = findViewById(R.id.img_profile_avatar);

        // FrameLayout par listener lagayein taake pura container clickable ho
        frameProfile.setOnClickListener(v -> {
            Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(gallery, PICK_IMAGE);
        });
        // Naya element find kiya
        imgProfile = findViewById(R.id.img_profile_avatar);

        // Image Click Listener add kiya
        imgProfile.setOnClickListener(v -> {
            Intent gallery = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(gallery, PICK_IMAGE);
        });

        // --- Purana Code ---
        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};

        ArrayAdapter<String> monthAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, months);
        monthAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMonth.setAdapter(monthAdapter);

        ArrayList<String> years = new ArrayList<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = currentYear; i >= 1950; i--) {
            years.add(String.valueOf(i));
        }

        ArrayAdapter<String> yearAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, years);
        yearAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerYear.setAdapter(yearAdapter);

        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etFullName.getText().toString().trim();
                String selectedMonth = spinnerMonth.getSelectedItem().toString();
                String selectedYear = spinnerYear.getSelectedItem().toString();

                if (name.isEmpty()) {
                    Toast.makeText(ProfileSetupActivity.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ProfileSetupActivity.this, "Profile Saved", Toast.LENGTH_SHORT).show();

                    int birthYear = Integer.parseInt(selectedYear);
                    int calculatedAge = currentYear - birthYear;

                    SharedPreferences sharedPreferences = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();

                    editor.putString("name", name);
                    editor.putString("age", String.valueOf(calculatedAge));
                    editor.apply();

                    Intent intent = new Intent(ProfileSetupActivity.this, GenderSelectActivity.class);
                    startActivity(intent);
                }
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();

            try {
                // Image ko chota (resize) karna taake app crash na ho
                android.graphics.Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                imgProfile.setImageBitmap(bitmap);

                // Permission aur saving
                final int takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION;
                getContentResolver().takePersistableUriPermission(imageUri, takeFlags);

                SharedPreferences sp = getSharedPreferences("UserRegistrationData", MODE_PRIVATE);
                sp.edit().putString("profile_pic_uri", imageUri.toString()).apply();

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Image load karne mein masla hua", Toast.LENGTH_SHORT).show();
            }
        }
    }
}