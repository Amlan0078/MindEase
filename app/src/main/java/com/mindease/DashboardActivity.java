package com.mindease;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private Button btnMoodLog, btnLogout;
    private Button btnViewMoodHistory, btnViewMoodChart;
    private Button btnStressRelief;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnMoodLog = findViewById(R.id.btnMoodLog);
        btnLogout = findViewById(R.id.btnLogout);
        btnViewMoodHistory = findViewById(R.id.btnViewMoodHistory);
        btnViewMoodChart = findViewById(R.id.btnViewMoodChart);
        btnStressRelief = findViewById(R.id.btnStressRelief);

        // Optional: Fetch username from session
        SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
        String username = prefs.getString("username", null);

        // Launch Mood Logging screen
        btnMoodLog.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, MoodLogActivity.class);
            intent.putExtra("username", username); // if needed
            startActivity(intent);
        });

        // Launch Mood History screen
        btnViewMoodHistory.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, MoodHistoryActivity.class);
            intent.putExtra("username", username); // if needed
            startActivity(intent);
        });

        // Launch Mood Chart screen
        btnViewMoodChart.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, MoodChartActivity.class);
            intent.putExtra("username", username); // if needed
            startActivity(intent);
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });


        btnStressRelief.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, StressReliefActivity.class));
        });

    }
}
