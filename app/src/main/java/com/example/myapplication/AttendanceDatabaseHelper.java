package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AttendanceDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "attendance.db";
    private static final int DATABASE_VERSION = 2;

    public static final String TABLE_STUDENTS = "students";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_REG_NO = "reg_no";
    public static final String COLUMN_DEPT = "department";
    public static final String COLUMN_RATE = "attendance_rate";

    public static final String TABLE_ATTENDANCE = "attendance_records";
    public static final String COL_ATT_ID = "att_id";
    public static final String COL_ATT_NAME = "student_name";
    public static final String COL_ATT_METHOD = "method";
    public static final String COL_ATT_STATUS = "status";
    public static final String COL_ATT_DATE = "date";

    public AttendanceDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_STUDENTS_TABLE = "CREATE TABLE " + TABLE_STUDENTS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NAME + " TEXT, "
                + COLUMN_REG_NO + " TEXT, "
                + COLUMN_DEPT + " TEXT, "
                + COLUMN_RATE + " TEXT" + ")";
        db.execSQL(CREATE_STUDENTS_TABLE);

        String CREATE_ATTENDANCE_TABLE = "CREATE TABLE " + TABLE_ATTENDANCE + "("
                + COL_ATT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_ATT_NAME + " TEXT, "
                + COL_ATT_METHOD + " TEXT, "
                + COL_ATT_STATUS + " TEXT, "
                + COL_ATT_DATE + " TEXT" + ")";
        db.execSQL(CREATE_ATTENDANCE_TABLE);

        // Seed initial students
        insertStudent(db, "Muhammad Hamza Khan", "24-ARID-1044", "BS Software Engineering", "92%");
        insertStudent(db, "Ali Raza", "24-ARID-1045", "BS Software Engineering", "88%");
        insertStudent(db, "Usman Ahmed", "24-ARID-1046", "BS Software Engineering", "76%");
        insertStudent(db, "Ayesha Malik", "24-ARID-1047", "BS Software Engineering", "95%");
        insertStudent(db, "Fatima Noor", "24-ARID-1048", "BS Software Engineering", "90%");

        // Seed initial attendance records
        insertAttendance(db, "Muhammad Hamza Khan", "QR Code Scan", "Present", "Oct 19, 2026 - 09:00 AM");
        insertAttendance(db, "Ali Raza", "Bluetooth Beacon", "Present", "Oct 18, 2026 - 11:00 AM");
        insertAttendance(db, "Usman Ahmed", "Location GPS", "Late", "Oct 15, 2026 - 02:00 PM");
    }

    private void insertStudent(SQLiteDatabase db, String name, String regNo, String dept, String rate) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_REG_NO, regNo);
        values.put(COLUMN_DEPT, dept);
        values.put(COLUMN_RATE, rate);
        db.insert(TABLE_STUDENTS, null, values);
    }

    private void insertAttendance(SQLiteDatabase db, String name, String method, String status, String date) {
        ContentValues values = new ContentValues();
        values.put(COL_ATT_NAME, name);
        values.put(COL_ATT_METHOD, method);
        values.put(COL_ATT_STATUS, status);
        values.put(COL_ATT_DATE, date);
        db.insert(TABLE_ATTENDANCE, null, values);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ATTENDANCE);
        onCreate(db);
    }

    public Cursor getAllStudents() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_STUDENTS, null);
    }

    public boolean addStudent(String name, String regNo, String dept, String rate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, name);
        values.put(COLUMN_REG_NO, regNo);
        values.put(COLUMN_DEPT, dept);
        values.put(COLUMN_RATE, rate);
        long result = db.insert(TABLE_STUDENTS, null, values);
        return result != -1;
    }

    public boolean deleteStudent(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_STUDENTS, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean addAttendanceRecord(String name, String method, String status, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ATT_NAME, name);
        values.put(COL_ATT_METHOD, method);
        values.put(COL_ATT_STATUS, status);
        values.put(COL_ATT_DATE, date);
        long result = db.insert(TABLE_ATTENDANCE, null, values);
        return result != -1;
    }

    public Cursor getAllAttendanceRecords() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_ATTENDANCE + " ORDER BY " + COL_ATT_ID + " DESC", null);
    }

    public Cursor getPresentStudents() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_STUDENTS
                + " WHERE " + COLUMN_NAME + " IN ("
                + "SELECT DISTINCT " + COL_ATT_NAME + " FROM " + TABLE_ATTENDANCE
                + " WHERE " + COL_ATT_STATUS + " = 'Present')";
        return db.rawQuery(query, null);
    }

    public Cursor getAbsentStudents() {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_STUDENTS
                + " WHERE " + COLUMN_NAME + " NOT IN ("
                + "SELECT DISTINCT " + COL_ATT_NAME + " FROM " + TABLE_ATTENDANCE
                + " WHERE " + COL_ATT_STATUS + " = 'Present')";
        return db.rawQuery(query, null);
    }
}