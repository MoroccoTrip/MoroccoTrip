package com.moroccotrip.app.trips;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.moroccotrip.app.R;

import java.util.ArrayList;
import java.util.List;

public class MyTripsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_trips);

        MaterialButton btnCreateTrip = findViewById(R.id.btnCreateTrip);
        btnCreateTrip.setOnClickListener(v -> Toast.makeText(
                this,
                "Create Trip clicked",
                Toast.LENGTH_SHORT
        ).show());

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

