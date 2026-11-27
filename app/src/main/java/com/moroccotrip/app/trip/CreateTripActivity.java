/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;

public class CreateTripActivity extends AppCompatActivity {
    private EditText tripName, startDate, endDate, budget;
    private Spinner destination;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_trip);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        tripName = findViewById(R.id.tripName);
        destination = findViewById(R.id.destinationSpinner);
        startDate = findViewById(R.id.startDate);
        endDate = findViewById(R.id.endDate);
        budget = findViewById(R.id.budget);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.item_spinner,
                new String[]{"Marrakech", "Casablanca", "Chefchaouen", "Fes", "Ouarzazate"});
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown);
        destination.setAdapter(adapter);

        tripName.setText("5 Days in Marrakech");
        startDate.setText("15 Nov 2026");
        endDate.setText("20 Nov 2026");
        budget.setText("3000");

        TextView generate = findViewById(R.id.generateButton);
        generate.setOnClickListener(v -> {
            String name = tripName.getText().toString().trim();
            if (name.isEmpty()) { tripName.setError("Enter a trip name"); return; }
            int amount;
            try { amount = Integer.parseInt(budget.getText().toString().replaceAll("[^0-9]", "")); }
            catch (Exception e) { amount = 0; }
            TripRepository.createTrip(name, destination.getSelectedItem().toString(),
                    startDate.getText().toString().trim(), endDate.getText().toString().trim(), amount);
            startActivity(new Intent(this, TripDetailsActivity.class));
        });
    }
}
