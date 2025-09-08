package com.example.zvmobilneprojekat;



import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class UserManager {

    private DatabaseHelper dbHelper;

    public UserManager(Context context)
    {
        dbHelper=new DatabaseHelper(context);
    }

    public void addUser(User user) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", user.getUsername());
        values.put("email", user.getEmail());
        values.put("password", user.getPassword());
        values.put("name",user.getName());
        values.put("lastname",user.getLastName());
        db.insert(DatabaseHelper.TABLE_NAME_USERS, null, values);
        db.close();
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_USERS, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String username = cursor.getString(1);
                String password = cursor.getString(2);
                String email = cursor.getString(3);
                String name = cursor.getString(4);
                String lastName = cursor.getString(5);


                users.add(new User(id, username, password, email, name, lastName));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return users;
    }

    public void deleteUser(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_NAME_USERS, "id=?", new String[]{String.valueOf(id)});
        db.close();
    }

    public User getUserById(int id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_NAME_USERS + " WHERE id=?",
                new String[]{String.valueOf(id)});

        User user = null;
        if (cursor.moveToFirst()) {
            String username = cursor.getString(1);
            String password = cursor.getString(2);
            String email = cursor.getString(3);
            String name = cursor.getString(4);
            String lastName = cursor.getString(5);
            user = new User(id, username, password, email, name, lastName);
        }
        cursor.close();
        db.close();
        return user;
    }

    public User login(String username, String password) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + DatabaseHelper.TABLE_NAME_USERS + " WHERE username=? AND password=? LIMIT 1",
                new String[]{username, password}
        );

        User user = null;
        if (cursor.moveToFirst()) {
            int id = cursor.getInt(0);
            String u = cursor.getString(1);
            String p = cursor.getString(2);
            String email = cursor.getString(3);
            String name = cursor.getString(4);
            String lastName = cursor.getString(5);
            user = new User(id, u, p, email, name, lastName);
        }
        cursor.close();
        db.close();
        return user;
    }

    public boolean register(String username, String email, String password, String name, String lastName) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Provera da korisnik već ne postoji
        Cursor check = db.rawQuery(
                "SELECT id FROM " + DatabaseHelper.TABLE_NAME_USERS + " WHERE username=? OR email=? LIMIT 1",
                new String[]{username, email}
        );
        boolean exists = check.moveToFirst();
        check.close();

        if (exists) {
            db.close();
            return false;
        }

        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("email", email);
        values.put("password", password);
        values.put("name", name);
        values.put("lastName", lastName);

        long rowId = db.insert(DatabaseHelper.TABLE_NAME_USERS, null, values);
        db.close();
        return rowId != -1;
    }

}
