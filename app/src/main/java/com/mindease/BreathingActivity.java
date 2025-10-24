package com.mindease;

import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BreathingActivity extends AppCompatActivity {

    private TextView txtBreathing;
    private Handler handler = new Handler();
    private String[] steps = {"Breathe In", "Hold", "Breathe Out", "Hold"};
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_breathing);

        txtBreathing = findViewById(R.id.txtBreathing);

        startBreathingCycle();
    }

    private void startBreathingCycle() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                txtBreathing.setText(steps[index]);
                index = (index + 1) % steps.length;
                handler.postDelayed(this, 4000); // 4 seconds each step
            }
        }, 0);
    }
}
