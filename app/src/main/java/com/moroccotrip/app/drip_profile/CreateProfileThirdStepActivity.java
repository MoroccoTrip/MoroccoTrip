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
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

public class CreateProfileThirdStepActivity extends AppCompatActivity {

    private static final String[] DAILY_BUDGET = {
            "Low", "Medium", "High"
    };

    private static final String[] DURATION = {
            "3 days", "5 days", "7+ days"
    };

    private static final String[] TRANSPORT = {
            "Car", "Bus", "Train", "Taxi", "Walking"
    };

    private static final String[] TRAVEL_STYLE = {
            "Relaxed", "Balanced", "Active"
    };

    private String dailyBudget;
    private String tripDuration;
    private String transport;
    private String travelStyle;

    private interface ChoiceListener {
        void onChoice(String value);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_third_step);

        loadSavedValues();

        buildGroup(
                findViewById(R.id.dailyBudgetGroup),
                DAILY_BUDGET,
                dailyBudget,
                value -> dailyBudget = value
        );

        buildGroup(
                findViewById(R.id.durationGroup),
                DURATION,
                tripDuration,
                value -> tripDuration = value
        );

        buildGroup(
                findViewById(R.id.transportGroup),
                TRANSPORT,
                transport,
                value -> transport = value
        );

        buildGroup(
                findViewById(R.id.styleGroup),
                TRAVEL_STYLE,
                travelStyle,
                value -> travelStyle = value
        );

        ImageButton back = findViewById(R.id.backButton);
        back.setOnClickListener(v -> finish());

        TextView finishButton = findViewById(R.id.continueButton);
        ProfileNavigator.applyEditMode(this, finishButton);
        finishButton.setOnClickListener(v -> finishProfile());
    }

    private void loadSavedValues() {
        SharedPreferences p = ProfileStore.prefs(this);

        dailyBudget = p.getString(
                ProfileStore.DAILY_BUDGET,
                "Medium"
        );

        tripDuration = p.getString(
                ProfileStore.TRIP_DURATION,
                "5 days"
        );

        transport = p.getString(
                ProfileStore.TRANSPORT,
                "Car"
        );

        travelStyle = p.getString(
                ProfileStore.TRAVEL_STYLE,
                "Balanced"
        );
    }

    private void buildGroup(
            GridLayout grid,
            String[] options,
            String selected,
            ChoiceListener listener
    ) {
        grid.removeAllViews();

        for (String option : options) {
            TextView chip = new TextView(this);

            chip.setText(option);
            chip.setTextSize(12);
            chip.setGravity(Gravity.CENTER);
            chip.setSingleLine(true);

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams(
                            GridLayout.spec(GridLayout.UNDEFINED),
                            GridLayout.spec(GridLayout.UNDEFINED, 1f)
                    );

            params.width = 0;
            params.height = dp(44);
            params.setMargins(
                    dp(4),
                    dp(4),
                    dp(4),
                    dp(4)
            );

            chip.setLayoutParams(params);
            style(chip, option.equals(selected));

            chip.setOnClickListener(v -> {
                listener.onChoice(option);

                for (int i = 0; i < grid.getChildCount(); i++) {
                    TextView other =
                            (TextView) grid.getChildAt(i);

                    style(
                            other,
                            other.getText()
                                    .toString()
                                    .equals(option)
                    );
                }
            });

            grid.addView(chip);
        }
    }

    private void style(TextView chip, boolean selected) {
        if (selected) {
            chip.setBackgroundResource(
                    R.drawable.bg_option_selected
            );
            chip.setTextColor(Color.WHITE);
            chip.setTypeface(null, Typeface.BOLD);
        } else {
            chip.setBackgroundResource(
                    R.drawable.bg_option
            );
            chip.setTextColor(
                    Color.parseColor("#5B6672")
            );
            chip.setTypeface(null, Typeface.NORMAL);
        }
    }

    private void finishProfile() {
        ProfileStore.prefs(this).edit()
                .putString(
                        ProfileStore.DAILY_BUDGET,
                        dailyBudget
                )
                .putString(
                        ProfileStore.TRIP_DURATION,
                        tripDuration
                )
                .putString(
                        ProfileStore.TRANSPORT,
                        transport
                )
                .putString(
                        ProfileStore.TRAVEL_STYLE,
                        travelStyle
                )
                .putBoolean(
                        ProfileStore.PROFILE_DONE,
                        true
                )
                .apply();

        Toast.makeText(
                this,
                "Profile saved",
                Toast.LENGTH_SHORT
        ).show();

        if (ProfileNavigator.isEditMode(this)) {
            finish();
        } else {
            ProfileNavigator.openSummary(this);
        }
    }

    private int dp(int value) {
        return (int) (
                value * getResources()
                        .getDisplayMetrics()
                        .density + 0.5f
        );
    }
}
