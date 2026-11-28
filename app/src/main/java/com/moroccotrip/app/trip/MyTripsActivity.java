package com.moroccotrip.app.trip;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.navigation.BottomNavigationManager;
import com.moroccotrip.app.trip.model.Trip;

import java.util.List;

public class MyTripsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_trips);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Shared bottom navigation
        BottomNavigationManager.setup(this, "trips");

        findViewById(R.id.btnCreateTrip).setOnClickListener(v ->
                startActivity(new Intent(this, CreateTripActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Rebuilt every time so new and edited trips show up.
        showTrips(
                R.id.rvUpcomingTrips,
                R.id.tvNoUpcomingTrips,
                TripRepository.getUpcomingTrips(),
                "Planned"
        );

        showTrips(
                R.id.rvPastTrips,
                R.id.tvNoPastTrips,
                TripRepository.getPastTrips(),
                "Completed"
        );
    }

    private void showTrips(
            int listId,
            int emptyMessageId,
            List<Trip> trips,
            String status
    ) {
        findViewById(emptyMessageId).setVisibility(
                trips.isEmpty() ? View.VISIBLE : View.GONE
        );

        RecyclerView list = findViewById(listId);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(new TripAdapter(trips, status));
    }
}