package com.mindease;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class StressReliefActivity extends AppCompatActivity {

    private Button btnBreathing, btnMeditation, btnAffirmations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stress_relief);

        btnBreathing = findViewById(R.id.btnBreathing);
        btnMeditation = findViewById(R.id.btnMeditation);
        btnAffirmations = findViewById(R.id.btnAffirmations);

        btnBreathing.setOnClickListener(v -> {
            startActivity(new Intent(StressReliefActivity.this, BreathingActivity.class));
        });

        btnMeditation.setOnClickListener(v -> {
            startActivity(new Intent(StressReliefActivity.this, MeditationActivity.class));
        });

        btnAffirmations.setOnClickListener(v -> {
            startActivity(new Intent(StressReliefActivity.this, AffirmationsActivity.class));
        });
    }
}
