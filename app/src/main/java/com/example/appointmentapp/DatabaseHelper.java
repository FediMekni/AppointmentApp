package com.example.appointmentapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "appointments.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE = "appointments";
    private static final String COL_ID = "id";
    private static final String COL_CLIENT = "client_name";
    private static final String COL_PHONE = "phone";
    private static final String COL_DATE = "date";
    private static final String COL_TIME = "time";
    private static final String COL_REASON = "reason";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Runs once, when the database file is first created
    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_CLIENT + " TEXT NOT NULL, "
                + COL_PHONE + " TEXT NOT NULL, "
                + COL_DATE + " TEXT NOT NULL, "
                + COL_TIME + " TEXT NOT NULL, "
                + COL_REASON + " TEXT)";
        db.execSQL(sql);
    }

    // Runs when DB_VERSION is increased
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    // Builds the column -> value map used by insert and update
    private ContentValues buildValues(String client, String phone,
                                      String date, String time, String reason) {
        ContentValues values = new ContentValues();
        values.put(COL_CLIENT, client);
        values.put(COL_PHONE, phone);
        values.put(COL_DATE, date);
        values.put(COL_TIME, time);
        values.put(COL_REASON, reason);
        return values;
    }

    // ---------- CREATE ----------
    public long addAppointment(String client, String phone,
                               String date, String time, String reason) {
        SQLiteDatabase db = getWritableDatabase();
        long result = db.insert(TABLE, null,
                buildValues(client, phone, date, time, reason));
        db.close();
        return result; // -1 if the insert failed
    }

    // ---------- READ (soonest first) ----------
    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE
                + " ORDER BY " + COL_DATE + " ASC, " + COL_TIME + " ASC", null);
        if (c.moveToFirst()) {
            do {
                list.add(new Appointment(
                        c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(COL_CLIENT)),
                        c.getString(c.getColumnIndexOrThrow(COL_PHONE)),
                        c.getString(c.getColumnIndexOrThrow(COL_DATE)),
                        c.getString(c.getColumnIndexOrThrow(COL_TIME)),
                        c.getString(c.getColumnIndexOrThrow(COL_REASON))));
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }

    // ---------- UPDATE ----------
    public int updateAppointment(int id, String client, String phone,
                                 String date, String time, String reason) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.update(TABLE,
                buildValues(client, phone, date, time, reason),
                COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows; // number of rows modified
    }

    // ---------- DELETE ----------
    public int deleteAppointment(int id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE,
                COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }
}