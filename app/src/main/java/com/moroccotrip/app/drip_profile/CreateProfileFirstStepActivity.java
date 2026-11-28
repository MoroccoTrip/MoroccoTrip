/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

public class CreateProfileFirstStepActivity extends AppCompatActivity {

    private static final String[] COUNTRIES = {
            "Morocco", "France", "Spain", "Germany", "United Kingdom", "United States"
    };

    private static final String[] LANGUAGES = {
            "English", "Français", "العربية", "Español"
    };

    private static final String[] DURATIONS = {
            "1-2 days", "3 days", "5 days", "7+ days"
    };

    private static final String[] TRANSPORTS = {
            "Car", "Bus", "Train", "Taxi", "Walking"
    };

    private Spinner countrySpinner;
    private Spinner languageSpinner;
    private Spinner durationSpinner;
    private Spinner transportSpinner;
    private EditText budgetInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_first_step);

        countrySpinner = findViewById(R.id.countrySpinner);
        languageSpinner = findViewById(R.id.languageSpinner);
        durationSpinner = findViewById(R.id.durationSpinner);
        transportSpinner = findViewById(R.id.transportSpinner);
        budgetInput = findViewById(R.id.budgetInput);

        loadSavedValues();

        ImageButton back = findViewById(R.id.backButton);
        back.setOnClickListener(v -> finish());

        TextView continueButton = findViewById(R.id.continueButton);
        ProfileNavigator.applyEditMode(this, continueButton);
        continueButton.setOnClickListener(v -> onContinue());
    }

    private void loadSavedValues() {
        SharedPreferences p = ProfileStore.prefs(this);

        bindSpinner(
                countrySpinner,
                COUNTRIES,
                p.getString(ProfileStore.COUNTRY, "Morocco")
        );

        bindSpinner(
                languageSpinner,
                LANGUAGES,
                p.getString(ProfileStore.LANGUAGE, "English")
        );

        bindSpinner(
                durationSpinner,
                DURATIONS,
                p.getString(ProfileStore.TRIP_DURATION_STEP1, "5 days")
        );

        bindSpinner(
                transportSpinner,
                TRANSPORTS,
                p.getString(ProfileStore.TRANSPORT_STEP1, "Car")
        );

        budgetInput.setText(
                String.valueOf(p.getInt(ProfileStore.TRIP_BUDGET, 3000))
        );
    }

    private void bindSpinner(Spinner spinner, String[] items, String selected) {
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, R.layout.item_spinner, items);

        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown);
        spinner.setAdapter(adapter);

        for (int i = 0; i < items.length; i++) {
            if (items[i].equals(selected)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    private void onContinue() {
        String raw = budgetInput.getText()
                .toString()
                .replaceAll("[^0-9]", "");

        if (raw.isEmpty() || Integer.parseInt(raw) <= 0) {
            budgetInput.setError("Enter your budget");
            budgetInput.requestFocus();
            return;
        }

        ProfileStore.prefs(this).edit()
                .putString(
                        ProfileStore.COUNTRY,
                        (String) countrySpinner.getSelectedItem()
                )
                .putString(
                        ProfileStore.LANGUAGE,
                        (String) languageSpinner.getSelectedItem()
                )
                .putInt(
                        ProfileStore.TRIP_BUDGET,
                        Integer.parseInt(raw)
                )
                .putString(
                        ProfileStore.TRIP_DURATION_STEP1,
                        (String) durationSpinner.getSelectedItem()
                )
                .putString(
                        ProfileStore.TRANSPORT_STEP1,
                        (String) transportSpinner.getSelectedItem()
                )
                .apply();

        if (ProfileNavigator.isEditMode(this)) {
            finish();
        } else {
            startActivity(
                    new Intent(this, CreateProfileSecondStepActivity.class)
            );
        }
    }
}
