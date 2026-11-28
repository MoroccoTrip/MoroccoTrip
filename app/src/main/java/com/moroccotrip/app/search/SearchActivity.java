/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.search;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.navigation.BottomNavigationManager;
import com.moroccotrip.app.place.PlaceAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchActivity extends AppCompatActivity {

    /** Optional text to search for when the screen opens. */
    public static final String EXTRA_QUERY = "extra_query";

    private EditText searchInput;
    private TextView resultsTitle;
    private LinearLayout filterContainer;

    /** Shows recent searches when the input is empty, suggestions otherwise. */
    private LinearLayout chipsContainer;

    private final List<Place> results = new ArrayList<>();
    private PlaceAdapter placeAdapter;

    private SearchHistoryManager history;
    private SearchChipFactory chipFactory;
    private SearchFilter selectedFilter = SearchFilter.ALL;

    // =====================================================
    // LIFECYCLE
    // =====================================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        history = new SearchHistoryManager(this);
        chipFactory = new SearchChipFactory(this);

        BottomNavigationManager.setup(this, "discover");

        initViews();
        setupResultsList();
        setupFilters();
        setupSearchInput();

        refresh();
        applyInitialQuery();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Hearts may have changed on the details screen
        placeAdapter.notifyDataSetChanged();
    }

    // =====================================================
    // SETUP
    // =====================================================

    private void initViews() {
        searchInput = findViewById(R.id.searchInput);
        resultsTitle = findViewById(R.id.resultsTitle);
        filterContainer = findViewById(R.id.filterContainer);
        chipsContainer = findViewById(R.id.recentSearchContainer);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupResultsList() {
        placeAdapter = new PlaceAdapter(results);

        RecyclerView list = findViewById(R.id.resultsRecyclerView);
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(placeAdapter);
    }

    private void setupFilters() {
        filterContainer.removeAllViews();

        for (SearchFilter filter : SearchFilter.values()) {
            TextView chip = chipFactory.createFilterChip(getString(filter.label));
            chip.setTag(filter);
            chip.setOnClickListener(v -> selectFilter(filter));
            filterContainer.addView(chip);
        }

        updateFilterStyles();
    }

    private void setupSearchInput() {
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
            if (actionId != EditorInfo.IME_ACTION_SEARCH
                    && actionId != EditorInfo.IME_ACTION_DONE) {
                return false;
            }
            saveSearch(typedText());
            hideKeyboard();
            return true;
        });
    }

    private void applyInitialQuery() {
        String query = getIntent().getStringExtra(EXTRA_QUERY);
        if (query != null) {
            applySearch(query);
            saveSearch(query);
            showChips();
        }
    }

    // =====================================================
    // ACTIONS
    // =====================================================

    private void selectFilter(SearchFilter filter) {
        selectedFilter = filter;
        updateFilterStyles();
        refresh();
    }

    private void applySearch(String text) {
        searchInput.setText(text); // the TextWatcher calls refresh()
        searchInput.setSelection(searchInput.length());
    }

    private void saveSearch(String text) {
        if (!text.isEmpty()) {
            history.addSearch(text);
        }
    }

    private void removeRecentSearch(String text) {
        history.removeSearch(text);
        showChips();
    }

    // =====================================================
    // DISPLAY
    // =====================================================

    private void refresh() {
        showResults();
        showChips();
    }

    private void updateFilterStyles() {
        for (int i = 0; i < filterContainer.getChildCount(); i++) {
            TextView chip = (TextView) filterContainer.getChildAt(i);
            chipFactory.setSelected(chip, chip.getTag() == selectedFilter);
        }
    }

    private void showResults() {
        String query = typedText();

        results.clear();
        results.addAll(PlaceRepository.search(this, query, selectedFilter.type));
        placeAdapter.notifyDataSetChanged();

        if (query.isEmpty()) {
            resultsTitle.setText(R.string.search_recommended);
        } else if (results.isEmpty()) {
            resultsTitle.setText(getString(R.string.search_no_results,
                    getString(selectedFilter.noun), query));
        } else {
            resultsTitle.setText(getString(R.string.search_results, query));
        }
    }

    private void showChips() {
        chipsContainer.removeAllViews();

        String query = typedText().toLowerCase(Locale.ROOT);

        if (query.isEmpty()) {
            addRecentSearchChips();
        } else {
            addSuggestionChips(query);
        }

        chipsContainer.setVisibility(
                chipsContainer.getChildCount() == 0 ? View.GONE : View.VISIBLE);
    }

    private void addRecentSearchChips() {
        for (String search : history.getSearches()) {
            chipsContainer.addView(chipFactory.createRecentChip(
                    search,
                    () -> applySearch(search),
                    () -> removeRecentSearch(search)));
        }
    }

    private void addSuggestionChips(String query) {
        // Only places of the selected filter are suggested
        List<Place> places = PlaceRepository.search(this, "", selectedFilter.type);

        for (String suggestion : SearchSuggestions.build(places, query)) {
            chipsContainer.addView(chipFactory.createSuggestionChip(
                    suggestion,
                    () -> {
                        applySearch(suggestion);
                        saveSearch(suggestion);
                        hideKeyboard();
                    }));
        }
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private String typedText() {
        return searchInput.getText().toString().trim();
    }

    private void hideKeyboard() {
        InputMethodManager manager =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (manager != null) {
            manager.hideSoftInputFromWindow(searchInput.getWindowToken(), 0);
        }
        searchInput.clearFocus();
    }
}