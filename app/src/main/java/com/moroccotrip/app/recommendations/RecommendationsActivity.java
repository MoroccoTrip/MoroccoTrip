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

        adapter = new RecommendationAdapter(
                RecommendationRepository.getRecommendations(), this::addToTrip);

        RecyclerView list = findViewById(R.id.rvRecommendations);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Trips may have changed, so refresh the "Added" buttons
        adapter.notifyDataSetChanged();
    }

    private void addToTrip(Place place) {
        Trip trip = TripRepository.getTripForNewPlaces();

        if (trip == null) {
            // No open trip: preselect the place and let the user create one
            TripSelection.add(place.getId());
            showMessage("Create a trip to add " + place.getName());
            startActivity(new Intent(this, CreateTripActivity.class));
            return;
        }

        TripDay day = TripRepository.addPlaceToTrip(trip, place);
        if (day == null) {
            showMessage(place.getName() + " is already in " + trip.getName());
            return;
        }

        showMessage(place.getName() + " added to " + trip.getName()
                + " (Day " + day.getDayNumber() + ")");
    }

    private void showMessage(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }
}