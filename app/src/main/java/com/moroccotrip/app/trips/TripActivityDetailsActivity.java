package com.moroccotrip.app.trips;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.TripRepository;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public class TripActivityDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_activity_details);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        String activityId = getIntent().getStringExtra("activity_id");
        TripActivity activity = findActivity(activityId);

        if (activity == null) {
            finish();
            return;
        }

        ((TextView) findViewById(R.id.dayDate))
                .setText("Day 2 · 16 Nov 2026");
        ((ImageView) findViewById(R.id.activityHero))
                .setImageResource(activity.getImageRes());
        ((TextView) findViewById(R.id.activityTitle))
                .setText(activity.getTitle());
        ((TextView) findViewById(R.id.activityCategory))
                .setText(activity.getCategory());
        ((TextView) findViewById(R.id.rating))
                .setText("★ " + activity.getRating() + " (" + activity.getReviews() + " reviews)");
        ((TextView) findViewById(R.id.schedule))
                .setText(activity.getTime() + "–14:30 · " + activity.getDuration());
        ((TextView) findViewById(R.id.priceLocation))
                .setText(activity.getPrice() + " DH · 1 meal, " + activity.getLocation());
        ((TextView) findViewById(R.id.about))
                .setText(activity.getAbout());

        findViewById(R.id.editActivity).setOnClickListener(v -> {
            // TODO: open EditTripActivity when the editing flow is implemented.
        });
    }

    private TripActivity findActivity(String id) {
        if (id == null) return null;

        Trip trip = TripRepository.getCurrentTrip();

        for (TripDay day : trip.getDays()) {
            for (TripActivity activity : day.getActivities()) {
                if (id.equals(activity.getId())) {
                    return activity;
                }
            }
        }

        return null;
    }
}
