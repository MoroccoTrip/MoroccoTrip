package com.moroccotrip.app.trips;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.TripActivityDetailsActivity;
import com.moroccotrip.app.trip.TripRepository;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public class TripDetailsActivity extends AppCompatActivity {

    private Trip trip;
    private LinearLayout activityContainer;
    private LinearLayout dayContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        trip = TripRepository.getCurrentTrip();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.tripTitle)).setText(trip.getName());
        ((TextView) findViewById(R.id.tripSubtitle))
                .setText(trip.getDestination() + " · " + trip.getStartDate() + "–" + trip.getEndDate());

        ((TextView) findViewById(R.id.budgetValue))
                .setText(String.format("%,d DH", trip.getBudget()));
        ((TextView) findViewById(R.id.spentValue))
                .setText(String.format("%,d DH", trip.getSpent()));
        ((TextView) findViewById(R.id.remainingValue))
                .setText(String.format("%,d DH", trip.getRemaining()));

        activityContainer = findViewById(R.id.activityContainer);
        dayContainer = findViewById(R.id.dayContainer);

        buildDayButtons();
        showDay(trip.getDays().get(0));
    }

    private void buildDayButtons() {
        dayContainer.removeAllViews();

        for (int i = 0; i < trip.getDays().size(); i++) {
            TripDay day = trip.getDays().get(i);

            TextView button = new TextView(this);
            button.setText("Day " + day.getDayNumber());
            button.setGravity(View.TEXT_ALIGNMENT_CENTER);
            button.setGravity(android.view.Gravity.CENTER);
            button.setTextSize(12);
            button.setTextColor(getColor(
                    i == 0 ? R.color.white : R.color.primary
            ));
            button.setBackgroundResource(
                    i == 0 ? R.drawable.bg_day_selected : R.drawable.bg_day
            );

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    dp(40), dp(36)
            );
            lp.setMargins(0, 0, dp(8), 0);
            button.setLayoutParams(lp);

            final int index = i;
            button.setOnClickListener(v -> {
                for (int j = 0; j < dayContainer.getChildCount(); j++) {
                    TextView child = (TextView) dayContainer.getChildAt(j);
                    child.setTextColor(getColor(j == index ? R.color.white : R.color.primary));
                    child.setBackgroundResource(
                            j == index ? R.drawable.bg_day_selected : R.drawable.bg_day
                    );
                }
                showDay(day);
            });

            dayContainer.addView(button);
        }
    }

    private void showDay(TripDay day) {
        ((TextView) findViewById(R.id.dayTitle))
                .setText("Day " + day.getDayNumber() + " · " + day.getTitle());

        activityContainer.removeAllViews();

        for (TripActivity activity : day.getActivities()) {
            View card = getLayoutInflater().inflate(
                    R.layout.item_trip_activity, activityContainer, false
            );

            ((TextView) card.findViewById(R.id.activityTime))
                    .setText(activity.getTime() + " · " + activity.getDuration());
            ((TextView) card.findViewById(R.id.activityTitle))
                    .setText(activity.getTitle());
            ((TextView) card.findViewById(R.id.activityMeta))
                    .setText(activity.getCategory());
            ((TextView) card.findViewById(R.id.activityRating))
                    .setText("★ " + activity.getRating() + " (" + activity.getReviews() + ") · "
                            + activity.getPrice() + " DH");

            ((android.widget.ImageView) card.findViewById(R.id.activityImage))
                    .setImageResource(activity.getImageRes());

            card.setOnClickListener(v -> {
                Intent intent = new Intent(this, TripActivityDetailsActivity.class);
                intent.putExtra("activity_id", activity.getId());
                startActivity(intent);
            });

            activityContainer.addView(card);
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
