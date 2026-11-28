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
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;

import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

public class ProfileSummaryActivity extends AppCompatActivity {

    private LinearLayout profileContent;
    private LinearLayout emptyState;

    private LinearLayout basicsRows;
    private LinearLayout interestsRows;
    private LinearLayout paceRows;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_summary);

        profileContent = findViewById(R.id.profileContent);
        emptyState = findViewById(R.id.emptyState);

        basicsRows = findViewById(R.id.basicsRows);
        interestsRows = findViewById(R.id.interestsRows);
        paceRows = findViewById(R.id.paceRows);

        // BACK BUTTON

        MaterialToolbar toolbar = findViewById(R.id.toolbar);

        toolbar.setNavigationOnClickListener(v -> finish());

        ImageButton updateButton =
                findViewById(R.id.updateProfileButton);

        updateButton.setOnClickListener(v ->
                ProfileNavigator.openProfileFlow(this)
        );


        // CREATE PROFILE
        TextView createProfileButton =
                findViewById(R.id.createProfileButton);

        createProfileButton.setOnClickListener(v ->
                ProfileNavigator.openProfileFlow(this)
        );

        // EDIT BASIC INFORMATION
        findViewById(R.id.basicsEdit).setOnClickListener(v ->
                ProfileNavigator.openEdit(this, 1)
        );

        // EDIT INTERESTS
        findViewById(R.id.interestsEdit).setOnClickListener(v ->
                ProfileNavigator.openEdit(this, 2)
        );

        // EDIT TRAVEL PREFERENCES
        findViewById(R.id.paceEdit).setOnClickListener(v ->
                ProfileNavigator.openEdit(this, 3)
        );

        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        finish();
                    }
                }
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        renderProfile();
    }

    private void renderProfile() {

        boolean profileDone =
                ProfileStore.isProfileDone(this);

        if (profileDone) {

            profileContent.setVisibility(
                    android.view.View.VISIBLE
            );

            emptyState.setVisibility(
                    android.view.View.GONE
            );

            renderData();

        } else {

            profileContent.setVisibility(
                    android.view.View.GONE
            );

            emptyState.setVisibility(
                    android.view.View.VISIBLE
            );
        }
    }

    private void renderData() {

        SharedPreferences prefs =
                ProfileStore.prefs(this);

        renderBasicInformation(prefs);
        renderInterests(prefs);
        renderTravelPreferences(prefs);
    }

    private void renderBasicInformation(
            SharedPreferences prefs
    ) {

        basicsRows.removeAllViews();

        addRow(
                basicsRows,
                "Country",
                prefs.getString(
                        ProfileStore.COUNTRY,
                        "Not set"
                )
        );

        addRow(
                basicsRows,
                "Language",
                prefs.getString(
                        ProfileStore.LANGUAGE,
                        "Not set"
                )
        );

        addRow(
                basicsRows,
                "Trip budget",
                String.format(
                        Locale.US,
                        "%,d DH",
                        prefs.getInt(
                                ProfileStore.TRIP_BUDGET,
                                0
                        )
                )
        );

        addRow(
                basicsRows,
                "Trip duration",
                prefs.getString(
                        ProfileStore.TRIP_DURATION_STEP1,
                        "Not set"
                )
        );

        addRow(
                basicsRows,
                "Transport",
                prefs.getString(
                        ProfileStore.TRANSPORT_STEP1,
                        "Not set"
                )
        );
    }

    private void renderInterests(
            SharedPreferences prefs
    ) {

        interestsRows.removeAllViews();

        Set<String> interests =
                prefs.getStringSet(
                        ProfileStore.INTERESTS,
                        null
                );

        if (interests == null || interests.isEmpty()) {

            addRow(
                    interestsRows,
                    "Interests",
                    "None selected"
            );

            return;
        }

        addRow(
                interestsRows,
                "Interests",
                android.text.TextUtils.join(
                        ", ",
                        new TreeSet<>(interests)
                )
        );
    }

    private void renderTravelPreferences(
            SharedPreferences prefs
    ) {

        paceRows.removeAllViews();

        addRow(
                paceRows,
                "Daily budget",
                prefs.getString(
                        ProfileStore.DAILY_BUDGET,
                        "Not set"
                )
        );

        addRow(
                paceRows,
                "Trip duration",
                prefs.getString(
                        ProfileStore.TRIP_DURATION,
                        "Not set"
                )
        );

        addRow(
                paceRows,
                "Transport",
                prefs.getString(
                        ProfileStore.TRANSPORT,
                        "Not set"
                )
        );

        addRow(
                paceRows,
                "Travel style",
                prefs.getString(
                        ProfileStore.TRAVEL_STYLE,
                        "Not set"
                )
        );
    }

    private void addRow(
            LinearLayout parent,
            String label,
            String value
    ) {

        LinearLayout row =
                new LinearLayout(this);

        row.setOrientation(
                LinearLayout.HORIZONTAL
        );

        row.setPadding(
                0,
                dp(7),
                0,
                dp(7)
        );

        TextView labelView =
                new TextView(this);

        labelView.setText(label);
        labelView.setTextSize(12);
        labelView.setTextColor(
                Color.parseColor("#7B8794")
        );

        row.addView(
                labelView,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        0.4f
                )
        );

        TextView valueView =
                new TextView(this);

        valueView.setText(
                value == null ||
                        value.trim().isEmpty()
                        ? "Not set"
                        : value
        );

        valueView.setTextSize(13);
        valueView.setGravity(Gravity.END);
        valueView.setTypeface(
                null,
                Typeface.BOLD
        );

        valueView.setTextColor(
                Color.parseColor("#173F63")
        );

        row.addView(
                valueView,
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        0.6f
                )
        );

        parent.addView(row);
    }

    private int dp(int value) {

        return (int) (
                value *
                        getResources()
                                .getDisplayMetrics()
                                .density
                        + 0.5f
        );
    }
}