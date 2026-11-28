package com.moroccotrip.app.destinations;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.place.PlaceAdapter;

import java.util.ArrayList;
import java.util.List;

public class PopularDestinationsActivity extends AppCompatActivity {

    private RecyclerView rvPopularDestinations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_popular_destinations);

        // Back arrow: returns to Home
        ImageButton btnBack = findViewById(R.id.btnBackPopular);
        btnBack.setOnClickListener(v -> finish());

        rvPopularDestinations = findViewById(R.id.rvPopularDestinations);
        rvPopularDestinations.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();

        // Places come from the shared PlaceRepository, best rated first
        List<Place> places = new ArrayList<>(PlaceRepository.getPopular(this));
        places.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));

        rvPopularDestinations.setAdapter(new PlaceAdapter(places));
    }
}
