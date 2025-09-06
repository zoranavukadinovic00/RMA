package com.example.zvmobilneprojekat;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {




    private static final String DATABASE_NAME = "training.db";
    private static final int DATABASE_VERSION = 1;



    public static final String TABLE_NAME_USERS = "users";
    public static final String COLUMN_ID_USERS = "id";
    public static final String COLUMN_USERNAME_USERS = "username";
    public static final String COLUMN_PASSWORD_USERS = "password";
    public static final String COLUMN_EMAIL_USERS = "email";
    public static final String COLUMN_NAME_USERS = "name";
    public static final String COLUMN_LASTNAME_USERS = "lastname";


    public static final String TABLE_NAME_TRAININGS="trainings";
    public static final String COLUMN_ID_TRAINING = "id";
    public static final String COLUMN_NAME_TRAINING = "name";
    public static final String COLUMN_DESCRIPTION_TRAINING = "description";


    public static final String TABLE_NAME_RESERVATIONS = "reservations";
    public static final String COLUMN_ID_RESERVATION = "id";
    public static final String COLUMN_USER_ID_RESERVATION = "userId";
    public static final String COLUMN_TRAINING_ID_RESERVATION = "trainingId";
    public static final String COLUMN_DATE_RESERVATION = "date";
    public static final String COLUMN_TIME_RESERVATION = "time";


    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        createTableUser(db);
        createTableTraining(db);
        createTableReservation(db);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {

    }

    public void createTableUser(SQLiteDatabase db)
    {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME_USERS + " (" +
                COLUMN_ID_USERS + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USERNAME_USERS + " TEXT, " +
                COLUMN_PASSWORD_USERS + " TEXT, " +
                COLUMN_EMAIL_USERS + " TEXT, " +
                COLUMN_NAME_USERS + " TEXT, " +
                COLUMN_LASTNAME_USERS + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    public void createTableTraining(SQLiteDatabase db)
    {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME_TRAININGS + " (" +
                COLUMN_ID_TRAINING + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME_TRAINING + " TEXT, " +
                COLUMN_DESCRIPTION_TRAINING + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

    public void createTableReservation(SQLiteDatabase db)
    {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_NAME_RESERVATIONS + " (" +
                COLUMN_ID_RESERVATION + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USER_ID_RESERVATION + " TEXT, " +
                COLUMN_TRAINING_ID_RESERVATION + " TEXT, " +
                COLUMN_DATE_RESERVATION + " TEXT, " +
                COLUMN_TIME_RESERVATION + " TEXT)";
        db.execSQL(CREATE_TABLE);
    }

}