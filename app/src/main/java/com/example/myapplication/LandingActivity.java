package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class LandingActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_landing);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Navigation Drawer Setup
        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navView);
        if (navigationView != null) {
            navigationView.setNavigationItemSelectedListener(this);
        }

        // Initialize Attendance Module Cards
        CardView cardMarkAttendance = findViewById(R.id.cardMarkAttendance);
        CardView cardHistory = findViewById(R.id.cardHistory);
        CardView cardStudents = findViewById(R.id.cardStudents);
        CardView cardReports = findViewById(R.id.cardReports);
        CardView cardSettings = findViewById(R.id.cardSettings);
        CardView cardProfile = findViewById(R.id.cardProfile);
        CardView cardApiClient = findViewById(R.id.cardApiClient);
        CardView cardWebView = findViewById(R.id.cardWebView);
        CardView cardStudentIdShortcut = findViewById(R.id.cardStudentIdShortcut);

        if (cardMarkAttendance != null) {
            cardMarkAttendance.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, MarkAttendanceActivity.class))
            );
        }

        if (cardHistory != null) {
            cardHistory.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, AttendanceHistoryActivity.class))
            );
        }

        if (cardStudents != null) {
            cardStudents.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, StudentsActivity.class))
            );
        }

        if (cardReports != null) {
            cardReports.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, ReportsActivity.class))
            );
        }

        if (cardSettings != null) {
            cardSettings.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, SettingsActivity.class))
            );
        }

        if (cardProfile != null) {
            cardProfile.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, ProfileActivity.class))
            );
        }

        if (cardApiClient != null) {
            cardApiClient.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, ApiClientActivity.class))
            );
        }

        if (cardWebView != null) {
            cardWebView.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, WebViewActivity.class))
            );
        }

        if (cardStudentIdShortcut != null) {
            cardStudentIdShortcut.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, Card.class))
            );
        }

        getOnBackPressedDispatcher().addCallback(this, new androidx.activity.OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout != null && drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            Toast.makeText(this, "Already on Home", Toast.LENGTH_SHORT).show();
        } else if (id == R.id.nav_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
        } else if (id == R.id.nav_attendance) {
            startActivity(new Intent(this, MarkAttendanceActivity.class));
        } else if (id == R.id.nav_history) {
            startActivity(new Intent(this, AttendanceHistoryActivity.class));
        } else if (id == R.id.nav_students) {
            startActivity(new Intent(this, StudentsActivity.class));
        } else if (id == R.id.nav_reports) {
            startActivity(new Intent(this, ReportsActivity.class));
        } else if (id == R.id.nav_webview) {
            startActivity(new Intent(this, WebViewActivity.class));
        } else if (id == R.id.nav_api) {
            startActivity(new Intent(this, ApiClientActivity.class));
        } else if (id == R.id.nav_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
        } else if (id == R.id.nav_logout) {
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, Login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        }

        if (drawerLayout != null) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
        return true;
    }
}