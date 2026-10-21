package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_settings);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvChangePassword = findViewById(R.id.tvChangePassword);
        TextView tvAboutApp = findViewById(R.id.tvAboutApp);

        if (tvChangePassword != null) {
            tvChangePassword.setOnClickListener(v -> {
                Intent intent = new Intent(SettingsActivity.this, ResetPasswordActivity.class);
                startActivity(intent);
            });
        }

        if (tvAboutApp != null) {
            tvAboutApp.setOnClickListener(v ->
                Toast.makeText(SettingsActivity.this, "Smart Attendance System v1.0\nDeveloped for PMAS AAUR", Toast.LENGTH_LONG).show()
            );
        }
    }
}