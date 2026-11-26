package com.moroccotrip.app.trips;

import android.os.Bundle;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

public class TripActivityDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_activity_details);

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        String dayDate = getIntent().getStringExtra("DAY_DATE");
        String title = getIntent().getStringExtra("TITLE");
        String subtitle = getIntent().getStringExtra("SUBTITLE");
        String rating = getIntent().getStringExtra("RATING");
        String schedule = getIntent().getStringExtra("SCHEDULE");
        String priceLocation = getIntent().getStringExtra("PRICE_LOCATION");
        String description = getIntent().getStringExtra("DESCRIPTION");
        int imageResId = getIntent().getIntExtra("IMAGE_RES_ID", R.drawable.nature1);

        if (dayDate == null) dayDate = "Day 2 · 16 Nov 2026";
        if (title == null) title = "Atlas Mountains";
        if (subtitle == null) subtitle = "Nature · Adventure";
        if (rating == null) rating = "★ 4.8 (410 reviews)";
        if (schedule == null) schedule = "08:30–14:30 · 6 hours";
        if (priceLocation == null) priceLocation = "200 DH · Imlil, Atlas Mountains";
        if (description == null) {
            description = "A nature activity planned around your interests. Walk through mountain villages and stop for scenic viewpoints.";
        }

        ((TextView) findViewById(R.id.tvActivityDayDate)).setText(dayDate);
        ((TextView) findViewById(R.id.tvDetailTitle)).setText(title);
        ((TextView) findViewById(R.id.tvDetailSubtitle)).setText(subtitle);
        ((TextView) findViewById(R.id.tvDetailRating)).setText(rating);
        ((TextView) findViewById(R.id.tvDetailSchedule)).setText(schedule);
        ((TextView) findViewById(R.id.tvDetailPriceLocation)).setText(priceLocation);
        ((TextView) findViewById(R.id.tvDetailDescription)).setText(description);
        ((ImageView) findViewById(R.id.ivDetailPhoto)).setImageResource(imageResId);

        MaterialButton btnEdit = findViewById(R.id.btnEditActivity);
        final String finalTitle = title;
        btnEdit.setOnClickListener(v -> Toast.makeText(
                this,
                "Edit " + finalTitle,
                Toast.LENGTH_SHORT
        ).show());
    }
}
