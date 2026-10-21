package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LandingActivity extends AppCompatActivity {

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

        // Initialize Attendance Module Cards
        CardView cardMarkAttendance = findViewById(R.id.cardMarkAttendance);
        CardView cardHistory = findViewById(R.id.cardHistory);
        CardView cardStudents = findViewById(R.id.cardStudents);
        CardView cardReports = findViewById(R.id.cardReports);
        CardView cardSettings = findViewById(R.id.cardSettings);
        CardView cardProfile = findViewById(R.id.cardProfile);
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

        if (cardStudentIdShortcut != null) {
            cardStudentIdShortcut.setOnClickListener(v ->
                startActivity(new Intent(LandingActivity.this, Card.class))
            );
        }
    }
}