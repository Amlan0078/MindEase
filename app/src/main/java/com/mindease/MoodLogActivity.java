package com.mindease;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MoodLogActivity extends AppCompatActivity {

    private Spinner spinnerMood;
    private EditText editTextNote;
    private Button buttonSave;
    private DatabaseHelper dbHelper;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood_log);

        // Initialize views
        spinnerMood = findViewById(R.id.spinnerMood);
        editTextNote = findViewById(R.id.editTextNote);
        buttonSave = findViewById(R.id.buttonSaveMood);

        // Initialize database
        dbHelper = new DatabaseHelper(this);

        // Set up mood options
        String[] moods = {"Happy", "Sad", "Anxious", "Angry", "Relaxed"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, moods);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMood.setAdapter(adapter);

        // Load username from SharedPreferences
        sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);

        String username = sharedPreferences.getString("username", null);

        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "User not logged in. Please log in again.", Toast.LENGTH_LONG).show();
            finish(); // exit activity if no username
            return;
        }

        buttonSave.setOnClickListener(view -> {
            String mood = spinnerMood.getSelectedItem().toString();
            String note = editTextNote.getText().toString().trim();
            String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());

            // Input validation
            if (mood.isEmpty()) {
                Toast.makeText(MoodLogActivity.this, "Please select a mood.", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean inserted = dbHelper.insertMood(username, mood, note, date);

            if (inserted) {
                Toast.makeText(MoodLogActivity.this, "Mood saved!", Toast.LENGTH_SHORT).show();
                editTextNote.setText("");
                spinnerMood.setSelection(0);
            } else {
                Toast.makeText(MoodLogActivity.this, "Failed to save mood.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
