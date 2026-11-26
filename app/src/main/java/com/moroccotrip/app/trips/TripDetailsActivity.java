package com.moroccotrip.app.trips;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

import java.util.ArrayList;
import java.util.List;

public class TripDetailsActivity extends AppCompatActivity {

    private TextView tvDaySectionTitle;
    private RecyclerView rvDayActivities;
    private MaterialButton[] dayButtons;
    private String destination;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        String tripName = getIntent().getStringExtra("TRIP_NAME");
        destination = getIntent().getStringExtra("DESTINATION");
        String dates = getIntent().getStringExtra("DATES");
        int totalBudget = getIntent().getIntExtra("BUDGET", 3000);
        int spentBudget = getIntent().getIntExtra("SPENT", 1250);

        if (tripName == null || tripName.isEmpty()) tripName = "5 Days in Marrakech";
        if (destination == null || destination.isEmpty()) destination = "Marrakech";
        if (dates == null || dates.isEmpty()) dates = "15–20 Nov 2026";


        TextView tvTitle = findViewById(R.id.tvTripDetailTitle);
        TextView tvMeta = findViewById(R.id.tvTripDetailMeta);
        TextView tvTotalBudget = findViewById(R.id.tvTotalBudget);
        TextView tvSpentAmount = findViewById(R.id.tvSpentAmount);
        TextView tvRemainingAmount = findViewById(R.id.tvRemainingAmount);
        ProgressBar pbBudget = findViewById(R.id.pbBudgetProgress);

        int remaining = Math.max(0, totalBudget - spentBudget);
        int progressPercent = totalBudget > 0 ? (spentBudget * 100) / totalBudget : 0;

        tvTitle.setText(tripName);
        tvMeta.setText(destination + " · " + dates);
        tvTotalBudget.setText(totalBudget + " DH trip budget");
        tvSpentAmount.setText(spentBudget + " DH");
        tvRemainingAmount.setText(remaining + " DH");
        pbBudget.setProgress(progressPercent);


        tvDaySectionTitle = findViewById(R.id.tvDaySectionTitle);
        rvDayActivities = findViewById(R.id.rvDayActivities);
        rvDayActivities.setLayoutManager(new LinearLayoutManager(this));

        dayButtons = new MaterialButton[]{
                findViewById(R.id.btnDay1),
                findViewById(R.id.btnDay2),
                findViewById(R.id.btnDay3),
                findViewById(R.id.btnDay4),
                findViewById(R.id.btnDay5)
        };

        for (int i = 0; i < dayButtons.length; i++) {
            final int dayNumber = i + 1;
            dayButtons[i].setOnClickListener(v -> selectDay(dayNumber));
        }

        findViewById(R.id.tvExpensesLink).setOnClickListener(v ->
                Toast.makeText(this, "Opening Expenses", Toast.LENGTH_SHORT).show());

        // Charger Day 1 par défaut
        selectDay(1);
    }

    private void selectDay(int day) {
        // Mettre à jour la couleur des boutons Day 1..5
        for (int i = 0; i < dayButtons.length; i++) {
            boolean isSelected = (i + 1 == day);
            dayButtons[i].setBackgroundTintList(ColorStateList.valueOf(
                    isSelected ? Color.parseColor("#102A43") : Color.parseColor("#FFFFFF")
            ));
            dayButtons[i].setTextColor(
                    isSelected ? Color.parseColor("#FFFFFF") : Color.parseColor("#334E68")
            );
        }


        List<ItineraryActivityItem> list = new ArrayList<>();
        if (day == 1) {
            tvDaySectionTitle.setText("Day 1 · The heart of " + destination);
            list.add(new ItineraryActivityItem(
                    "09:00 · 1.5 hours",
                    "Bahia Palace",
                    destination + " · Culture",
                    "★ 4.7 (850) · 80 DH",
                    R.drawable.culture1
            ));
            list.add(new ItineraryActivityItem(
                    "12:30 · 1 hour",
                    "Jemaa el-Fnaa Square",
                    destination + " · Market",
                    "★ 4.8 (1,200) · Free",
                    R.drawable.culture2
            ));
        } else {
            tvDaySectionTitle.setText("Day " + day + " · Exploring " + destination);
            list.add(new ItineraryActivityItem(
                    "10:00 · 2 hours",
                    "Atlas Valley Excursion",
                    destination + " · Nature",
                    "★ 4.6 (410) · 250 DH",
                    R.drawable.nature1
            ));
        }

        rvDayActivities.setAdapter(new ItineraryAdapter(list));
    }
}