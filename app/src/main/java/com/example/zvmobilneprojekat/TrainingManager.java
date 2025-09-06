package com.example.zvmobilneprojekat;



import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class TrainingManager {
    private DatabaseHelper dbHelper;

    public TrainingManager(Context context)
    {
        dbHelper=new DatabaseHelper(context);
    }

    public void addTraining(Training training) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", training.getName());
        values.put("description", training.getDescription());

        db.insert(DatabaseHelper.TABLE_NAME_TRAININGS, null, values);
        db.close();
    }

    public List<Training> getAllTrainings() {
        List<Training> trainings = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_TRAININGS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String description = cursor.getString(2);



                trainings.add(new Training(id, name, description));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return trainings;
    }
    public void deleteTraining(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_NAME_TRAININGS, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }
    public Training getTrainingById(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_TRAININGS + " WHERE id=?",
                new String[]{String.valueOf(id)});

        Training training = null;
        if (cursor.moveToFirst()) {
            String name = cursor.getString(1);
            String description = cursor.getString(2);

            training = new Training(id, name, description);
        }
        cursor.close();
        db.close();
        return training;
    }
}
