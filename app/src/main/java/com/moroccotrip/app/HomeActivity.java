package com.moroccotrip.app;

import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;

public class HomeActivity extends AppCompatActivity {

    private EditText etSearch;
    private MaterialButton btnExploreDestinations;
    private TextView tvSeeAll;
    private LinearLayout itemMarrakech;
    private LinearLayout itemAgadir;
    private ShapeableImageView ivProfileAvatar;
    private BottomNavigationView bottomNavView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        etSearch = findViewById(R.id.etSearch);
        btnExploreDestinations = findViewById(R.id.btnExploreDestinations);
        tvSeeAll = findViewById(R.id.tvSeeAll);
        itemMarrakech = findViewById(R.id.itemMarrakech);
        itemAgadir = findViewById(R.id.itemAgadir);
        ivProfileAvatar = findViewById(R.id.ivProfileAvatar);
        bottomNavView = findViewById(R.id.bottomNavView);

        bottomNavView.setSelectedItemId(R.id.nav_home);

        etSearch.setOnEditorActionListener((textView, actionId, keyEvent) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                String query = etSearch.getText().toString().trim();
                if (!query.isEmpty()) {
                    Toast.makeText(this, "Search: " + query, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Enter a place, city, or activity", Toast.LENGTH_SHORT).show();
                }
                return true;
            }
            return false;
        });

        btnExploreDestinations.setOnClickListener(v ->
                Toast.makeText(this, "Explore destinations", Toast.LENGTH_SHORT).show()
        );

        tvSeeAll.setOnClickListener(v ->
                Toast.makeText(this, "See all destinations", Toast.LENGTH_SHORT).show()
        );

        itemMarrakech.setOnClickListener(v ->
                Toast.makeText(this, "Marrakech selected", Toast.LENGTH_SHORT).show()
        );

        itemAgadir.setOnClickListener(v ->
                Toast.makeText(this, "Agadir selected", Toast.LENGTH_SHORT).show()
        );

        ivProfileAvatar.setOnClickListener(v ->
                bottomNavView.setSelectedItemId(R.id.nav_profile)
        );

        bottomNavView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_trips) {
                Toast.makeText(this, "Trips", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_recommendations) {
                Toast.makeText(this, "Recommendations", Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.nav_profile) {
                Toast.makeText(this, "Profile", Toast.LENGTH_SHORT).show();
                return true;
            }
            return false;
        });
    }
}