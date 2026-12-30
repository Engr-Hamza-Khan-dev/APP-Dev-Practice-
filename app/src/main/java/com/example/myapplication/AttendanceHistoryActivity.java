package com.example.myapplication;

import android.database.Cursor;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class AttendanceHistoryActivity extends AppCompatActivity {

    private AttendanceDatabaseHelper dbHelper;
    private AttendanceAdapter attendanceAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_attendance_history);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new AttendanceDatabaseHelper(this);
        RecyclerView recyclerView = findViewById(R.id.recyclerViewHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Cursor cursor = dbHelper.getAllAttendanceRecords();
        attendanceAdapter = new AttendanceAdapter(this, cursor);
        recyclerView.setAdapter(attendanceAdapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (dbHelper != null && attendanceAdapter != null) {
            attendanceAdapter.swapCursor(dbHelper.getAllAttendanceRecords());
        }
    }
}