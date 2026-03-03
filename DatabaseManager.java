package com.example.modul1project;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;

public class DatabaseManager {

    private static final String DB_NAME = "database1";
    private static final String TABLE_NAME = "tblpelanggan";
    private static final int DB_VERSION = 1;

    private static final String COL_ID = "_id";
    private static final String COL_NAMA = "nama";
    private static final String COL_TELP = "telp";

    private static final String CREATE_TABLE =
            "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_NAMA + " TEXT, " +
                    COL_TELP + " TEXT)";

    private SQLiteDatabase db;
    private DBHelper dbHelper;

    public DatabaseManager(Context context) {
        dbHelper = new DBHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    private static class DBHelper extends SQLiteOpenHelper {

        public DBHelper(Context context) {
            super(context, DB_NAME, null, DB_VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            db.execSQL(CREATE_TABLE);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
            onCreate(db);
        }
    }

    // INSERT
    public void addRow(int id, String nama, String telp) {
        ContentValues values = new ContentValues();
        values.put(COL_ID, id);
        values.put(COL_NAMA, nama);
        values.put(COL_TELP, telp);

        try {
            db.insert(TABLE_NAME, null, values);
        } catch (Exception e) {
            Log.e("DB_ERROR", e.toString());
        }
    }

    // UPDATE
    public void updateRow(int id, String nama, String telp) {
        ContentValues values = new ContentValues();
        values.put(COL_NAMA, nama);
        values.put(COL_TELP, telp);

        try {
            db.update(TABLE_NAME, values, COL_ID + "=" + id, null);
        } catch (Exception e) {
            Log.e("DB_ERROR", e.toString());
        }
    }

    // DELETE
    public void deleteRow(int id) {
        try {
            db.delete(TABLE_NAME, COL_ID + "=" + id, null);
        } catch (Exception e) {
            Log.e("DB_ERROR", e.toString());
        }
    }

    // SELECT ALL
    public ArrayList<ArrayList<Object>> getAllData() {
        ArrayList<ArrayList<Object>> data = new ArrayList<>();
        Cursor cursor;

        try {
            cursor = db.query(TABLE_NAME,
                    new String[]{COL_ID, COL_NAMA, COL_TELP},
                    null, null, null, null, null);

            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                ArrayList<Object> row = new ArrayList<>();
                row.add(cursor.getInt(0));
                row.add(cursor.getString(1));
                row.add(cursor.getString(2));
                data.add(row);
                cursor.moveToNext();
            }

            cursor.close();

        } catch (Exception e) {
            Log.e("DB_ERROR", e.toString());
        }

        return data;
    }
}
