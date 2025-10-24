package com.mindease;

public class MoodEntry {

    private final String username;
    private final String mood;
    private final String note;
    private final String date;

    public MoodEntry(String username, String mood, String note, String date) {
        this.username = username;
        this.mood = mood;
        this.note = note;
        this.date = date;
    }

    public String getUsername() {
        return username;
    }

    public String getMood() {
        return mood;
    }

    public String getNote() {
        return note;
    }

    public String getDate() {
        return date;
    }
}
