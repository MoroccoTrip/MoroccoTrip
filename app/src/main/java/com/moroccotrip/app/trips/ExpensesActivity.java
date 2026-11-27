package com.moroccotrip.app.trips;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

import java.util.Locale;

public class ExpensesActivity extends AppCompatActivity {

    private String tripName = "5 Days in Marrakech";
    private int totalBudget = 3000;
    private int accommodation = 700;
    private int activities = 330;
    private int food = 120;
    private int transport = 100;
    private int other = 0;

    private TextView tvExpensesSubtitle;
    private TextView tvBudgetTitle;
    private TextView tvTotalSpent;
    private TextView tvRemainingBudget;
    private TextView tvCatAccommodation;
    private TextView tvCatActivities;
    private TextView tvCatFood;
    private TextView tvCatTransport;
    private TextView tvCatOther;

    private ProgressBar progressBudget;
    private ProgressBar progressAccommodation;
    private ProgressBar progressActivities;
    private ProgressBar progressFood;
    private ProgressBar progressTransport;
    private ProgressBar progressOther;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expenses);

        String passedTripName = getIntent().getStringExtra("TRIP_NAME");
        if (passedTripName != null && !passedTripName.isEmpty()) {
            tripName = passedTripName;
        }

        ImageButton btnBack = findViewById(R.id.btnBackExpenses);
        btnBack.setOnClickListener(v -> finish());

        tvExpensesSubtitle = findViewById(R.id.tvExpensesSubtitle);
        tvBudgetTitle = findViewById(R.id.tvBudgetTitle);
        tvTotalSpent = findViewById(R.id.tvTotalSpent);
        tvRemainingBudget = findViewById(R.id.tvRemainingBudget);
        tvCatAccommodation = findViewById(R.id.tvCatAccommodation);
        tvCatActivities = findViewById(R.id.tvCatActivities);
        tvCatFood = findViewById(R.id.tvCatFood);
        tvCatTransport = findViewById(R.id.tvCatTransport);
        tvCatOther = findViewById(R.id.tvCatOther);

        progressBudget = findViewById(R.id.progressBudget);
        progressAccommodation = findViewById(R.id.progressAccommodation);
        progressActivities = findViewById(R.id.progressActivities);
        progressFood = findViewById(R.id.progressFood);
        progressTransport = findViewById(R.id.progressTransport);
        progressOther = findViewById(R.id.progressOther);

        MaterialButton btnOpenAddExpense = findViewById(R.id.btnOpenAddExpense);
        btnOpenAddExpense.setOnClickListener(v -> {
            Intent intent = new Intent(ExpensesActivity.this, AddExpenseActivity.class);
            intent.putExtra("TRIP_NAME", tripName);
            startActivity(intent);
        });

        updateUi();
    }

    private void updateUi() {
        int spent = accommodation + activities + food + transport + other;
        int remaining = Math.max(0, totalBudget - spent);

        tvExpensesSubtitle.setText(tripName + " · 15–20 Nov");
        tvBudgetTitle.setText(formatDh(totalBudget) + " trip budget");
        tvTotalSpent.setText(formatDh(spent));
        tvRemainingBudget.setText(formatDh(remaining));

        tvCatAccommodation.setText(formatDh(accommodation));
        tvCatActivities.setText(formatDh(activities));
        tvCatFood.setText(formatDh(food));
        tvCatTransport.setText(formatDh(transport));
        tvCatOther.setText(formatDh(other));

        progressBudget.setMax(totalBudget);
        progressBudget.setProgress(Math.min(spent, totalBudget));

        int maxCategory = Math.max(1, spent);
        progressAccommodation.setMax(maxCategory);
        progressAccommodation.setProgress(accommodation);

        progressActivities.setMax(maxCategory);
        progressActivities.setProgress(activities);

        progressFood.setMax(maxCategory);
        progressFood.setProgress(food);

        progressTransport.setMax(maxCategory);
        progressTransport.setProgress(transport);

        progressOther.setMax(maxCategory);
        progressOther.setProgress(other);
    }

    private String formatDh(int amount) {
        return String.format(Locale.US, "%,d DH", amount);
    }
}