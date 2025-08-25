package com.example.healthtracker;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.content.Context;

public class ProfileFragment extends Fragment {

    private EditText etName, etAge, etHeight, etWeight;
    private Button btnSave;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_profile, container, false);

        etName = v.findViewById(R.id.etName);
        etAge = v.findViewById(R.id.etAge);
        etHeight = v.findViewById(R.id.etHeight);
        etWeight = v.findViewById(R.id.etWeight);
        btnSave = v.findViewById(R.id.btnSaveProfile);

        SharedPreferences prefs = requireContext().getSharedPreferences("profile", Context.MODE_PRIVATE);

        // Load saved data
        etName.setText(prefs.getString("name", ""));
        etAge.setText(String.valueOf(prefs.getInt("age", 0)));
        etHeight.setText(String.valueOf(prefs.getFloat("height", 0f)));
        etWeight.setText(String.valueOf(prefs.getFloat("weight", 0f)));

        btnSave.setOnClickListener(view -> {
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("name", etName.getText().toString());
            editor.putInt("age", parseInt(etAge.getText().toString()));
            editor.putFloat("height", parseFloat(etHeight.getText().toString()));
            editor.putFloat("weight", parseFloat(etWeight.getText().toString()));
            editor.apply();
        });

        return v;
    }

    private int parseInt(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }

    private float parseFloat(String s) {
        try { return Float.parseFloat(s); } catch (Exception e) { return 0f; }
    }
}
