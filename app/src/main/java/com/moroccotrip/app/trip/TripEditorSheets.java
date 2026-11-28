/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.FrameLayout;
import android.widget.TimePicker;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.app.TimePickerDialog;

import androidx.appcompat.app.AlertDialog;
import androidx.core.widget.NestedScrollView;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

import java.util.List;

/** Bottom sheets and confirmation dialogs used to edit a trip. */
public final class TripEditorSheets {
    private TripEditorSheets() {}

    public static void editTrip(Context context, View anchor, Trip trip, Runnable onDone) {
        Sheet sheet = new Sheet(context, anchor, "Edit trip", onDone);
        EditText name = sheet.input("Trip name", trip.getName());
        EditText destination = sheet.input("Destination", trip.getDestination());
        EditText start = sheet.input("Start date", trip.getStartDate());
        EditText end = sheet.input("End date", trip.getEndDate());
        EditText budget = sheet.input("Budget (DH)", String.valueOf(trip.getBudget()));

        sheet.show("Save changes", () -> {
            int amount = TripFormats.parseAmount(textOf(budget), trip.getBudget());
            trip.updateInfo(textOf(name), textOf(destination), textOf(start), textOf(end), amount);
            return "Trip information updated";
        });
    }

    public static void addDay(Context context, View anchor, Trip trip, Runnable onDone) {
        Sheet sheet = new Sheet(context, anchor, "Add day", onDone);
        EditText date = sheet.input("Date", "");
        EditText title = sheet.input("Day title", "");

        sheet.show("Add day", () -> {
            if (textOf(title).isEmpty()) {
                title.setError("Enter a title");
                return null;
            }
            int number = trip.getDays().size() + 1;
            trip.addDay(new TripDay(number, textOf(date), textOf(title)));
            return "Day " + number + " added";
        });
    }

    public static void editDay(Context context, View anchor, TripDay day, Runnable onDone) {
        Sheet sheet = new Sheet(context, anchor, "Edit day", onDone);
        EditText date = sheet.input("Date", day.getDate());
        EditText title = sheet.input("Day title", day.getTitle());

        sheet.show("Save changes", () -> {
            day.updateInfo(textOf(date), textOf(title));
            return "Day updated";
        });
    }

    public static void addActivity(Context context, View anchor, TripDay day, Runnable onDone) {
        showActivitySheet(context, anchor, day, null, onDone);
    }

    public static void editActivity(Context context, View anchor, TripActivity activity, Runnable onDone) {
        showActivitySheet(context, anchor, null, activity, onDone);
    }

    /** Adds a new activity to targetDay when activity is null, otherwise edits activity. */
    private static void showActivitySheet(Context context, View anchor, TripDay targetDay,
                                          TripActivity activity, Runnable onDone) {
        boolean isNew = activity == null;

        Sheet sheet = new Sheet(context, anchor, isNew ? "Add activity" : "Edit activity", onDone);

        EditText title;
        EditText category;
        EditText time;
        EditText duration;
        EditText price;
        EditText location;
        EditText about;

        final int[] selectedImage = {
                isNew ? R.drawable.img_atlas_mountains : activity.getImageRes()
        };

        if (isNew) {
            sheet.add(label(context, "Choose a place or activity"));

            EditText search = new EditText(context);
            search.setHint("Search places and activities");
            search.setTextSize(13);
            search.setSingleLine(true);
            search.setPadding(dp(context, 12), dp(context, 8), dp(context, 12), dp(context, 8));
            search.setBackgroundResource(R.drawable.bg_input);
            LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(context, 48));
            searchParams.setMargins(0, 0, 0, dp(context, 8));
            search.setLayoutParams(searchParams);
            sheet.add(search);

            ScrollView selectorScroll = new ScrollView(context);
            selectorScroll.setFillViewport(true);
            selectorScroll.setVerticalScrollBarEnabled(false);
            selectorScroll.setNestedScrollingEnabled(true);
                        LinearLayout selectorContainer = new LinearLayout(context);
            selectorContainer.setOrientation(LinearLayout.VERTICAL);
            selectorScroll.addView(selectorContainer, new ScrollView.LayoutParams(
                    ScrollView.LayoutParams.MATCH_PARENT, ScrollView.LayoutParams.WRAP_CONTENT));

            LinearLayout.LayoutParams selectorParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(context, 150));
            selectorParams.setMargins(0, 0, 0, dp(context, 10));
            selectorScroll.setLayoutParams(selectorParams);
            sheet.add(selectorScroll);

            sheet.add(divider(context));
            sheet.add(label(context, "Activity details"));

