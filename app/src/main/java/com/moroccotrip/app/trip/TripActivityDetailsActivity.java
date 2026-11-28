/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public class TripActivityDetailsActivity extends AppCompatActivity {
    private static final String EXTRA_ACTIVITY_ID = "activity_id";

    private TripActivity activity;

    static Intent newIntent(Context context, String activityId) {
        return new Intent(context, TripActivityDetailsActivity.class)
                .putExtra(EXTRA_ACTIVITY_ID, activityId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_activity_details);

        String activityId = getIntent().getStringExtra(EXTRA_ACTIVITY_ID);
        activity = TripRepository.getCurrentTrip().findActivity(activityId);
        if (activity == null) {
            finish();
            return;
        }

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        findViewById(R.id.editActivity).setOnClickListener(v ->
                TripEditorSheets.editActivity(this, v, activity, this::render));

        render();
    }

    private void render() {
        TripDay day = TripRepository.getCurrentTrip().findDayOf(activity);

        setText(R.id.dayDate, day == null
                ? "Trip activity"
                : "Day " + day.getDayNumber() + " · " + day.getDate());
        ((ImageView) findViewById(R.id.activityHero)).setImageResource(activity.getImageRes());
        setText(R.id.activityTitle, activity.getTitle());
        setText(R.id.activityCategory, activity.getCategory());
        setText(R.id.rating, "★ " + activity.getRating() + " (" + activity.getReviews() + " reviews)");
        setText(R.id.schedule, activity.getTime() + " · " + activity.getDuration());
        setText(R.id.priceLocation, TripFormats.dh(activity.getPrice()) + " · " + activity.getLocation());
        setText(R.id.about, activity.getAbout());
    }

    private void setText(int viewId, String text) {
        ((TextView) findViewById(viewId)).setText(text);
    }
}
