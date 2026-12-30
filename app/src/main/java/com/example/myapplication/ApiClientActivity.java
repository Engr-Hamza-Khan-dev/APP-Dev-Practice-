package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ApiClientActivity extends AppCompatActivity {

    private TextView tvApiResponse;
    private ExecutorService executorService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_api_client);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        executorService = Executors.newSingleThreadExecutor();
        tvApiResponse = findViewById(R.id.tvApiResponse);
        Button btnFetch = findViewById(R.id.btnFetchApi);
        Button btnPost = findViewById(R.id.btnPostApi);

        if (btnFetch != null) {
            btnFetch.setOnClickListener(v -> fetchApiResponse());
        }

        if (btnPost != null) {
            btnPost.setOnClickListener(v -> postAttendanceRecord());
        }
    }

    private void fetchApiResponse() {
        tvApiResponse.setText("Fetching data from REST API (GET)...");
        executorService.execute(() -> {
            HttpURLConnection conn = null;
            try {
                URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);

                int statusCode = conn.getResponseCode();
                String response = readStream(statusCode >= 200 && statusCode < 300
                        ? conn.getInputStream()
                        : conn.getErrorStream());

                runOnUiThread(() -> tvApiResponse.setText("HTTP " + statusCode + " (GET)\n\n" + response));
            } catch (Exception e) {
                runOnUiThread(() -> {
                    tvApiResponse.setText("GET API Error: " + e.getMessage());
                    Toast.makeText(ApiClientActivity.this, "Failed to connect to web service", Toast.LENGTH_SHORT).show();
                });
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        });
    }

    private void postAttendanceRecord() {
        tvApiResponse.setText("Submitting attendance to REST API (POST)...");
        executorService.execute(() -> {
            HttpURLConnection conn = null;
            try {
                URL url = new URL("https://jsonplaceholder.typicode.com/posts");
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                conn.setRequestProperty("Accept", "application/json");
                conn.setConnectTimeout(5000);
                conn.setReadTimeout(5000);
                conn.setDoOutput(true);

                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                JSONObject payload = new JSONObject();
                payload.put("student_name", "Muhammad Hamza Khan");
                payload.put("reg_no", "24-ARID-1044");
                payload.put("method", "REST API Sync");
                payload.put("status", "Present");
                payload.put("timestamp", timestamp);

                byte[] bodyBytes = payload.toString().getBytes(StandardCharsets.UTF_8);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(bodyBytes);
                    os.flush();
                }

                int statusCode = conn.getResponseCode();
                String response = readStream(statusCode >= 200 && statusCode < 300
                        ? conn.getInputStream()
                        : conn.getErrorStream());

                runOnUiThread(() -> {
                    tvApiResponse.setText("HTTP " + statusCode + " (POST)\n\n" + response);
                    Toast.makeText(ApiClientActivity.this, "Attendance synced via POST (HTTP " + statusCode + ")", Toast.LENGTH_SHORT).show();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    tvApiResponse.setText("POST API Error: " + e.getMessage());
                    Toast.makeText(ApiClientActivity.this, "Failed to submit attendance", Toast.LENGTH_SHORT).show();
                });
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        });
    }

    private String readStream(InputStream stream) throws Exception {
        if (stream == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        }
        return stringBuilder.toString().trim();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }
}