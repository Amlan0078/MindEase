package com.mindease;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MeditationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meditation);

        TextView txtMeditation = findViewById(R.id.txtMeditation);

        txtMeditation.setText(
                "🧘 Meditation Guide:\n\n" +
                        "1. Sit comfortably with your back straight.\n" +
                        "2. Close your eyes and take deep breaths.\n" +
                        "3. Focus on your breathing.\n" +
                        "4. If your mind wanders, gently bring it back.\n" +
                        "5. Continue for 5-10 minutes.\n\n" +
                        "Tip: Start small and increase time gradually."
        );
    }
}
