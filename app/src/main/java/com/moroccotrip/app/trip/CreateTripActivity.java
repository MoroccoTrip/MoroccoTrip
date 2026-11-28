/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.trip.model.Trip;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CreateTripActivity extends AppCompatActivity {

    private static final String[] DESTINATIONS = {
            "Marrakech", "Casablanca", "Chefchaouen",
            "Fes", "Merzouga", "Ouarzazate"
    };

    private static final int MAX_DAYS = 30;

    private EditText startDateInput;
    private EditText endDateInput;
    private EditText budgetInput;
    private Spinner destinationSpinner;
    private TextView selectedPlacesCount;
    private RecyclerView placesRecyclerView;
    private CreateTripPlaceAdapter placesAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_trip);

        startDateInput = findViewById(R.id.startDate);
        endDateInput = findViewById(R.id.endDate);
        budgetInput = findViewById(R.id.budget);
        destinationSpinner = findViewById(R.id.destinationSpinner);
        selectedPlacesCount = findViewById(R.id.selectedPlacesCount);
        placesRecyclerView = findViewById(R.id.placesRecyclerView);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationIcon(null);

        setupDestinations();
        fillSampleValues();
        setupPlaces();
        loadPlaces();

        findViewById(R.id.generateButton).setOnClickListener(v -> generateTrip());
    }

    private void setupDestinations() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, R.layout.item_spinner, DESTINATIONS
        );
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown);
        destinationSpinner.setAdapter(adapter);
    }

    private void fillSampleValues() {
        startDateInput.setText(TripDates.format(TripDates.fromToday(14)));
        endDateInput.setText(TripDates.format(TripDates.fromToday(18)));
        budgetInput.setText("3000");
    }

    private void setupPlaces() {
        placesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        placesAdapter = new CreateTripPlaceAdapter(this::updateSelectedPlacesCount);
        placesRecyclerView.setAdapter(placesAdapter);
    }

    private void loadPlaces() {
        List<Place> places = PlaceRepository.search(this, "", null);

        if (places == null) {
            places = new ArrayList<>();
        }

        placesAdapter.setPlaces(places);
        updateSelectedPlacesCount();
    }

    private void updateSelectedPlacesCount() {
        int count = TripSelection.getPlaces(this).size();
        selectedPlacesCount.setText(
                count + " place" + (count == 1 ? "" : "s") + " selected"
        );
    }

    private void generateTrip() {
        startDateInput.setError(null);
        endDateInput.setError(null);

        Date start = readDate(startDateInput);
        Date end = readDate(endDateInput);

        if (start == null || end == null) return;

        if (end.before(start)) {
            endDateInput.setError("End date is before start date");
            return;
        }

        List<String> dates = TripDates.range(start, end, MAX_DAYS + 1);

        if (dates.size() > MAX_DAYS) {
            endDateInput.setError(
                    "A trip can last " + MAX_DAYS + " days at most"
            );
            return;
        }

        Trip trip = TripRepository.createTrip(
                destinationSpinner.getSelectedItem().toString(),
                dates,
                TripFormats.parseAmount(textOf(budgetInput), 0),
                TripSelection.getPlaces(this)
        );

        TripSelection.clear();

        startActivity(TripDetailsActivity.newIntent(this, trip.getId()));
        finish();
    }

    private static Date readDate(EditText input) {
        Date date = TripDates.parse(textOf(input));

        if (date == null) {
            input.setError("Use a date like 12 Dec 2026");
        }

        return date;
    }

    private static String textOf(EditText input) {
        return input.getText().toString().trim();
    }
}
