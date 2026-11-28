/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.search;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.navigation.BottomNavigationManager;
import com.moroccotrip.app.place.PlaceAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchActivity extends AppCompatActivity {

    private static final int MAX_SUGGESTIONS = 5;

    // Views
    private EditText searchInput;
    private TextView resultsTitle;
    private RecyclerView resultsRecyclerView;
    private LinearLayout filterContainer;

    // This container is used for BOTH:
    //  - recent searches (when the input is empty)
    //  - suggestions (while the user is typing)
    private LinearLayout recentSearchContainer;

    // Adapter + data
    private PlaceAdapter placeAdapter;
    private final List<Place> allPlaces = new ArrayList<>();
    private final List<Place> filteredPlaces = new ArrayList<>();

    private SearchHistoryManager searchHistoryManager;
    private String selectedFilter = "Place";

    // =====================================================
    // LIFECYCLE
    // =====================================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        initViews();
        searchHistoryManager = new SearchHistoryManager(this);

        // Shared bottom navigation
        BottomNavigationManager.setup(this, "discover");


        loadData();
        setupRecyclerView();
        setupFilters();
        setupSearch();
        setupBackButton();

        refresh();
    }

    @Override
    protected void onResume() {
        super.onResume();
        placeAdapter.notifyDataSetChanged();   // hearts changed on the details screen
    }

    private void initViews() {
        searchInput = findViewById(R.id.searchInput);
        resultsTitle = findViewById(R.id.resultsTitle);
        resultsRecyclerView = findViewById(R.id.resultsRecyclerView);
        filterContainer = findViewById(R.id.filterContainer);
        recentSearchContainer = findViewById(R.id.recentSearchContainer);
    }

    // =====================================================
    // DATA
    // =====================================================

    private void loadData() {
        allPlaces.clear();
        allPlaces.addAll(PlaceRepository.getAll());   // same data as the details screens
    }

    private void setupRecyclerView() {
        placeAdapter = new PlaceAdapter(filteredPlaces);
        resultsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        resultsRecyclerView.setAdapter(placeAdapter);
    }

    // =====================================================
    // FILTER CHIPS
    // =====================================================

    private void setupFilters() {
        filterContainer.removeAllViews();

        String[] filters = {"Place", "Activity", "City"};

        for (String filter : filters) {
            TextView chip = new TextView(this);
            chip.setText(filter);
            chip.setTextSize(12);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(dp(14), 0, dp(14), 0);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.MATCH_PARENT);
            params.setMarginEnd(dp(8));
            chip.setLayoutParams(params);

            updateChipStyle(chip, filter);

            chip.setOnClickListener(v -> {
                selectedFilter = filter;
                updateAllChips();
                displayResults();
                renderChipsRow(); // suggestions depend on the filter
            });

            filterContainer.addView(chip);
        }
    }

    private void updateAllChips() {
        for (int i = 0; i < filterContainer.getChildCount(); i++) {
            TextView chip = (TextView) filterContainer.getChildAt(i);
            updateChipStyle(chip, chip.getText().toString());
        }
    }

    private void updateChipStyle(TextView chip, String filter) {
        if (filter.equals(selectedFilter)) {
            chip.setBackgroundResource(R.drawable.bg_chip_selected);
            chip.setTextColor(Color.WHITE);
        } else {
            chip.setBackgroundResource(R.drawable.bg_chip);
            chip.setTextColor(Color.parseColor("#173F63"));
        }
    }

    // =====================================================
    // SEARCH INPUT
    // =====================================================

    private void setupSearch() {
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                refresh();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        searchInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH
                    || actionId == EditorInfo.IME_ACTION_DONE) {

                saveCurrentQuery();
                hideKeyboard();
                return true;
            }
            return false;
        });
    }

    private void saveCurrentQuery() {
        String query = searchInput.getText().toString().trim();
        if (!query.isEmpty()) {
            searchHistoryManager.addSearch(query);
            renderChipsRow();
        }
    }

    /** Re-draw results + the chips row (recent or suggestions). */
    private void refresh() {
        displayResults();
        renderChipsRow();
    }

    // =====================================================
    // RECENT SEARCHES / SUGGESTIONS ROW
    // =====================================================

    private void renderChipsRow() {
        String query = currentQuery();

        if (query.isEmpty()) {
            showRecentSearches();
        } else {
            showSuggestions(query);
        }
    }

    private void showRecentSearches() {
        recentSearchContainer.removeAllViews();

        List<String> searches = searchHistoryManager.getSearches();

        if (searches.isEmpty()) {
            recentSearchContainer.setVisibility(View.GONE);
            return;
        }

        recentSearchContainer.setVisibility(View.VISIBLE);

        for (String search : searches) {
            recentSearchContainer.addView(createChip(
                    search,
                    true,
                    () -> applyQuery(search),
                    () -> {
                        searchHistoryManager.removeSearch(search);
                        showRecentSearches();
                    }));
        }
    }

    private void showSuggestions(String query) {
        recentSearchContainer.removeAllViews();

        List<String> suggestions = buildSuggestions(query);

        if (suggestions.isEmpty()) {
            recentSearchContainer.setVisibility(View.GONE);
            return;
        }

        recentSearchContainer.setVisibility(View.VISIBLE);

        for (String suggestion : suggestions) {
            recentSearchContainer.addView(createChip(
                    suggestion,
                    false,
                    () -> {
                        applyQuery(suggestion);
                        searchHistoryManager.addSearch(suggestion);
                        hideKeyboard();
                    },
                    null));
        }
    }

    /** Place names + cities that match the query (names starting with it come first). */
    private List<String> buildSuggestions(String query) {
        List<String> startsWith = new ArrayList<>();
        List<String> contains = new ArrayList<>();

        for (Place place : allPlaces) {
            addSuggestion(place.getName(), query, startsWith, contains);
            addSuggestion(place.getCity(), query, startsWith, contains);
        }

        List<String> result = new ArrayList<>(startsWith);
        for (String s : contains) {
            if (!containsIgnoreCase(result, s)) result.add(s);
        }

        return result.size() > MAX_SUGGESTIONS
                ? new ArrayList<>(result.subList(0, MAX_SUGGESTIONS))
                : result;
    }

    private void addSuggestion(String value, String query,
                               List<String> startsWith, List<String> contains) {
        if (value == null) return;

        String lower = value.toLowerCase(Locale.ROOT);

        // skip if identical to what the user already typed
        if (lower.equals(query)) return;

        if (lower.startsWith(query)) {
            if (!containsIgnoreCase(startsWith, value)) startsWith.add(value);
        } else if (lower.contains(query)) {
            if (!containsIgnoreCase(contains, value)) contains.add(value);
        }
    }

    private boolean containsIgnoreCase(List<String> list, String value) {
        for (String item : list) {
            if (item.equalsIgnoreCase(value)) return true;
        }
        return false;
    }

    private void applyQuery(String text) {
        searchInput.setText(text);                 // triggers TextWatcher -> refresh()
        searchInput.setSelection(searchInput.length());
    }

    // =====================================================
    // CHIP FACTORY (works for recent + suggestions)
    // =====================================================

    private LinearLayout createChip(String label,
                                    boolean removable,
                                    Runnable onClick,
                                    Runnable onRemove) {

        LinearLayout chip = new LinearLayout(this);
        chip.setOrientation(LinearLayout.HORIZONTAL);
        chip.setGravity(Gravity.CENTER_VERTICAL);
        chip.setBackgroundResource(R.drawable.bg_chip);
        chip.setPadding(dp(12), 0, removable ? dp(6) : dp(12), 0);

        LinearLayout.LayoutParams chipParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, dp(32));
        chipParams.setMarginEnd(dp(8));
        chip.setLayoutParams(chipParams);

        // Text
        TextView text = new TextView(this);
        text.setText(label);
        text.setTextSize(12);
        text.setTextColor(Color.parseColor("#173F63"));
        text.setSingleLine(true);
        text.setEllipsize(TextUtils.TruncateAt.END);
        text.setMaxWidth(dp(150));
        chip.addView(text);

        // Click on the whole chip
        chip.setOnClickListener(v -> onClick.run());

        // X button
        if (removable && onRemove != null) {
            ImageView close = new ImageView(this);
            close.setImageResource(R.drawable.ic_close);
            close.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            close.setPadding(dp(6), dp(6), dp(6), dp(6));
            close.setColorFilter(Color.parseColor("#FF0000"));
            text.setTypeface(null, android.graphics.Typeface.BOLD);
            close.setContentDescription("Remove " + label);
            close.setOnClickListener(v -> onRemove.run());

            chip.addView(close, new LinearLayout.LayoutParams(dp(26), dp(26)));
        }

        return chip;
    }

    // =====================================================
    // RESULTS
    // =====================================================

    private void displayResults() {
        String query = currentQuery();

        filteredPlaces.clear();
        filteredPlaces.addAll(PlaceRepository.search(query, selectedFilter));

        placeAdapter.notifyDataSetChanged();

        if (query.isEmpty()) {
            resultsTitle.setText("Recommended for you");
        } else if (filteredPlaces.isEmpty()) {
            resultsTitle.setText("No " + selectedFilter.toLowerCase(Locale.ROOT)
                    + " found for \"" + query + "\"");
        } else {
            resultsTitle.setText("Results for \"" + query + "\"");
        }
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private String currentQuery() {
        return searchInput.getText().toString().trim().toLowerCase(Locale.ROOT);
    }

    private String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                getResources().getDisplayMetrics());
    }

    private void hideKeyboard() {
        InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(searchInput.getWindowToken(), 0);
        }
        searchInput.clearFocus();
    }

    private void setupBackButton() {
        ImageButton backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
    }
}