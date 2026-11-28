/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

public class ExpensesActivity extends AppCompatActivity {

    public static final String EXTRA_TRIP_NAME = "TRIP_NAME";

    // Sample data until expenses are really stored.
    private static final int TOTAL_BUDGET = 3000;
    private static final int ACCOMMODATION = 700;
    private static final int ACTIVITIES = 330;
    private static final int FOOD = 120;
    private static final int TRANSPORT = 100;
    private static final int OTHER = 0;

    /** Reads the trip name from the intent, falling back to the sample trip. */
    static String tripNameFrom(Intent intent) {
        String name = intent.getStringExtra(EXTRA_TRIP_NAME);
        return name == null || name.isEmpty() ? TripRepository.SAMPLE_TRIP_NAME : name;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expenses);

        String tripName = tripNameFrom(getIntent());

        findViewById(R.id.btnBackExpenses).setOnClickListener(v -> finish());
        findViewById(R.id.btnOpenAddExpense).setOnClickListener(v ->
                startActivity(AddExpenseActivity.newIntent(this, tripName)));

        showSummary(tripName);
    }

    private void showSummary(String tripName) {
        int spent = ACCOMMODATION + ACTIVITIES + FOOD + TRANSPORT + OTHER;
        int remaining = Math.max(0, TOTAL_BUDGET - spent);

        setText(R.id.tvExpensesSubtitle, tripName + " · 15–20 Nov");
        setText(R.id.tvBudgetTitle, TripFormats.dh(TOTAL_BUDGET) + " trip budget");
        setText(R.id.tvTotalSpent, TripFormats.dh(spent));
        setText(R.id.tvRemainingBudget, TripFormats.dh(remaining));
        setProgress(R.id.progressBudget, Math.min(spent, TOTAL_BUDGET), TOTAL_BUDGET);

        // Each category bar shows its share of the money spent.
        int categoryMax = Math.max(1, spent);
        showCategory(R.id.tvCatAccommodation, R.id.progressAccommodation, ACCOMMODATION, categoryMax);
        showCategory(R.id.tvCatActivities, R.id.progressActivities, ACTIVITIES, categoryMax);
        showCategory(R.id.tvCatFood, R.id.progressFood, FOOD, categoryMax);
        showCategory(R.id.tvCatTransport, R.id.progressTransport, TRANSPORT, categoryMax);
        showCategory(R.id.tvCatOther, R.id.progressOther, OTHER, categoryMax);
    }

    private void showCategory(int labelId, int progressId, int amount, int max) {
        setText(labelId, TripFormats.dh(amount));
        setProgress(progressId, amount, max);
    }

    private void setText(int viewId, String text) {
        ((TextView) findViewById(viewId)).setText(text);
    }

    private void setProgress(int viewId, int value, int max) {
        ProgressBar bar = findViewById(viewId);
        bar.setMax(max);
        bar.setProgress(value);
    }
}
