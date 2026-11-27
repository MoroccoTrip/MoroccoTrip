package com.moroccotrip.app.trips;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.moroccotrip.app.HomeActivity;
import com.moroccotrip.app.R;
import com.moroccotrip.app.drip_profile.ProfileSummaryActivity;
import com.moroccotrip.app.recommendations.RecommendationsActivity;
import com.moroccotrip.app.trip.CreateTripActivity;

import java.util.ArrayList;
import java.util.List;

public class MyTripsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_trips);

        // Create Trip button: opens the Create Trip page
        MaterialButton btnCreateTrip = findViewById(R.id.btnCreateTrip);
        btnCreateTrip.setOnClickListener(v ->
                startActivity(new Intent(this, CreateTripActivity.class))
        );

        // Bottom bar: Home, Trips, Recommendations, Profile
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.inflateMenu(R.menu.bottom_nav_home);
        bottomNav.setSelectedItemId(R.id.nav_trips);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
            } else if (id == R.id.nav_recommendations) {
                startActivity(new Intent(this, RecommendationsActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileSummaryActivity.class));
            }
            return true;
        });

        MaterialCardView cardUpcomingTrip = findViewById(R.id.cardUpcomingTrip);
        MaterialCardView cardNextAdventure = findViewById(R.id.cardNextAdventure);
        if (cardUpcomingTrip != null) {
            cardUpcomingTrip.setVisibility(View.GONE);
        }
        if (cardNextAdventure != null) {
            cardNextAdventure.setVisibility(View.GONE);
        }

        RecyclerView rvTrips = findViewById(R.id.rvTrips);
        rvTrips.setLayoutManager(new LinearLayoutManager(this));

        List<TripItem> tripsList = new ArrayList<>();
        tripsList.add(new TripItem(
                "5 Days in Marrakech",
                "15–20 Nov · Marrakech",
                "3,000 DH · 8 activities",
                "Planned",
                35,
                R.drawable.culture1
        ));
        tripsList.add(new TripItem(
                "Sahara Desert Escape",
                "Merzouga · Nature & Dunes",
                "2,200 DH · 5 activities",
                "Idea",
                15,
                R.drawable.sahara_desert
        ));

        rvTrips.setAdapter(new TripAdapter(tripsList));
    }
}