package com.example.healthtracker;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class Storage {

    private static final String PREF_NAME = "health_logs";
    private static final String KEY_LOGS = "logs";

    private final SharedPreferences prefs;

    public Storage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    private void saveLogs(JSONArray logs) {
        prefs.edit().putString(KEY_LOGS, logs.toString()).apply();
    }

    private JSONArray getLogsAsJsonArray() {
        String data = prefs.getString(KEY_LOGS, "[]");
        try {
            return new JSONArray(data);
        } catch (JSONException e) {
            e.printStackTrace();
            return new JSONArray();
        }
    }

    // Add new log
    public void addLog(LogEntry entry) {
        JSONArray logs = getLogsAsJsonArray();
        JSONObject log = new JSONObject();
        try {
            log.put("date", entry.getDate());
            log.put("steps", entry.getSteps());
            log.put("water", entry.getWater());
            log.put("sleep", entry.getSleep());
            log.put("notes", entry.getNotes());
            logs.put(log);
            saveLogs(logs);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // Get all logs as list
    public List<LogEntry> getAllLogs() {
        JSONArray logs = getLogsAsJsonArray();
        List<LogEntry> list = new ArrayList<>();
        for (int i = 0; i < logs.length(); i++) {
            JSONObject o = logs.optJSONObject(i);
            if (o != null) {
                String date = o.optString("date", "");
                int steps = o.optInt("steps", 0);
                int water = o.optInt("water", 0);
                int sleep = o.optInt("sleep", 0);
                String notes = o.optString("notes", "");
                list.add(new LogEntry(date, steps, water, sleep, notes));
            }
        }
        return list;
    }

    // Update log at position
    public void updateLog(int position, LogEntry entry) {
        JSONArray logs = getLogsAsJsonArray();
        if (position < 0 || position >= logs.length()) return;
        try {
            JSONObject log = new JSONObject();
            log.put("date", entry.getDate());
            log.put("steps", entry.getSteps());
            log.put("water", entry.getWater());
            log.put("sleep", entry.getSleep());
            log.put("notes", entry.getNotes());
            logs.put(position, log);
            saveLogs(logs);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    // Delete log
    public void deleteLog(int position) {
        JSONArray logs = getLogsAsJsonArray();
        if (position < 0 || position >= logs.length()) return;
        JSONArray newLogs = new JSONArray();
        for (int i = 0; i < logs.length(); i++) {
            if (i != position) {
                newLogs.put(logs.optJSONObject(i));
            }
        }
        saveLogs(newLogs);
    }
}