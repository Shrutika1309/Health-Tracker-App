package com.example.healthtracker;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private TextView tvDate, tvSteps, tvWater, tvSleep;
    private ProgressBar pbSteps, pbWater, pbSleep;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        tvDate = v.findViewById(R.id.tvDate);
        tvSteps = v.findViewById(R.id.tvSteps);
        tvWater = v.findViewById(R.id.tvWater);
        tvSleep = v.findViewById(R.id.tvSleep);
        pbSteps = v.findViewById(R.id.pbSteps);
        pbWater = v.findViewById(R.id.pbWater);
        pbSleep = v.findViewById(R.id.pbSleep);

        // Set today's date
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        tvDate.setText(today);

        // Demo data (you can connect with real logs later)
        pbSteps.setMax(10000);
        pbWater.setMax(2000);
        pbSleep.setMax(8);

        int steps = 3500;
        int water = 1200;
        int sleep = 6;

        pbSteps.setProgress(steps);
        pbWater.setProgress(water);
        pbSleep.setProgress(sleep);

        tvSteps.setText(steps + " / 10000");
        tvWater.setText(water + " / 2000");
        tvSleep.setText(sleep + " / 8");

        return v;
    }
}
