package com.example.myapplication;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class MarkAttendanceActivity extends AppCompatActivity {

    private String selectedMethod = "None";
    private boolean isVerified = false;
    private boolean isSimulating = false;
    private AttendanceDatabaseHelper dbHelper;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable simulationRunnable;

    private CardView cardQrScan, cardBluetooth, cardLocation, cardSimulation;
    private TextView tvSimTitle, tvSimDetails;
    private ProgressBar progressSimulation;
    private Button btnSubmit, btnSimulateAgain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mark_attendance);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new AttendanceDatabaseHelper(this);

        cardQrScan = findViewById(R.id.cardQrScan);
        cardBluetooth = findViewById(R.id.cardBluetooth);
        cardLocation = findViewById(R.id.cardLocation);
        cardSimulation = findViewById(R.id.cardSimulation);
        tvSimTitle = findViewById(R.id.tvSimTitle);
        tvSimDetails = findViewById(R.id.tvSimDetails);
        progressSimulation = findViewById(R.id.progressSimulation);
        btnSimulateAgain = findViewById(R.id.btnSimulateAgain);
        btnSubmit = findViewById(R.id.btnSubmitAttendance);

        if (cardQrScan != null) {
            cardQrScan.setOnClickListener(v -> startSimulation("QR Code Scan"));
        }

        if (cardBluetooth != null) {
            cardBluetooth.setOnClickListener(v -> startSimulation("Bluetooth Beacon"));
        }

        if (cardLocation != null) {
            cardLocation.setOnClickListener(v -> startSimulation("Location-Based (GPS)"));
        }

        if (btnSimulateAgain != null) {
            btnSimulateAgain.setOnClickListener(v -> {
                if (!selectedMethod.equals("None")) {
                    startSimulation(selectedMethod);
                }
            });
        }

        if (btnSubmit != null) {
            btnSubmit.setOnClickListener(v -> {
                if (selectedMethod.equals("None")) {
                    Toast.makeText(MarkAttendanceActivity.this, "Please select an attendance method first!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (isSimulating) {
                    Toast.makeText(MarkAttendanceActivity.this, "Verification in progress, please wait...", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!isVerified) {
                    Toast.makeText(MarkAttendanceActivity.this, "Please complete verification simulation first!", Toast.LENGTH_SHORT).show();
                    return;
                }

                String currentDate = new SimpleDateFormat("MMM dd, yyyy - hh:mm a", Locale.getDefault()).format(new Date());

                // Save attendance record to SQLite database
                boolean saved = dbHelper.addAttendanceRecord("Muhammad Hamza Khan", selectedMethod, "Present", currentDate);
                if (saved) {
                    Toast.makeText(MarkAttendanceActivity.this, "Attendance saved to SQLite via " + selectedMethod + "!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(MarkAttendanceActivity.this, "Failed to save attendance in SQLite", Toast.LENGTH_SHORT).show();
                }
                finish();
            });
        }
    }

    private void startSimulation(String method) {
        if (simulationRunnable != null) {
            handler.removeCallbacks(simulationRunnable);
        }

        selectedMethod = method;
        isVerified = false;
        isSimulating = true;
        highlightSelectedCard(method);

        if (cardSimulation != null) {
            cardSimulation.setVisibility(View.VISIBLE);
        }
        if (progressSimulation != null) {
            progressSimulation.setVisibility(View.VISIBLE);
        }
        if (btnSimulateAgain != null) {
            btnSimulateAgain.setEnabled(false);
        }
        if (btnSubmit != null) {
            btnSubmit.setEnabled(false);
        }

        if (method.equals("QR Code Scan")) {
            tvSimTitle.setText("QR Code Scanner Simulation");
            tvSimDetails.setText("Opening camera viewfinder & scanning classroom QR code...");
        } else if (method.equals("Bluetooth Beacon")) {
            tvSimTitle.setText("Bluetooth Beacon Simulation");
            tvSimDetails.setText("Scanning nearby BLE classroom transmitters...");
        } else {
            tvSimTitle.setText("GPS Geofence Simulation");
            tvSimDetails.setText("Acquiring GPS satellites & verifying classroom geofence...");
        }

        simulationRunnable = () -> {
            isSimulating = false;
            isVerified = true;
            if (progressSimulation != null) {
                progressSimulation.setVisibility(View.GONE);
            }
            if (btnSimulateAgain != null) {
                btnSimulateAgain.setEnabled(true);
            }
            if (btnSubmit != null) {
                btnSubmit.setEnabled(true);
            }

            Random random = new Random();
            if (method.equals("QR Code Scan")) {
                int token = 1000 + random.nextInt(9000);
                tvSimDetails.setText("Status: Verified ✓\nQR Token: QR-SE301-RM14-" + token + "\nClassroom: Software Engineering Lab 2\nValidity: Active Session");
            } else if (method.equals("Bluetooth Beacon")) {
                int rssi = -(45 + random.nextInt(20));
                double dist = 1.2 + (random.nextInt(25) / 10.0);
                tvSimDetails.setText(String.format(Locale.getDefault(),
                        "Status: Verified ✓\nBeacon ID: AAUR-BLE-LAB04\nSignal (RSSI): %d dBm\nEstimated Distance: %.1f m (In Range)",
                        rssi, dist));
            } else {
                int meters = 4 + random.nextInt(15);
                tvSimDetails.setText(String.format(Locale.getDefault(),
                        "Status: Verified ✓\nCoordinates: 33.6492° N, 73.0815° E\nCampus: PMAS AAUR Main Block\nGeofence: %dm from classroom (Inside 50m radius)",
                        meters));
            }

            Toast.makeText(MarkAttendanceActivity.this, method + " verified!", Toast.LENGTH_SHORT).show();
        };

        handler.postDelayed(simulationRunnable, 1500);
    }

    private void highlightSelectedCard(String method) {
        int white = ContextCompat.getColor(this, R.color.white);
        int selected = ContextCompat.getColor(this, R.color.teal_light);

        if (cardQrScan != null) {
            cardQrScan.setCardBackgroundColor(method.equals("QR Code Scan") ? selected : white);
        }
        if (cardBluetooth != null) {
            cardBluetooth.setCardBackgroundColor(method.equals("Bluetooth Beacon") ? selected : white);
        }
        if (cardLocation != null) {
            cardLocation.setCardBackgroundColor(method.equals("Location-Based (GPS)") ? selected : white);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (simulationRunnable != null) {
            handler.removeCallbacks(simulationRunnable);
        }
    }
}