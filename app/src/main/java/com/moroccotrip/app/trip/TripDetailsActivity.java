package com.moroccotrip.app.trip;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public class TripDetailsActivity extends AppCompatActivity {
    private Trip trip;
    private LinearLayout activityContainer;
    private LinearLayout dayContainer;
    private TripDay selectedDay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        trip = TripRepository.getCurrentTrip();
        activityContainer = findViewById(R.id.activityContainer);
        dayContainer = findViewById(R.id.dayContainer);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        findViewById(R.id.editTrip).setOnClickListener(v ->
                TripEditorSheets.editTrip(this, findViewById(R.id.editTrip), trip, this::render));
        findViewById(R.id.addDay).setOnClickListener(v ->
                TripEditorSheets.addDay(this, findViewById(R.id.addDay), trip, () -> {
                    selectedDay = trip.getDays().get(trip.getDays().size() - 1);
                    render();
                }));
        findViewById(R.id.addActivity).setOnClickListener(v -> {
            if (selectedDay == null) return;
            TripEditorSheets.addActivity(this, findViewById(R.id.addActivity), selectedDay, this::render);
        });

        render();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (trip != null) render();
    }

    private void render() {
        ((TextView) findViewById(R.id.tripTitle)).setText(trip.getName());
        ((TextView) findViewById(R.id.tripSubtitle))
                .setText(trip.getDestination() + " · " + trip.getStartDate() + "–" + trip.getEndDate());
        ((TextView) findViewById(R.id.budgetTitle))
                .setText(String.format("%,d DH trip budget", trip.getBudget()));
        ((TextView) findViewById(R.id.budgetValue))
                .setText(String.format("%,d DH", trip.getBudget()));
        ((TextView) findViewById(R.id.spentValue))
                .setText(String.format("%,d DH", trip.getSpent()));
        ((TextView) findViewById(R.id.remainingValue))
                .setText(String.format("%,d DH", trip.getRemaining()));

        if (trip.getDays().isEmpty()) {
            selectedDay = null;
            dayContainer.removeAllViews();
            activityContainer.removeAllViews();
            ((TextView) findViewById(R.id.dayTitle)).setText("No days yet");
            return;
        }

        if (selectedDay == null || !trip.getDays().contains(selectedDay)) {
            selectedDay = trip.getDays().get(0);
        }

        buildDayButtons();
        showDay(selectedDay);
    }

    private void buildDayButtons() {
        dayContainer.removeAllViews();
        for (TripDay day : trip.getDays()) {
            TextView button = new TextView(this);
            boolean active = day == selectedDay;
            button.setText("Day " + day.getDayNumber());
            button.setGravity(Gravity.CENTER);
            button.setTextSize(12);
            button.setTextColor(getColor(active ? R.color.white : R.color.primary));
            button.setBackgroundResource(active ? R.drawable.bg_day_selected : R.drawable.bg_day);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(40), dp(36));
            lp.setMargins(0, 0, dp(8), 0);
            button.setLayoutParams(lp);
            button.setOnClickListener(v -> { selectedDay = day; buildDayButtons(); showDay(day); });
            dayContainer.addView(button);
        }
    }

    private void showDay(TripDay day) {
        ((TextView) findViewById(R.id.dayTitle))
                .setText("Day " + day.getDayNumber() + " · " + day.getTitle());
        activityContainer.removeAllViews();

        for (TripActivity activity : day.getActivities()) {
            View card = getLayoutInflater().inflate(R.layout.item_trip_activity, activityContainer, false);
            ((TextView) card.findViewById(R.id.activityTime)).setText(activity.getTime() + " · " + activity.getDuration());
            ((TextView) card.findViewById(R.id.activityTitle)).setText(activity.getTitle());
            ((TextView) card.findViewById(R.id.activityMeta)).setText(activity.getCategory());
            ((TextView) card.findViewById(R.id.activityRating)).setText("★ " + activity.getRating() + " (" + activity.getReviews() + ") · " + activity.getPrice() + " DH");
            ((android.widget.ImageView) card.findViewById(R.id.activityImage)).setImageResource(activity.getImageRes());

            card.findViewById(R.id.actionEdit).setOnClickListener(v ->
                    TripEditorSheets.editActivity(this, card, day, activity, this::render));
            card.findViewById(R.id.actionMove).setOnClickListener(v ->
                    TripEditorSheets.moveActivity(this, card, trip, day, activity, this::render));
            card.findViewById(R.id.actionRemove).setOnClickListener(v ->
                    TripEditorSheets.confirmRemoveActivity(this, card, day, activity, this::render));

            card.findViewById(R.id.activityContent).setOnClickListener(v -> {
                Intent intent = new Intent(this, TripActivityDetailsActivity.class);
                intent.putExtra("activity_id", activity.getId());
                startActivity(intent);
            });
            activityContainer.addView(card);
        }

        TextView editDay = findViewById(R.id.editDay);
        TextView removeDay = findViewById(R.id.removeDay);
        editDay.setOnClickListener(v -> TripEditorSheets.editDay(this, v, day, this::render));
        removeDay.setOnClickListener(v -> TripEditorSheets.confirmRemoveDay(this, v, trip, day, this::render));
    }

    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }
}
