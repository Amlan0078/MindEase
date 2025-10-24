package com.mindease;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class AffirmationsActivity extends AppCompatActivity {

    private TextView txtAffirmation;
    private Button btnNewAffirmation;

    private String[] affirmations = {
            "I am calm, relaxed, and in control.",
            "I deserve peace and happiness.",
            "I am strong, confident, and resilient.",
            "I release stress and welcome peace.",
            "I am grateful for this moment.",
            "I choose positivity and hope."
    };

    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_affirmations);

        txtAffirmation = findViewById(R.id.txtAffirmation);
        btnNewAffirmation = findViewById(R.id.btnNewAffirmation);

        showRandomAffirmation();

        btnNewAffirmation.setOnClickListener(v -> showRandomAffirmation());
    }

    private void showRandomAffirmation() {
        int index = random.nextInt(affirmations.length);
        txtAffirmation.setText(affirmations[index]);
    }
}
