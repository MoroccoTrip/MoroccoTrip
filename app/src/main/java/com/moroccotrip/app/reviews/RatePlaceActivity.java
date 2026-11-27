package com.moroccotrip.app.reviews;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

public class RatePlaceActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rate_place);

        TextView tvPlaceName = findViewById(R.id.tvPlaceName);
        TextView tvPlaceLocationType = findViewById(R.id.tvPlaceLocationType);
        RatingBar ratingBar = findViewById(R.id.ratingBarPlace);
        TextView tvTapToRate = findViewById(R.id.tvTapToRate);
        EditText etComment = findViewById(R.id.etExperienceComment);
        MaterialButton btnSubmit = findViewById(R.id.btnSubmitReview);

        String placeName = getIntent().getStringExtra("PLACE_NAME");
        String placeLocation = getIntent().getStringExtra("PLACE_LOCATION");
        String placeCategory = getIntent().getStringExtra("PLACE_CATEGORY");

        if (placeName != null && !placeName.isEmpty()) {
            tvPlaceName.setText(placeName);
        }

        if (placeLocation != null && !placeLocation.isEmpty()
                && placeCategory != null && !placeCategory.isEmpty()) {
            tvPlaceLocationType.setText(
                    getString(R.string.place_location_category, placeLocation, placeCategory)
            );
        }

        ImageButton btnBack = findViewById(R.id.btnBackRatePlace);
        btnBack.setOnClickListener(v -> finish());

        ratingBar.setOnRatingBarChangeListener((bar, rating, fromUser) -> {
            int stars = Math.round(rating);
            tvTapToRate.setText(getString(R.string.rated_stars_format, stars));
        });

        btnSubmit.setOnClickListener(v -> {
            int stars = Math.round(ratingBar.getRating());
            if (stars < 1) {
                Toast.makeText(this, "Please select a star rating", Toast.LENGTH_SHORT).show();
                return;
            }

            String comment = etComment.getText().toString().trim();
            String msg = getString(R.string.review_submitted_format, stars);
            if (!comment.isEmpty()) {
                msg = msg + " - " + comment;
            }
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}