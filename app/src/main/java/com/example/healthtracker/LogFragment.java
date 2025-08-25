package com.example.healthtracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton; // Import this
import java.util.List;

public class LogFragment extends Fragment implements LogAdapter.OnLogActionListener {

    private List<LogEntry> logList;
    private RecyclerView rvLogs;
    private LogAdapter adapter;
    private Storage storage;
    private FloatingActionButton btnAddEntry; // Corrected type to FloatingActionButton

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_log, container, false);

        rvLogs = view.findViewById(R.id.rvLogs);
        btnAddEntry = view.findViewById(R.id.fabAdd); // No cast needed now

        storage = new Storage(getContext());
        logList = storage.getAllLogs();

        adapter = new LogAdapter(getContext(), logList, this);

        rvLogs.setLayoutManager(new LinearLayoutManager(getContext()));
        rvLogs.setAdapter(adapter);

        btnAddEntry.setOnClickListener(v -> {
            LogEntry newEntry = new LogEntry("2025-08-17", 3000, 1000, 6, "Feeling okay.");
            storage.addLog(newEntry);
            logList.add(newEntry);
            adapter.notifyItemInserted(logList.size() - 1);
            rvLogs.scrollToPosition(logList.size() - 1);
        });

        return view;
    }

    @Override
    public void onEdit(LogEntry entry, int position) {
        entry.setNotes("Edited: " + entry.getNotes());
        storage.updateLog(position, entry);
        adapter.notifyItemChanged(position);
    }

    @Override
    public void onDelete(LogEntry entry, int position) {
        storage.deleteLog(position);
        logList.remove(position);
        adapter.notifyItemRemoved(position);
    }
}
