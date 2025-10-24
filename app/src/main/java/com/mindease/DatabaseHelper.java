package com.mindease;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "MindEase.db";
    private static final int DATABASE_VERSION = 1;

    // User Table
    private static final String TABLE_USERS = "users";
    private static final String COL_USER_ID = "id";
    private static final String COL_USERNAME = "username";
    private static final String COL_PASSWORD = "password";

    // Mood Table
    private static final String TABLE_MOODS = "moods";  // ← FIXED: use this table in getUserMoodHistory
    private static final String COL_MOOD_ID = "id";
    private static final String COL_MOOD_USERNAME = "username";
    private static final String COL_MOOD = "mood";
    private static final String COL_NOTE = "note";
    private static final String COL_DATE = "date";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUserTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT)";

        String createMoodTable = "CREATE TABLE " + TABLE_MOODS + " (" +
                COL_MOOD_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_MOOD_USERNAME + " TEXT, " +
                COL_MOOD + " TEXT, " +
                COL_NOTE + " TEXT, " +
                COL_DATE + " TEXT)";

        db.execSQL(createUserTable);
        db.execSQL(createMoodTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MOODS);
        onCreate(db);
    }

    // Register new user
    public boolean registerUser(String username, String password) {
        if (checkUsername(username)) return false;

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USERNAME, username);
        values.put(COL_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, values);
        return result != -1;
    }

    // Check if user exists
    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, COL_USERNAME + "=?", new String[]{username}, null, null, null);
        boolean exists = cursor.moveToFirst();
        cursor.close();
        return exists;
    }

    // Validate login
    public boolean loginUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null,
                COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username, password}, null, null, null);
        boolean loggedIn = cursor.moveToFirst();
        cursor.close();
        return loggedIn;
    }

    // Insert mood
    public boolean insertMood(String username, String mood, String note, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MOOD_USERNAME, username);
        values.put(COL_MOOD, mood);
        values.put(COL_NOTE, note);
        values.put(COL_DATE, date);
        long result = db.insert(TABLE_MOODS, null, values);
        return result != -1;
    }

    // table name
    public List<MoodEntry> getUserMoodHistory(String username) {
        List<MoodEntry> moodList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(
                TABLE_MOODS,
                new String[]{COL_MOOD, COL_NOTE, COL_DATE},
                COL_MOOD_USERNAME + " = ?",
                new String[]{username},
                null,
                null,
                COL_DATE + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                String mood = cursor.getString(cursor.getColumnIndexOrThrow(COL_MOOD));
                String note = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTE));
                String date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE));

                moodList.add(new MoodEntry(username, mood, note, date));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return moodList;
    }
}
