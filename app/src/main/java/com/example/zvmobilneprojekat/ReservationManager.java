package com.example.zvmobilneprojekat;



import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class ReservationManager {

    private DatabaseHelper dbHelper;

    public ReservationManager(Context context)
    {
        dbHelper=new DatabaseHelper(context);
    }

    public void addReservation(Reservation reservation) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("userId", reservation.getUserId());
        values.put("trainingId", reservation.getTrainingId());
        values.put("date", reservation.getDate());
        values.put("time", reservation.getTime());

        db.insert(DatabaseHelper.TABLE_NAME_RESERVATIONS, null, values);
        db.close();
    }

    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_RESERVATIONS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                int userId = cursor.getInt(1);
                int trainingId = cursor.getInt(2);
                String date = cursor.getString(3);
                String time = cursor.getString(4);

                reservations.add(new Reservation(id, userId, trainingId, date, time));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return reservations;
    }

    public void deleteReservation(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_NAME_RESERVATIONS, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public Reservation getReservationById(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_RESERVATIONS + " WHERE id=?",
                new String[]{String.valueOf(id)});

        Reservation reservation = null;
        if (cursor.moveToFirst()) {
            int userId = cursor.getInt(1);
            int trainingId = cursor.getInt(2);
            String datum = cursor.getString(3);
            String vreme = cursor.getString(4);

            reservation = new Reservation(id, userId, trainingId, datum, vreme);
        }
        cursor.close();
        db.close();
        return reservation;
    }

    //dobijanje rez jednog korisnika
    public List<Reservation> getReservationsByUser(int userId) {
        List<Reservation> reservations = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_RESERVATIONS + " WHERE userId=?",
                new String[]{String.valueOf(userId)});

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                int uId = cursor.getInt(1);
                int trainingId = cursor.getInt(2);
                String date = cursor.getString(3);
                String time = cursor.getString(4);

                reservations.add(new Reservation(id, uId, trainingId, date, time));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return reservations;
    }

    public Reservation getReservationByUserAndDate(int userId, String date) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_RESERVATIONS +
                        " WHERE userId=? AND date=? LIMIT 1",
                new String[]{String.valueOf(userId), date});

        Reservation reservation = null;
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            int trainingId = cursor.getInt(2);
            String time = cursor.getString(4);

            reservation = new Reservation(id, userId, trainingId, date, time);
        }
        cursor.close();
        db.close();
        return reservation;
    }

    public boolean hasReservationOnDate(int userId, String date) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_NAME_RESERVATIONS +
                        " WHERE userId=? AND date=?",
                new String[]{String.valueOf(userId), date});

        boolean hasReservation = false;
        if (cursor.moveToFirst()) {
            hasReservation = cursor.getInt(0) > 0;
        }
        cursor.close();
        db.close();
        return hasReservation;
    }

    public void deleteReservationByUserAndDate(int userId, String date) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_NAME_RESERVATIONS, "userId=? AND date=?",
                new String[]{String.valueOf(userId), date});
        db.close();
    }
}