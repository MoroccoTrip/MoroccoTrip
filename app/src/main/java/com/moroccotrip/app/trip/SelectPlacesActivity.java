/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;

/** Explore screen used to pick the places of a new trip. */
public class SelectPlacesActivity extends AppCompatActivity {

    private LinearLayout placesContainer;
    private TextView doneButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_places);

        placesContainer = findViewById(R.id.placesContainer);
        doneButton = findViewById(R.id.doneButton);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
        doneButton.setOnClickListener(v -> finish());

        EditText search = findViewById(R.id.searchPlaces);
        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                showPlaces(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        showPlaces(search.getText().toString());
        updateDoneButton();
    }

    private void showPlaces(String query) {
        placesContainer.removeAllViews();
        for (Place place : PlaceRepository.search(this ,query, null)) {
            placesContainer.addView(createRow(place));
        }
    }

    private View createRow(Place place) {
        View row = PlaceRows.create(getLayoutInflater(), placesContainer, place);

        CheckBox check = row.findViewById(R.id.placeCheck);
        check.setVisibility(View.VISIBLE);
        check.setChecked(TripSelection.contains(place.getId()));

        row.setOnClickListener(v -> {
            if (TripSelection.contains(place.getId())) {
                TripSelection.remove(place.getId());
            } else {
                TripSelection.add(this ,place.getId());
            }
            check.setChecked(TripSelection.contains(place.getId()));
            updateDoneButton();
        });
        return row;
    }

    private void updateDoneButton() {
        doneButton.setText("Done (" + TripSelection.getPlaces(this).size() + " selected)");
    }
}
