package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class StudentsActivity extends AppCompatActivity {

    private AttendanceDatabaseHelper dbHelper;
    private StudentAdapter studentAdapter;
    private RecyclerView recyclerView;
    private int currentTabPosition = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_students);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new AttendanceDatabaseHelper(this);
        recyclerView = findViewById(R.id.recyclerViewStudents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load data from SQLite Database
        Cursor cursor = dbHelper.getAllStudents();
        studentAdapter = new StudentAdapter(this, cursor, new StudentAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(long id, String name, String regNo) {
                Toast.makeText(StudentsActivity.this, "Selected: " + name + " (" + regNo + ")", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDeleteClick(long id) {
                boolean deleted = dbHelper.deleteStudent(id);
                if (deleted) {
                    Toast.makeText(StudentsActivity.this, "Record deleted", Toast.LENGTH_SHORT).show();
                    refreshCurrentTab();
                }
            }

            @Override
            public void onMarkPresent(long id, String name) {
                String currentDate = new SimpleDateFormat("MMM dd, yyyy - hh:mm a", Locale.getDefault()).format(new Date());
                boolean saved = dbHelper.addAttendanceRecord(name, "Directory", "Present", currentDate);
                if (saved) {
                    Toast.makeText(StudentsActivity.this, name + " marked Present & saved!", Toast.LENGTH_SHORT).show();
                    refreshCurrentTab();
                } else {
                    Toast.makeText(StudentsActivity.this, "Failed to mark " + name + " Present", Toast.LENGTH_SHORT).show();
                }
            }
        });

        recyclerView.setAdapter(studentAdapter);

        // Tab Navigation implementation
        TabLayout tabLayout = findViewById(R.id.tabLayoutStudents);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTabPosition = tab.getPosition();
                refreshCurrentTab();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                refreshCurrentTab();
            }
        });
    }

    private void refreshCurrentTab() {
        if (dbHelper == null || studentAdapter == null) {
            return;
        }
        if (currentTabPosition == 0) {
            studentAdapter.swapCursor(dbHelper.getAllStudents());
        } else if (currentTabPosition == 1) {
            studentAdapter.swapCursor(dbHelper.getPresentStudents());
        } else if (currentTabPosition == 2) {
            studentAdapter.swapCursor(dbHelper.getAbsentStudents());
        }
    }

    // 1. Options Menu implementation
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_search) {
            Toast.makeText(this, "Search action triggered", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_refresh) {
            refreshCurrentTab();
            Toast.makeText(this, "Data refreshed from SQLite", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        } else if (id == R.id.action_about) {
            Toast.makeText(this, "Smart Attendance v1.0 (Assignment 3 & 4)", Toast.LENGTH_SHORT).show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}