/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public final class TripEditorSheets {
    private TripEditorSheets() {}

    public interface Callback { void run(); }

    public static void editTrip(Context context, View anchor, Trip trip, Callback callback) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        LinearLayout box = content(context); box.addView(heading(context, "Edit trip"), 0);
        EditText name = input(context, "Trip name", trip.getName());
        EditText destination = input(context, "Destination", trip.getDestination());
        EditText start = input(context, "Start date", trip.getStartDate());
        EditText end = input(context, "End date", trip.getEndDate());
        EditText budget = input(context, "Budget (DH)", String.valueOf(trip.getBudget()));
        add(box, name); add(box, destination); add(box, start); add(box, end); add(box, budget);
        TextView save = button(context, "Save changes");
        box.addView(save);
        save.setOnClickListener(v -> {
            int amount = parseInt(budget.getText().toString(), trip.getBudget());
            trip.updateInfo(name.getText().toString().trim(), destination.getText().toString().trim(),
                    start.getText().toString().trim(), end.getText().toString().trim(), amount);
            dialog.dismiss();
            message(anchor, "Trip information updated");
            callback.run();
        });
        dialog.setContentView(box);
        dialog.show();
    }

    public static void addDay(Context context, View anchor, Trip trip, Callback callback) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        LinearLayout box = content(context); box.addView(heading(context, "Add day"), 0);
        EditText date = input(context, "Date", "");
        EditText title = input(context, "Day title", "");
        add(box, date); add(box, title);
        TextView save = button(context, "Add day"); box.addView(save);
        save.setOnClickListener(v -> {
            String t = title.getText().toString().trim();
            if (t.isEmpty()) { title.setError("Enter a title"); return; }
            int n = trip.getDays().size() + 1;
            trip.addDay(new TripDay(n, date.getText().toString().trim(), t));
            dialog.dismiss(); message(anchor, "Day " + n + " added"); callback.run();
        });
        dialog.setContentView(box); dialog.show();
    }

    public static void editDay(Context context, View anchor, TripDay day, Callback callback) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        LinearLayout box = content(context); box.addView(heading(context, "Edit day"), 0);
        EditText date = input(context, "Date", day.getDate());
        EditText title = input(context, "Day title", day.getTitle());
        add(box, date); add(box, title);
        TextView save = button(context, "Save changes"); box.addView(save);
        save.setOnClickListener(v -> {
            day.updateInfo(date.getText().toString().trim(), title.getText().toString().trim());
            dialog.dismiss(); message(anchor, "Day updated"); callback.run();
        });
        dialog.setContentView(box); dialog.show();
    }

    public static void addActivity(Context context, View anchor, TripDay day, Callback callback) {
        editActivity(context, anchor, day, null, callback);
    }

    public static void editActivity(Context context, View anchor, TripDay day, TripActivity activity, Callback callback) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        LinearLayout box = content(context); box.addView(heading(context, activity == null ? "Add activity" : "Edit activity"), 0);
        EditText title = input(context, "Activity name", activity == null ? "" : activity.getTitle());
        EditText category = input(context, "Category", activity == null ? "Nature · Adventure" : activity.getCategory());
        EditText time = input(context, "Start time", activity == null ? "09:00" : activity.getTime());
        EditText duration = input(context, "Duration", activity == null ? "1 hour" : activity.getDuration());
        EditText price = input(context, "Price (DH)", activity == null ? "0" : String.valueOf(activity.getPrice()));
        EditText location = input(context, "Location", activity == null ? "" : activity.getLocation());
        EditText about = input(context, "About", activity == null ? "" : activity.getAbout());
        add(box, title); add(box, category); add(box, time); add(box, duration); add(box, price); add(box, location); add(box, about);
        TextView save = button(context, activity == null ? "Add activity" : "Save changes"); box.addView(save);
        save.setOnClickListener(v -> {
            String name = title.getText().toString().trim();
            if (name.isEmpty()) { title.setError("Enter an activity name"); return; }
            int amount = parseInt(price.getText().toString(), 0);
            if (activity == null) {
                day.addActivity(new TripActivity(
                        "activity_" + System.currentTimeMillis(), name,
                        category.getText().toString().trim(), time.getText().toString().trim(),
                        duration.getText().toString().trim(), amount, 0.0, 0,
                        location.getText().toString().trim(), about.getText().toString().trim(),
                        R.drawable.img_atlas_mountains));
            } else {
                activity.updateInfo(name, category.getText().toString().trim(), time.getText().toString().trim(),
                        duration.getText().toString().trim(), amount, location.getText().toString().trim(),
                        about.getText().toString().trim());
            }
            dialog.dismiss(); message(anchor, activity == null ? "Activity added" : "Activity updated"); callback.run();
        });
        dialog.setContentView(box); dialog.show();
    }

    public static void moveActivity(Context context, View anchor, Trip trip, TripDay from, TripActivity activity, Callback callback) {
        BottomSheetDialog dialog = new BottomSheetDialog(context);
        LinearLayout box = content(context); box.addView(heading(context, "Move activity"), 0);
        TextView label = label(context, "Move to day"); box.addView(label);
        Spinner spinner = new Spinner(context);
        String[] days = new String[trip.getDays().size()];
        int selected = 0;
        for (int i = 0; i < trip.getDays().size(); i++) {
            TripDay d = trip.getDays().get(i);
            days[i] = "Day " + d.getDayNumber() + " · " + d.getTitle();
            if (d == from) selected = i;
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, days);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter); spinner.setSelection(selected); box.addView(spinner);
        TextView save = button(context, "Move activity"); box.addView(save);
        save.setOnClickListener(v -> {
            TripDay target = trip.getDays().get(spinner.getSelectedItemPosition());
            if (target != from) {
                from.removeActivity(activity);
                target.addActivity(activity);
                dialog.dismiss(); message(anchor, "Activity moved to Day " + target.getDayNumber()); callback.run();
            } else {
                Toast.makeText(context, "Choose another day", Toast.LENGTH_SHORT).show();
            }
        });
        dialog.setContentView(box); dialog.show();
    }

    public static void confirmRemoveActivity(Context context, View anchor, TripDay day, TripActivity activity, Callback callback) {
        new androidx.appcompat.app.AlertDialog.Builder(context)
                .setTitle("Remove activity?")
                .setMessage("Remove " + activity.getTitle() + " from this day?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Remove", (d, w) -> {
                    day.removeActivity(activity);
                    message(anchor, "Activity removed");
                    callback.run();
                }).show();
    }

    public static void confirmRemoveDay(Context context, View anchor, Trip trip, TripDay day, Callback callback) {
        if (trip.getDays().size() <= 1) {
            Toast.makeText(context, "A trip needs at least one day", Toast.LENGTH_SHORT).show();
            return;
        }
        new androidx.appcompat.app.AlertDialog.Builder(context)
                .setTitle("Remove day?")
                .setMessage("Remove Day " + day.getDayNumber() + " and all its activities?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Remove", (d, w) -> {
                    trip.removeDay(day);
                    for (int i = 0; i < trip.getDays().size(); i++) {
                        // Keep day numbering continuous after removal.
                        TripDay current = trip.getDays().get(i);
                        current.setDayNumber(i + 1);
                    }
                    message(anchor, "Day removed"); callback.run();
                }).show();
    }

    private static LinearLayout content(Context context) {
        LinearLayout box = new LinearLayout(context);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(context, 20), dp(context, 18), dp(context, 20), dp(context, 24));
        return box;
    }

    private static EditText input(Context context, String hint, String value) {
        EditText e = new EditText(context);
        e.setHint(hint);
        e.setText(value);
        e.setTextSize(13);
        e.setSingleLine(false);
        e.setPadding(dp(context, 12), dp(context, 8), dp(context, 12), dp(context, 8));
        e.setBackgroundResource(R.drawable.bg_input);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(context, 48));
        lp.setMargins(0, 0, 0, dp(context, 10));
        e.setLayoutParams(lp);
        return e;
    }

    private static TextView button(Context context, String text) {
        TextView b = new TextView(context);
        b.setText(text); b.setTextColor(Color.WHITE); b.setTextSize(13); b.setGravity(Gravity.CENTER); b.setTypeface(null, android.graphics.Typeface.BOLD);
        b.setBackgroundResource(R.drawable.bg_primary_button);
        b.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(context, 50)));
        return b;
    }

    private static TextView label(Context context, String text) {
        TextView t = new TextView(context); t.setText(text); t.setTypeface(null, android.graphics.Typeface.BOLD); return t;
    }

    private static TextView heading(Context context, String text) {
        TextView t = label(context, text);
        t.setTextSize(18);
        t.setTextColor(context.getColor(R.color.primary));
        t.setPadding(0, 0, 0, dp(context, 12));
        return t;
    }

    private static void add(LinearLayout box, View view) { box.addView(view); }

    private static int parseInt(String value, int fallback) {
        try { return Integer.parseInt(value.replaceAll("[^0-9]", "")); }
        catch (Exception ignored) { return fallback; }
    }

    private static void message(View anchor, String text) {
        Snackbar.make(anchor, text, Snackbar.LENGTH_SHORT).show();
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
