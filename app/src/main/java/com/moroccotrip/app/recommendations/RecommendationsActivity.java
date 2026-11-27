package com.moroccotrip.app.recommendations;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.moroccotrip.app.HomeActivity;
import com.moroccotrip.app.R;
import com.moroccotrip.app.drip_profile.ProfileSummaryActivity;
import com.moroccotrip.app.trips.MyTripsActivity;

import java.util.ArrayList;
import java.util.List;

public class RecommendationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendations);

        // Bottom bar: Home, Trips, Recommendations, Profile
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);
        bottomNav.inflateMenu(R.menu.bottom_nav_home);
        bottomNav.setSelectedItemId(R.id.nav_recommendations);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
            } else if (id == R.id.nav_trips) {
                startActivity(new Intent(this, MyTripsActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileSummaryActivity.class));
            }
            return true;
        });

        RecyclerView rvRecommendations = findViewById(R.id.rvRecommendations);
        rvRecommendations.setLayoutManager(new LinearLayoutManager(this));

        List<RecommendationItem> list = new ArrayList<>();
        list.add(new RecommendationItem(
                "Jemaa el-Fnaa",
                "Marrakech · Culture · Market",
                "★ 4.7 (328 reviews)",
                "92% match for you",
                "Matches your interest in culture and fits your budget.",
                "Free entry",
                R.drawable.culture1
        ));
        list.add(new RecommendationItem(
                "Atlas Mountains Trail",
                "Imlil · Nature · Hiking",
                "★ 4.8 (215 reviews)",
                "89% match for you",
                "Great fit for your nature preference and car travel.",
                "250 DH",
                R.drawable.nature1
        ));
        list.add(new RecommendationItem(
                "Historic Medina Walk",
                "Fes · Culture · Heritage",
                "★ 4.6 (184 reviews)",
                "86% match for you",
                "Highlights cultural landmarks within your trip budget.",
                "120 DH",
                R.drawable.culture2
        ));
        list.add(new RecommendationItem(
                "Ourika Valley",
                "Marrakech Region · Nature · Scenery",
                "★ 4.7 (142 reviews)",
                "84% match for you",
                "Easy road trip by car with scenic nature stops.",
                "180 DH",
                R.drawable.nature2
        ));

        rvRecommendations.setAdapter(new RecommendationAdapter(list));
    }
}