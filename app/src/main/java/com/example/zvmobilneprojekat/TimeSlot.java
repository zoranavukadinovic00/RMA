package com.example.zvmobilneprojekat;

public class TimeSlot {
    private String dayName;
    private String date;
    private String time;
    private boolean isReserved;

    public TimeSlot(String dayName, String date, String time, boolean isReserved) {
        this.dayName = dayName;
        this.date = date;
        this.time = time;
        this.isReserved = isReserved;
    }

    public String getDayName() { return dayName; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public boolean isReserved() { return isReserved; }

    public void setDayName(String dayName) { this.dayName = dayName; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setReserved(boolean reserved) { isReserved = reserved; }
}