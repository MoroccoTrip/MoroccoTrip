package com.moroccotrip.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.moroccotrip.app.destinations.ExploreDestinationsActivity;
import com.moroccotrip.app.destinations.PopularDestinationsActivity;
import com.moroccotrip.app.navigation.BottomNavigationManager;

public class HomeActivity extends AppCompatActivity {

    private EditText etSearch;
    private MaterialButton btnExploreDestinations;
    private TextView tvSeeAll;
    private LinearLayout itemMarrakech;
    private LinearLayout itemAgadir;
    private ShapeableImageView ivProfileAvatar;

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

        // Shared bottom navigation
        BottomNavigationManager.setup(this, "home");

        etSearch.setOnEditorActionListener((textView, actionId, keyEvent) -> {

            if (actionId == EditorInfo.IME_ACTION_SEARCH) {

                String query = etSearch.getText().toString().trim();

                if (!query.isEmpty()) {
                    Toast.makeText(
                            this,
                            "Search: " + query,
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    Toast.makeText(
                            this,
                            "Enter a place, city, or activity",
                            Toast.LENGTH_SHORT
                    ).show();
                }

                return true;
            }

            return false;
        });

        // Explore destinations: opens the Explore destinations page
        btnExploreDestinations.setOnClickListener(v ->
                startActivity(new Intent(this, ExploreDestinationsActivity.class))
        );

        // See all: opens the Popular destinations page
        tvSeeAll.setOnClickListener(v ->
                startActivity(new Intent(this, PopularDestinationsActivity.class))
        );

        itemMarrakech.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        "Marrakech selected",
                        Toast.LENGTH_SHORT
                ).show()
        );

        itemAgadir.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        "Agadir selected",
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Profile avatar
        ivProfileAvatar.setOnClickListener(v ->
                BottomNavigationManager.navigate(this, "profile")
        );
    }
}