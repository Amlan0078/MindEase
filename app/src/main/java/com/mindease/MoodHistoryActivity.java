package com.mindease;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MoodHistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MoodAdapter adapter;
    private DatabaseHelper dbHelper;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood_history);

        recyclerView = findViewById(R.id.recyclerViewMoodHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DatabaseHelper(this);


        // Consistent SharedPreferences name
        sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        String username = sharedPreferences.getString("username", null);

        // Handle null or empty username
        if (username == null || username.isEmpty()) {
            Toast.makeText(this, "User not logged in. Please log in again.", Toast.LENGTH_SHORT).show();
            Log.e("MoodHistoryActivity", "Username is null or empty.");
            finish(); // close the activity if no user
            return;
        }

        // Fetch mood history and set to adapter
        List<MoodEntry> moodList = dbHelper.getUserMoodHistory(username);

        if (moodList == null || moodList.isEmpty()) {
            Toast.makeText(this, "No mood history found for user: " + username, Toast.LENGTH_SHORT).show();
            Log.d("MoodHistoryActivity", "Mood list is empty.");
        }

        adapter = new MoodAdapter(moodList);
        recyclerView.setAdapter(adapter);
    }
}
