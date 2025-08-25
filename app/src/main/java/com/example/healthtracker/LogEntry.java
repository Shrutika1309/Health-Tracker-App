package com.example.healthtracker;

public class LogEntry {

    private String date;
    private int steps;
    private int water;
    private int sleep;
    private String notes;

    public LogEntry(String date, int steps, int water, int sleep, String notes) {
        this.date = date;
        this.steps = steps;
        this.water = water;
        this.sleep = sleep;
        this.notes = notes;
    }

    public String getDate() { return date; }
    public int getSteps() { return steps; }
    public int getWater() { return water; }
    public int getSleep() { return sleep; }
    public String getNotes() { return notes; }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
