package com.mindease;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MoodAdapter extends RecyclerView.Adapter<MoodAdapter.ViewHolder> {

    private final List<MoodEntry> moodList;

    public MoodAdapter(List<MoodEntry> moodList) {
        this.moodList = moodList;
    }

    @NonNull
    @Override
    public MoodAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mood, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MoodAdapter.ViewHolder holder, int position) {
        MoodEntry mood = moodList.get(position);
        holder.textMood.setText("Mood: " + mood.getMood());
        holder.textNote.setText("Note: " + mood.getNote());
        holder.textDate.setText("Date: " + mood.getDate());
    }

    @Override
    public int getItemCount() {
        return (moodList != null) ? moodList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textMood, textNote, textDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textMood = itemView.findViewById(R.id.textMood);
            textNote = itemView.findViewById(R.id.textNote);
            textDate = itemView.findViewById(R.id.textDate);
        }
    }
}
