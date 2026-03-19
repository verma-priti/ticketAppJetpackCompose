package com.example.ticketappdemo.databaseDirectory;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.ticketappdemo.model.TicketModel;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "ticket_db";
    private static final int DB_VER = 1;

    public static final String TABLE = "data_table";
    public static final String COL_ID = "Ticket_id";
    public static final String COL_DATE = "Date";
    public static final String COL_TIME = "Time";
    public static final String COL_USER = "user_id";
    public static final String COL_UNIT_PRICE = "Unit_Price";
    public static final String COL_UNIT = "Unit";
    public static final String COL_TOTAL = "Total_Price";
    public static final String COL_PAYMENT = "Payment_mode";
    public static final String COL_STATUS = "Status";
    public static final String COL_SERIAL = "Serial_No";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VER);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String create = "CREATE TABLE " + TABLE + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_DATE + " TEXT, " +
                COL_TIME + " TEXT, " +
                COL_USER + " TEXT, " +
                COL_UNIT_PRICE + " REAL, " +
                COL_UNIT + " INTEGER, " +
                COL_TOTAL + " REAL, " +
                COL_PAYMENT + " TEXT, " +
                COL_STATUS + " TEXT, " +
                COL_SERIAL + " TEXT" +
                ")";
        db.execSQL(create);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long insertTicket(String date, String time, String userId, double unitPrice, int unit, double totalPrice, String paymentMode, String status, String serialNo) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_DATE, date);
        cv.put(COL_TIME, time);
        cv.put(COL_USER, userId);
        cv.put(COL_UNIT_PRICE, unitPrice);
        cv.put(COL_UNIT, unit);
        cv.put(COL_TOTAL, totalPrice);
        cv.put(COL_PAYMENT, paymentMode);
        cv.put(COL_STATUS, status);
        cv.put(COL_SERIAL, serialNo);

        long id = db.insert(TABLE, null, cv);
        db.close();
        return id;
    }

    public List<TicketModel> getAllTickets() {
        List<TicketModel> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String q = "SELECT * FROM " + TABLE + " ORDER BY " + COL_ID + " DESC";
        Cursor c = db.rawQuery(q, null);
        if (c.moveToFirst()) {
            do {
                int id = c.getInt(c.getColumnIndexOrThrow(COL_ID));
                String date = c.getString(c.getColumnIndexOrThrow(COL_DATE));
                String time = c.getString(c.getColumnIndexOrThrow(COL_TIME));
                String user = c.getString(c.getColumnIndexOrThrow(COL_USER));
                double unitPrice = c.getDouble(c.getColumnIndexOrThrow(COL_UNIT_PRICE));
                int unit = c.getInt(c.getColumnIndexOrThrow(COL_UNIT));
                double total = c.getDouble(c.getColumnIndexOrThrow(COL_TOTAL));
                String payment = c.getString(c.getColumnIndexOrThrow(COL_PAYMENT));
                String status = c.getString(c.getColumnIndexOrThrow(COL_STATUS));
                String serial = c.getString(c.getColumnIndexOrThrow(COL_SERIAL));

                TicketModel t = new TicketModel(id, date, time, user, unitPrice, unit, total, payment, status, serial);
                list.add(t);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }
}