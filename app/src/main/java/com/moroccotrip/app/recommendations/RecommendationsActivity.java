/**
 * MoroccoTrip
 *
 * @author Bilal Zouine Ikram Elkhauloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.recommendations;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.navigation.BottomNavigationManager;
import com.moroccotrip.app.trip.CreateTripActivity;
import com.moroccotrip.app.trip.TripRepository;
import com.moroccotrip.app.trip.TripSelection;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripDay;

public class RecommendationsActivity extends AppCompatActivity {

    private RecommendationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendations);

        BottomNavigationManager.setup(this, "recommendation");
        setupRecommendations();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Trips may have changed on another screen
        refreshButtons();
    }

    private void setupRecommendations() {
        adapter = new RecommendationAdapter(
                RecommendationRepository.getRecommendations(this),
                this::addToTrip);

        RecyclerView list = findViewById(R.id.rvRecommendations);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);
    }

    private void addToTrip(Place place) {
        Trip trip = TripRepository.getTripForNewPlaces();

        if (trip == null) {
            createTripWith(place);
            return;
        }

        TripDay day = TripRepository.addPlaceToTrip(this, trip, place);

        if (day == null) {
            showMessage(getString(R.string.recommendation_already_in_trip,
                    place.getName(), trip.getName()));
        } else {
            showMessage(getString(R.string.recommendation_added_to_trip,
                    place.getName(), trip.getName(), day.getDayNumber()));
        }

        refreshButtons();
    }

    /** No open trip: preselects the place and opens trip creation. */
    private void createTripWith(Place place) {
        TripSelection.add(this, place.getId());
        showMessage(getString(R.string.recommendation_create_trip, place.getName()));
        startActivity(new Intent(this, CreateTripActivity.class));
    }

    private void refreshButtons() {
        adapter.notifyDataSetChanged();
    }

    private void showMessage(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }
}