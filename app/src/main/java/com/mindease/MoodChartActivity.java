package com.mindease;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MoodChartActivity extends AppCompatActivity {

    private BarChart barChart;
    private DatabaseHelper dbHelper;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mood_chart);

        barChart = findViewById(R.id.barChart);
        dbHelper = new DatabaseHelper(this);


        prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
        String username = prefs.getString("username", "");

        if (username != null && !username.isEmpty()) {
            loadMoodData(username);
        }
    }

    private void loadMoodData(String username) {
        List<MoodEntry> moodEntries = dbHelper.getUserMoodHistory(username);
        HashMap<String, Integer> moodCountMap = new HashMap<>();

        for (MoodEntry entry : moodEntries) {
            String mood = entry.getMood();
            moodCountMap.put(mood, moodCountMap.getOrDefault(mood, 0) + 1);
        }

        List<BarEntry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();

        int index = 0;
        for (String mood : moodCountMap.keySet()) {
            entries.add(new BarEntry(index, moodCountMap.get(mood)));
            labels.add(mood);
            index++;
        }

        BarDataSet dataSet = new BarDataSet(entries, "Mood Frequency");
        dataSet.setColors(new int[]{R.color.teal_200, R.color.purple_200, R.color.purple_500}, this); // Optional: Add color
        dataSet.setValueTextSize(14f); // Optional: Value font size

        BarData data = new BarData(dataSet);
        data.setBarWidth(0.9f); // Optional: bar width

        barChart.setData(data);
        barChart.setFitBars(true);
        barChart.getDescription().setText("Mood Frequency Chart");

        // Configure X Axis
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);

        // Configure Y Axis
        barChart.getAxisRight().setEnabled(false); // Disable right axis

        barChart.animateY(1000);
        barChart.invalidate(); // Refresh chart
    }
}