            title = sheet.input("Activity name", "");
            category = sheet.input("Category", "Nature · Adventure");
            time = sheet.timeInput("Start time", "09:00");
            duration = sheet.input("Duration", "1 hour");
            price = sheet.moneyInput("Price", "0");
            location = sheet.input("Location", "");
            about = sheet.input("About", "");

            final EditText finalTitle = title;
            final EditText finalCategory = category;
            final EditText finalTime = time;
            final EditText finalDuration = duration;
            final EditText finalPrice = price;
            final EditText finalLocation = location;
            final EditText finalAbout = about;

            Runnable[] refresh = new Runnable[1];
            refresh[0] = () -> {
                selectorContainer.removeAllViews();
                String query = search.getText().toString().trim();
                List<Place> places = PlaceRepository.search(context , query, null);

                for (Place place : places) {
                    View row = createPlaceSelectorRow(context, place, selectorContainer);
                    row.setOnClickListener(v -> {
                        finalTitle.setText(place.getName());
                        finalCategory.setText(place.getType());
                        finalTime.setText("09:00");
                        finalDuration.setText(durationOf(place));
                        finalPrice.setText(String.valueOf(TripFormats.parseAmount(place.getPriceLabel(), 0)));
                        finalLocation.setText(place.getCity());
                        finalAbout.setText(place.getAbout());
                        selectedImage[0] = place.getImage();
                    });
                    selectorContainer.addView(row);
                }
            };

