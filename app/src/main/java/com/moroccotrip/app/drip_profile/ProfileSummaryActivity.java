/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/**
 * Shows everything the user answered in the 3 profile steps.
 * "Edit" on a card opens that step; saving there returns here (onResume refreshes).
 */
public class ProfileSummaryActivity extends AppCompatActivity {

    private LinearLayout basicsRows, interestsRows, paceRows;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_summary);

        basicsRows = findViewById(R.id.basicsRows);
        interestsRows = findViewById(R.id.interestsRows);
        paceRows = findViewById(R.id.paceRows);

        findViewById(R.id.basicsEdit).setOnClickListener(
                v -> ProfileNavigator.openEdit(this, 1));
        findViewById(R.id.interestsEdit).setOnClickListener(
                v -> ProfileNavigator.openEdit(this, 2));
        findViewById(R.id.paceEdit).setOnClickListener(
                v -> ProfileNavigator.openEdit(this, 3));

        findViewById(R.id.bottomButton).setOnClickListener(v -> onBottomAction());

        // the steps were cleared from the back stack, so Back goes to the main screen
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                onBottomAction();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        render();               // refresh after returning from an edit
    }

    /**
     * Bottom button (and Back). Change this one method to navigate anywhere later,
     * e.g. ProfileNavigator.openMain(this) or startActivity(new Intent(this, X.class)).
     */
    private void onBottomAction() {
        ProfileNavigator.openMain(this);
    }

    // =====================================================
    // RENDER
    // =====================================================

    private void render() {
        SharedPreferences p = ProfileStore.prefs(this);

        // ---- step 1 ----
        basicsRows.removeAllViews();
        addRow(basicsRows, "Country", p.getString(ProfileStore.COUNTRY, "Morocco"));
        addRow(basicsRows, "Language", p.getString(ProfileStore.LANGUAGE, "English"));
        addRow(basicsRows, "Trip budget", String.format(Locale.US, "%,d DH",
                p.getInt(ProfileStore.TRIP_BUDGET, 3000)));
        addRow(basicsRows, "Trip duration", p.getString(ProfileStore.TRIP_DURATION_STEP1, "5 days"));
        addRow(basicsRows, "Transport", p.getString(ProfileStore.TRANSPORT_STEP1, "Car"));

        // ---- step 2 ----
        interestsRows.removeAllViews();
        Set<String> saved = p.getStringSet(ProfileStore.INTERESTS, null);
        if (saved == null || saved.isEmpty()) {
            addRow(interestsRows, "Interests", "None selected");
        } else {
            addRow(interestsRows, "Interests", android.text.TextUtils.join(", ", new TreeSet<>(saved)));
        }

        // ---- step 3 ----
        paceRows.removeAllViews();
        addRow(paceRows, "Daily budget", p.getString(ProfileStore.DAILY_BUDGET, "Medium"));
        addRow(paceRows, "Trip duration", p.getString(ProfileStore.TRIP_DURATION, "5 days"));
        addRow(paceRows, "Transport", p.getString(ProfileStore.TRANSPORT, "Car"));
        addRow(paceRows, "Travel style", p.getString(ProfileStore.TRAVEL_STYLE, "Balanced"));
    }

    private void addRow(LinearLayout parent, String label, String value) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(0, dp(7), 0, dp(7));

        TextView left = new TextView(this);
        left.setText(label);
        left.setTextSize(12);
        left.setTextColor(Color.parseColor("#7B8794"));
        row.addView(left, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.4f));

        TextView right = new TextView(this);
        right.setText(value);
        right.setTextSize(13);
        right.setGravity(Gravity.END);
        right.setTypeface(null, Typeface.BOLD);
        right.setTextColor(Color.parseColor("#173F63"));
        row.addView(right, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.6f));

        parent.addView(row);
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
