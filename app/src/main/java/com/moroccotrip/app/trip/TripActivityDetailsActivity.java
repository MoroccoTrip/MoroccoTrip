/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public class TripActivityDetailsActivity extends AppCompatActivity {
    private TripActivity activity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_activity_details);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        activity = findActivity(getIntent().getStringExtra("activity_id"));
        if (activity == null) { finish(); return; }
        render();

        findViewById(R.id.editActivity).setOnClickListener(v ->
                TripEditorSheets.editActivity(this, v, findDay(activity), activity, this::render));
    }

    private void render() {
        TripDay day = findDay(activity);
        ((TextView) findViewById(R.id.dayDate)).setText(day == null ? "Trip activity" : "Day " + day.getDayNumber() + " · " + day.getDate());
        ((ImageView) findViewById(R.id.activityHero)).setImageResource(activity.getImageRes());
        ((TextView) findViewById(R.id.activityTitle)).setText(activity.getTitle());
        ((TextView) findViewById(R.id.activityCategory)).setText(activity.getCategory());
        ((TextView) findViewById(R.id.rating)).setText("★ " + activity.getRating() + " (" + activity.getReviews() + " reviews)");
        ((TextView) findViewById(R.id.schedule)).setText(activity.getTime() + " · " + activity.getDuration());
        ((TextView) findViewById(R.id.priceLocation)).setText(activity.getPrice() + " DH · " + activity.getLocation());
        ((TextView) findViewById(R.id.about)).setText(activity.getAbout());
    }

    private TripDay findDay(TripActivity target) {
        Trip trip = TripRepository.getCurrentTrip();
        for (TripDay day : trip.getDays()) for (TripActivity item : day.getActivities()) if (item == target) return day;
        return null;
    }

    private TripActivity findActivity(String id) {
        if (id == null) return null;
        for (TripDay day : TripRepository.getCurrentTrip().getDays()) {
            for (TripActivity item : day.getActivities()) if (id.equals(item.getId())) return item;
        }
        return null;
    }
}
