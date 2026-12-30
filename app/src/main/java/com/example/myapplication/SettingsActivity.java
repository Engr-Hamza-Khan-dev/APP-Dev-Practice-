package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

public class SettingsActivity extends AppCompatActivity {

    public static final String PREFS_NAME = "SmartAttendancePrefs";
    public static final String KEY_NOTIFICATIONS = "notifications_enabled";
    public static final String KEY_AUTO_SYNC = "auto_sync_enabled";

    private SharedPreferences sharedPreferences;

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

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        MaterialSwitch switchNotifications = findViewById(R.id.switchNotifications);
        MaterialSwitch switchAutoSync = findViewById(R.id.switchAutoSync);
        TextView tvChangePassword = findViewById(R.id.tvChangePassword);
        TextView tvAboutApp = findViewById(R.id.tvAboutApp);

        if (switchNotifications != null) {
            boolean notificationsEnabled = sharedPreferences.getBoolean(KEY_NOTIFICATIONS, true);
            switchNotifications.setChecked(notificationsEnabled);
            switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
                sharedPreferences.edit().putBoolean(KEY_NOTIFICATIONS, isChecked).apply();
                Toast.makeText(
                        SettingsActivity.this,
                        "Notifications " + (isChecked ? "enabled" : "disabled"),
                        Toast.LENGTH_SHORT
                ).show();
            });
        }

        if (switchAutoSync != null) {
            boolean autoSyncEnabled = sharedPreferences.getBoolean(KEY_AUTO_SYNC, true);
            switchAutoSync.setChecked(autoSyncEnabled);
            switchAutoSync.setOnCheckedChangeListener((buttonView, isChecked) -> {
                sharedPreferences.edit().putBoolean(KEY_AUTO_SYNC, isChecked).apply();
                Toast.makeText(
                        SettingsActivity.this,
                        "Auto-sync " + (isChecked ? "enabled" : "disabled"),
                        Toast.LENGTH_SHORT
                ).show();
            });
        }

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