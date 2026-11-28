/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {

    private static final String[] CATEGORIES = {"Food", "Transport", "Culture", "Shopping", "Other"};
    private static final String DATE_PATTERN = "d MMM yyyy";

    private EditText amountInput;
    private EditText dateInput;
    private EditText descriptionInput;
    private Spinner categorySpinner;

    static Intent newIntent(Context context, String tripName) {
        return new Intent(context, AddExpenseActivity.class)
                .putExtra(ExpensesActivity.EXTRA_TRIP_NAME, tripName);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        amountInput = findViewById(R.id.etExpenseAmount);
        categorySpinner = findViewById(R.id.spExpenseCategory);
        dateInput = findViewById(R.id.etExpenseDate);
        descriptionInput = findViewById(R.id.etExpenseDescription);

        TextView tripInfo = findViewById(R.id.tvExpenseTripInfo);
        tripInfo.setText("This expense will be added to "
                + ExpensesActivity.tripNameFrom(getIntent()) + ".");

        setupCategories();

        dateInput.setText("17 Nov 2026");
        dateInput.setOnClickListener(v -> showDatePicker());

        findViewById(R.id.btnBackExpense).setOnClickListener(v -> finish());
        findViewById(R.id.btnSaveExpense).setOnClickListener(v -> saveExpense());
    }

    private void setupCategories() {
        categorySpinner.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, CATEGORIES));
    }

    private void showDatePicker() {
        Calendar today = Calendar.getInstance();
        new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    Calendar selected = Calendar.getInstance();
                    selected.set(year, month, dayOfMonth);
                    dateInput.setText(new SimpleDateFormat(DATE_PATTERN, Locale.US)
                            .format(selected.getTime()));
                },
                today.get(Calendar.YEAR),
                today.get(Calendar.MONTH),
                today.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    /** Only shows a confirmation for now: the expense is not stored yet. */
    private void saveExpense() {
        String amount = textOrDefault(amountInput, "120");
        String category = categorySpinner.getSelectedItem().toString();
        String description = textOrDefault(descriptionInput, "Lunch in the medina");

        Toast.makeText(
                this,
                "Added " + amount + " DH (" + category + " - " + description + ")",
                Toast.LENGTH_SHORT
        ).show();
        finish();
    }

    private static String textOrDefault(EditText input, String fallback) {
        String text = input.getText().toString().trim();
        return text.isEmpty() ? fallback : text;
    }
}
