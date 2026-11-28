package com.moroccotrip.app.destinations;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.place.PlaceAdapter;

import java.util.List;

public class ExploreDestinationsActivity extends AppCompatActivity {

    private RecyclerView rvExplore;
    private EditText etExploreSearch;
    private ChipGroup chipGroupFilters;
    private TextView tvExploreEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore_destinations);

        // Back arrow: returns to Home
        ImageButton btnBack = findViewById(R.id.btnBackExplore);
        btnBack.setOnClickListener(v -> finish());

        rvExplore = findViewById(R.id.rvExplore);
        etExploreSearch = findViewById(R.id.etExploreSearch);
        chipGroupFilters = findViewById(R.id.chipGroupFilters);
        tvExploreEmpty = findViewById(R.id.tvExploreEmpty);

        rvExplore.setLayoutManager(new LinearLayoutManager(this));

        // Search: the list updates while the user types
        etExploreSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                refreshList();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Filters: the list updates when a chip is selected
        chipGroupFilters.setOnCheckedStateChangeListener((group, checkedIds) -> refreshList());

        refreshList();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh so the favorite hearts are up to date after the details page
        refreshList();
    }

    private void refreshList() {
        String query = etExploreSearch.getText().toString();
        String type = currentType();

        // Data comes from the shared PlaceRepository
        List<Place> results = PlaceRepository.search(this,query, type);
        rvExplore.setAdapter(new PlaceAdapter(results));

        tvExploreEmpty.setVisibility(results.isEmpty()
                ? android.view.View.VISIBLE
                : android.view.View.GONE);
    }

    // null = all types
    private String currentType() {
        int id = chipGroupFilters.getCheckedChipId();
        if (id == R.id.chipPlaces) {
            return Place.TYPE_PLACE;
        } else if (id == R.id.chipActivities) {
            return Place.TYPE_ACTIVITY;
        } else if (id == R.id.chipCities) {
            return Place.TYPE_CITY;
        }
        return null;
    }
}