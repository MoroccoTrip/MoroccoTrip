package com.moroccotrip.app.recommendations;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;

import java.util.ArrayList;
import java.util.List;

public class RecommendationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recommendations);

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
