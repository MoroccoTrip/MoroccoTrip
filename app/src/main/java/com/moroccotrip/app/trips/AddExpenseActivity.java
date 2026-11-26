package com.moroccotrip.app.trips;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;

import java.util.Calendar;

public class AddExpenseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        String tripName = getIntent().getStringExtra("TRIP_NAME");
        if (tripName == null || tripName.isEmpty()) {
            tripName = "5 Days in Marrakech";
        }

        ImageButton btnBack = findViewById(R.id.btnBackExpense);
        btnBack.setOnClickListener(v -> finish());

        EditText etAmount = findViewById(R.id.etExpenseAmount);
        Spinner spCategory = findViewById(R.id.spExpenseCategory);
        EditText etDate = findViewById(R.id.etExpenseDate);
        EditText etDescription = findViewById(R.id.etExpenseDescription);
        TextView tvTripInfo = findViewById(R.id.tvExpenseTripInfo);
        MaterialButton btnAddExpense = findViewById(R.id.btnSaveExpense);

        tvTripInfo.setText("This expense will be added to " + tripName + ".");

        // Catégories dans la liste déroulante
        String[] categories = {"Food", "Transport", "Culture", "Shopping", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                categories
        );
        spCategory.setAdapter(adapter);

        // Sélecteur de date au clic
        etDate.setText("17 Nov 2026");
        etDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        String selected = dayOfMonth + "/" + (month + 1) + "/" + year;
                        etDate.setText(selected);
                    },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // Bouton Add Expense
        btnAddExpense.setOnClickListener(v -> {
            String amountText = etAmount.getText().toString().trim();
            if (amountText.isEmpty()) {
                amountText = "120";
            }
            String category = spCategory.getSelectedItem().toString();
            String description = etDescription.getText().toString().trim();
            if (description.isEmpty()) {
                description = "Lunch in the medina";
            }

            Toast.makeText(
                    this,
                    "Added " + amountText + " DH (" + category + " - " + description + ")",
                    Toast.LENGTH_SHORT
            ).show();
            finish();
        });
    }
}