            search.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    refresh[0].run();
                }

                @Override
                public void afterTextChanged(Editable s) { }
            });

            refresh[0].run();
        } else {
            title = sheet.input("Activity name", activity.getTitle());
            category = sheet.input("Category", activity.getCategory());
            time = sheet.timeInput("Start time", activity.getTime());
            duration = sheet.input("Duration", activity.getDuration());
            price = sheet.moneyInput("Price", String.valueOf(activity.getPrice()));
            location = sheet.input("Location", activity.getLocation());
            about = sheet.input("About", activity.getAbout());
        }

        sheet.show(isNew ? "Add activity" : "Save changes", () -> {
            String name = textOf(title);
            if (name.isEmpty()) {
                title.setError("Enter an activity name");
                return null;
            }
            int amount = TripFormats.parseAmount(textOf(price), 0);

            if (isNew) {
                targetDay.addActivity(new TripActivity(
                        "activity_" + System.currentTimeMillis(), name,
                        textOf(category), textOf(time), textOf(duration),
                        amount, 0.0, 0,
                        textOf(location), textOf(about),
                        selectedImage[0]));
                return "Activity added";
            }

            activity.updateInfo(name, textOf(category), textOf(time), textOf(duration),
                    amount, textOf(location), textOf(about));
            return "Activity updated";
        });
    }

    private static View createPlaceSelectorRow(Context context, Place place, LinearLayout parent) {
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(context, 6), dp(context, 6), dp(context, 6), dp(context, 6));
        row.setBackgroundResource(R.drawable.bg_card);

        ImageView image = new ImageView(context);
        image.setImageResource(place.getImage());
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        image.setBackgroundResource(R.drawable.bg_image_rounded);
        image.setClipToOutline(true);
        row.addView(image, new LinearLayout.LayoutParams(dp(context, 52), dp(context, 52)));

        LinearLayout textContainer = new LinearLayout(context);
        textContainer.setOrientation(LinearLayout.VERTICAL);
        textContainer.setPadding(dp(context, 10), 0, dp(context, 4), 0);

        TextView name = new TextView(context);
        name.setText(place.getName());
        name.setTextSize(12);
        name.setTypeface(null, Typeface.BOLD);
        name.setTextColor(context.getColor(R.color.text));
        textContainer.addView(name);

        String price = place.getPriceLabel().isEmpty()
                ? ""
                : " · " + place.getPriceLabel();
        TextView meta = new TextView(context);
        meta.setText(place.getCity() + " · " + place.getType() + price);
        meta.setTextSize(9);
        meta.setTextColor(context.getColor(R.color.muted));
        LinearLayout.LayoutParams metaParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        metaParams.topMargin = dp(context, 3);
        textContainer.addView(meta, metaParams);

        row.addView(textContainer, new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        TextView arrow = new TextView(context);
        arrow.setText("›");
        arrow.setTextSize(20);
        arrow.setTextColor(context.getColor(R.color.primary));
        arrow.setGravity(Gravity.CENTER);
        row.addView(arrow, new LinearLayout.LayoutParams(dp(context, 24), dp(context, 40)));

        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(context, 64));
        rowParams.setMargins(0, 0, 0, dp(context, 6));
        row.setLayoutParams(rowParams);
        return row;
    }

    private static View divider(Context context) {
        View divider = new View(context);
        divider.setBackgroundColor(0xFFE2E5E9);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(context, 1));
        params.setMargins(0, dp(context, 2), 0, dp(context, 12));
        divider.setLayoutParams(params);
        return divider;
    }

    private static String durationOf(Place place) {
        for (String line : place.getInfoLines()) {
            if (line.startsWith("Duration: ")) {
                return line.substring("Duration: ".length());
            }
        }
        return "1 hour";
    }

    private static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    public static void moveActivity(Context context, View anchor, Trip trip, TripDay from,
                                    TripActivity activity, Runnable onDone) {
        String[] dayNames = new String[trip.getDays().size()];
        for (int i = 0; i < dayNames.length; i++) {
            TripDay day = trip.getDays().get(i);
            dayNames[i] = "Day " + day.getDayNumber() + " · " + day.getTitle();
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(context, android.R.layout.simple_spinner_item, dayNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        Spinner spinner = new Spinner(context);
        spinner.setAdapter(adapter);
        spinner.setSelection(trip.getDays().indexOf(from));

        Sheet sheet = new Sheet(context, anchor, "Move activity", onDone);
        sheet.add(label(context, "Move to day"));
        sheet.add(spinner);

        sheet.show("Move activity", () -> {
            TripDay target = trip.getDays().get(spinner.getSelectedItemPosition());
            if (target == from) {
                Toast.makeText(context, "Choose another day", Toast.LENGTH_SHORT).show();
                return null;
            }
            from.removeActivity(activity);
            target.addActivity(activity);
            return "Activity moved to Day " + target.getDayNumber();
        });
    }

    public static void confirmRemoveActivity(Context context, View anchor, TripDay day,
                                             TripActivity activity, Runnable onDone) {
        confirmRemoval(context, "Remove activity?",
                "Remove " + activity.getTitle() + " from this day?",
                () -> {
                    day.removeActivity(activity);
                    showMessage(anchor, "Activity removed");
                    onDone.run();
                });
    }

    public static void confirmRemoveDay(Context context, View anchor, Trip trip, TripDay day, Runnable onDone) {
        if (trip.getDays().size() <= 1) {
            Toast.makeText(context, "A trip needs at least one day", Toast.LENGTH_SHORT).show();
            return;
        }
        confirmRemoval(context, "Remove day?",
                "Remove Day " + day.getDayNumber() + " and all its activities?",
                () -> {
                    trip.removeDay(day);
                    showMessage(anchor, "Day removed");
                    onDone.run();
                });
    }

    private static void confirmRemoval(Context context, String title, String message, Runnable onConfirm) {
        new AlertDialog.Builder(context)
                .setTitle(title)
                .setMessage(message)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Remove", (dialog, which) -> onConfirm.run())
                .show();
    }

    private static TextView label(Context context, String text) {
        TextView view = new TextView(context);
        view.setText(text);
        view.setTypeface(null, Typeface.BOLD);
        return view;
    }

    private static String textOf(EditText input) {
        return input.getText().toString().trim();
    }

    private static void showMessage(View anchor, String text) {
        Snackbar.make(anchor, text, Snackbar.LENGTH_SHORT).show();
    }

    /** Validates and saves a sheet's fields. */
    private interface SubmitAction {
        /** Returns the confirmation message, or null to keep the sheet open. */
        String submit();
    }

    /** A bottom sheet made of a heading, some fields and one submit button. */
    private static final class Sheet {
        private final Context context;
        private final View anchor;
        private final Runnable onDone;
        private final BottomSheetDialog dialog;
        private final LinearLayout root;
        private final LinearLayout content;
        private final NestedScrollView sheetScroll;

        Sheet(Context context, View anchor, String title, Runnable onDone) {
            this.context = context;
            this.anchor = anchor;
            this.onDone = onDone;
            this.dialog = new BottomSheetDialog(context);

            root = new LinearLayout(context);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setBackgroundColor(context.getColor(android.R.color.white));

            // Fixed handle. It stays visible while the form below scrolls.
            View handle = new View(context);
            GradientDrawable handleBackground = new GradientDrawable();
            handleBackground.setColor(0xFFB7B9BE);
            handleBackground.setCornerRadius(dp(4));
            handle.setBackground(handleBackground);
            LinearLayout.LayoutParams handleParams = new LinearLayout.LayoutParams(
                    dp(42), dp(5));
            handleParams.gravity = Gravity.CENTER_HORIZONTAL;
            handleParams.setMargins(0, dp(8), 0, dp(10));
            root.addView(handle, handleParams);

            content = new LinearLayout(context);
            content.setOrientation(LinearLayout.VERTICAL);
            content.setPadding(dp(20), dp(0), dp(20), dp(24));

            sheetScroll = new NestedScrollView(context);
            sheetScroll.setFillViewport(true);
            sheetScroll.setClipToPadding(false);
            sheetScroll.setNestedScrollingEnabled(true);
            sheetScroll.addView(content, new NestedScrollView.LayoutParams(
                    NestedScrollView.LayoutParams.MATCH_PARENT,
                    NestedScrollView.LayoutParams.WRAP_CONTENT));
            root.addView(sheetScroll, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

            TextView heading = label(context, title);
            heading.setTextSize(18);
            heading.setTextColor(context.getColor(R.color.primary));
            heading.setPadding(0, 0, 0, dp(12));
            add(heading);
        }

        void add(View view) {
            content.addView(view);
        }

        EditText input(String hint, String value) {
            EditText input = new EditText(context);
            input.setHint(hint);
            input.setText(value);
            input.setTextSize(13);
            input.setSingleLine(false);
            input.setPadding(dp(12), dp(8), dp(12), dp(8));
            input.setBackgroundResource(R.drawable.bg_input);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(48));
            params.setMargins(0, 0, 0, dp(10));
            input.setLayoutParams(params);

            add(input);
            return input;
        }

        EditText timeInput(String hint, String value) {
            EditText input = input(hint, value);
            input.setFocusable(false);
            input.setClickable(true);
            input.setCursorVisible(false);
            input.setOnClickListener(v -> {
                String current = textOf(input);
                int hour = 9;
                int minute = 0;
                try {
                    String[] parts = current.split(":");
                    if (parts.length == 2) {
                        hour = Integer.parseInt(parts[0]);
                        minute = Integer.parseInt(parts[1]);
                    }
                } catch (NumberFormatException ignored) {
                    // Keep the default time when the current value is invalid.
                }

                new TimePickerDialog(context, (TimePicker view, int selectedHour, int selectedMinute) ->
                        input.setText(String.format(java.util.Locale.US, "%02d:%02d", selectedHour, selectedMinute)),
                        hour, minute, true).show();
            });
            return input;
        }

        EditText moneyInput(String hint, String value) {
            EditText input = new EditText(context);
            input.setHint(hint);
            input.setText(value);
            input.setTextSize(13);
            input.setSingleLine(true);
            input.setPadding(dp(12), dp(8), dp(48), dp(8));
            input.setBackgroundResource(R.drawable.bg_input);

            FrameLayout wrapper = new FrameLayout(context);
            LinearLayout.LayoutParams wrapperParams = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(48));
            wrapperParams.setMargins(0, 0, 0, dp(10));
            wrapper.setLayoutParams(wrapperParams);
            wrapper.addView(input, new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

            TextView currency = new TextView(context);
            currency.setText("DH");
            currency.setTextSize(13);
            currency.setTypeface(null, Typeface.BOLD);
            currency.setTextColor(context.getColor(R.color.muted));
            currency.setGravity(Gravity.CENTER);
            FrameLayout.LayoutParams currencyParams = new FrameLayout.LayoutParams(
                    dp(42), FrameLayout.LayoutParams.MATCH_PARENT, Gravity.END | Gravity.CENTER_VERTICAL);
            wrapper.addView(currency, currencyParams);

            add(wrapper);
            return input;
        }

        void show(String buttonText, SubmitAction action) {
            TextView button = new TextView(context);
            button.setText(buttonText);
            button.setTextColor(Color.WHITE);
            button.setTextSize(13);
            button.setGravity(Gravity.CENTER);
            button.setTypeface(null, Typeface.BOLD);
            button.setBackgroundResource(R.drawable.bg_primary_button);
            button.setLayoutParams(
                    new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, dp(50)));
            button.setOnClickListener(v -> {
                String confirmation = action.submit();
                if (confirmation == null) return;

                dialog.dismiss();
                showMessage(anchor, confirmation);
                onDone.run();
            });

            add(button);
            dialog.setContentView(root);
            dialog.show();

            // Keep the sheet at a fixed height. The trip screen behind it cannot move.

            dialog.setOnShowListener(d -> {
                BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) d;

                BottomSheetBehavior<?> behavior =
                        bottomSheetDialog.getBehavior();

                behavior.setDraggable(false);
                behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
            });


            sheetScroll.setNestedScrollingEnabled(true);
        }

        private int dp(int value) {
            return Math.round(value * context.getResources().getDisplayMetrics().density);
        }
    }
}
