package com.example.zvmobilneprojekat;



public class Reservation {
    private int id;
    private int userId;
    private int trainingId;
    private String date;
    private String time;

    public Reservation(int id, int userId, int trainingId, String date, String time) {
        this.id = id;
        this.userId = userId;
        this.trainingId = trainingId;
        this.date = date;
        this.time = time;
    }

    public Reservation(int userId, int trainingId, String date, String time) {
        this.userId = userId;
        this.trainingId = trainingId;
        this.date = date;
        this.time = time;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getTrainingId() { return trainingId; }
    public String getDate() { return date; }
    public String getTime() { return time; }

    public void setId(int id) { this.id = id; }
    public void setUserId(int userId) { this.userId = userId; }
    public void setTrainingId(int trainingId) { this.trainingId = trainingId; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
}
