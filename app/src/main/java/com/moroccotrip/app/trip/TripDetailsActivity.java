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
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public class TripDetailsActivity extends AppCompatActivity {
    private static final String EXTRA_TRIP_ID = "trip_id";

    private Trip trip;
    private TripDay selectedDay;
    private LinearLayout dayContainer;
    private LinearLayout activityContainer;

    static Intent newIntent(Context context, String tripId) {
        return new Intent(context, TripDetailsActivity.class)
                .putExtra(EXTRA_TRIP_ID, tripId);
    }

    private void openTripList() {
        Intent intent = new Intent(this, MyTripsActivity.class);
        // Reuses the list if it is already open, instead of creating a second one
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        trip = TripRepository.openTrip(getIntent().getStringExtra(EXTRA_TRIP_ID));
        dayContainer = findViewById(R.id.dayContainer);
        activityContainer = findViewById(R.id.activityContainer);
        findViewById(R.id.closeButton).setOnClickListener(v -> openTripList());
        setupActions();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Also picks up edits made on the activity details screen.
        render();
    }

    private void setupActions() {
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        findViewById(R.id.editTrip).setOnClickListener(v ->
                TripEditorSheets.editTrip(this, v, trip, this::render));

        findViewById(R.id.addDay).setOnClickListener(v ->
                TripEditorSheets.addDay(this, v, trip, this::selectLastDay));

        findViewById(R.id.addActivity).setOnClickListener(v -> {
            if (selectedDay == null) return;
            TripEditorSheets.addActivity(this, v, selectedDay, this::render);
        });

        findViewById(R.id.editDay).setOnClickListener(v -> {
            if (selectedDay == null) return;
            TripEditorSheets.editDay(this, v, selectedDay, this::render);
        });

        findViewById(R.id.removeDay).setOnClickListener(v -> {
            if (selectedDay == null) return;
            TripEditorSheets.confirmRemoveDay(this, v, trip, selectedDay, this::render);
        });
    }

    private void selectLastDay() {
        selectedDay = trip.getDays().get(trip.getDays().size() - 1);
        render();
    }

    private void selectDay(TripDay day) {
        selectedDay = day;
        renderDayButtons();
        renderSelectedDay();
    }

    private void render() {
        if (selectedDay == null || !trip.getDays().contains(selectedDay)) {
            selectedDay = trip.getDays().isEmpty() ? null : trip.getDays().get(0);
        }

        renderHeader();
        renderDayButtons();
        renderSelectedDay();
    }

    private void renderHeader() {
        setText(R.id.tripTitle, trip.getName());
        setText(R.id.tripSubtitle,
                trip.getDestination() + " · " + trip.getStartDate() + "–" + trip.getEndDate());
        setText(R.id.budgetTitle, TripFormats.dh(trip.getBudget()) + " trip budget");
        setText(R.id.budgetValue, TripFormats.dh(trip.getBudget()));
        setText(R.id.spentValue, TripFormats.dh(trip.getSpent()));
        setText(R.id.remainingValue, TripFormats.dh(trip.getRemaining()));
    }

    private void renderDayButtons() {
        dayContainer.removeAllViews();
        for (TripDay day : trip.getDays()) {
            dayContainer.addView(createDayButton(day));
        }
    }

    private TextView createDayButton(TripDay day) {
        boolean selected = day == selectedDay;

        TextView button = new TextView(this);
        button.setText("Day " + day.getDayNumber());
        button.setGravity(Gravity.CENTER);
        button.setTextSize(12);
        button.setTextColor(getColor(selected ? R.color.white : R.color.primary));
        button.setBackgroundResource(selected ? R.drawable.bg_day_selected : R.drawable.bg_day);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dp(40), dp(36));
        params.setMargins(0, 0, dp(8), 0);
        button.setLayoutParams(params);

        button.setOnClickListener(v -> selectDay(day));
        return button;
    }

    private void renderSelectedDay() {
        activityContainer.removeAllViews();

        if (selectedDay == null) {
            setText(R.id.dayTitle, "No days yet");
            return;
        }

        setText(R.id.dayTitle, "Day " + selectedDay.getDayNumber() + " · " + selectedDay.getTitle());
        for (TripActivity activity : selectedDay.getActivities()) {
            activityContainer.addView(createActivityCard(selectedDay, activity));
        }
    }

    private View createActivityCard(TripDay day, TripActivity activity) {
        View card = getLayoutInflater().inflate(
                R.layout.item_trip_activity, activityContainer, false);

        setText(card, R.id.activityTime, activity.getTime() + " · " + activity.getDuration());
        setText(card, R.id.activityTitle, activity.getTitle());
        setText(card, R.id.activityMeta, activity.getCategory());
        setText(card, R.id.activityRating,
                "★ " + activity.getRating() + " (" + activity.getReviews() + ") · "
                        + TripFormats.dh(activity.getPrice()));
        ((ImageView) card.findViewById(R.id.activityImage))
                .setImageResource(activity.getImageRes());

        View foreground = card.findViewById(R.id.activityForeground);
        card.findViewById(R.id.actionEdit).setOnClickListener(v -> {
            closeSwipe(card);
            TripEditorSheets.editActivity(this, card, activity, this::render);
        });

        card.findViewById(R.id.actionMove).setOnClickListener(v -> {
            closeSwipe(card);
            TripEditorSheets.moveActivity(this, card, trip, day, activity, this::render);
        });

        card.findViewById(R.id.actionRemove).setOnClickListener(v -> {
            closeSwipe(card);
            TripEditorSheets.confirmRemoveActivity(this, card, day, activity, this::render);
        });

        setupSwipeActions(card, foreground, activity);

        return card;
    }

    /**
     * Mobile-style swipe actions:
     * swipe left to reveal Edit, Move and Remove;
     * tap the card or swipe right to close the actions.
     */
    private void setupSwipeActions(View card, View foreground, TripActivity activity) {
        final float[] downX = {0f};
        final float[] downY = {0f};
        final boolean[] dragging = {false};
        final int revealWidth = dp(180);

        foreground.setClickable(true);
        foreground.setOnClickListener(v -> {
            if (foreground.getTranslationX() < -dp(10)) {
                closeSwipe(card);
                return;
            }

            startActivity(TripActivityDetailsActivity.newIntent(
                    this, activity.getId()));
        });

        foreground.setOnTouchListener((v, event) -> {
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    downX[0] = event.getRawX();
                    downY[0] = event.getRawY();
                    dragging[0] = false;
                    return false;

                case MotionEvent.ACTION_MOVE:
                    float dx = event.getRawX() - downX[0];
                    float dy = event.getRawY() - downY[0];

                    if (!dragging[0] && Math.abs(dx) > dp(8)
                            && Math.abs(dx) > Math.abs(dy)) {
                        dragging[0] = true;
                        v.getParent().requestDisallowInterceptTouchEvent(true);
                    }

                    if (dragging[0]) {
                        float current = foreground.getTranslationX();
                        float target = Math.max(-revealWidth,
                                Math.min(0, current + dx));
                        foreground.setTranslationX(target);
                        downX[0] = event.getRawX();
                        return true;
                    }

                    return false;

                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    if (dragging[0]) {
                        v.getParent().requestDisallowInterceptTouchEvent(false);

                        if (foreground.getTranslationX() < -revealWidth / 2f) {
                            foreground.animate()
                                    .translationX(-revealWidth)
                                    .setDuration(180)
                                    .start();
                        } else {
                            closeSwipe(card);
                        }
                        return true;
                    }

                    return false;

                default:
                    return false;
            }
        });
    }

    private void closeSwipe(View card) {
        View foreground = card.findViewById(R.id.activityForeground);
        if (foreground != null) {
            foreground.animate()
                    .translationX(0f)
                    .setDuration(160)
                    .start();
        }
    }

    private void setText(int viewId, String text) {
        ((TextView) findViewById(viewId)).setText(text);
    }

    private static void setText(View parent, int viewId, String text) {
        ((TextView) parent.findViewById(viewId)).setText(text);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
