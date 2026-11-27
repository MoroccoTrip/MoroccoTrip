/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.search;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Stores recent searches: newest first, no duplicates (case-insensitive),
 * limited to MAX_ITEMS.
 */
public class SearchHistoryManager {

    private static final String PREFS_NAME = "search_history_prefs";
    private static final String KEY_SEARCHES = "recent_searches";
    private static final int MAX_ITEMS = 8;

    private final SharedPreferences prefs;

    public SearchHistoryManager(Context context) {
        prefs = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public List<String> getSearches() {
        List<String> result = new ArrayList<>();
        String json = prefs.getString(KEY_SEARCHES, "[]");

        try {
            JSONArray array = new JSONArray(json);
            for (int i = 0; i < array.length(); i++) {
                result.add(array.getString(i));
            }
        } catch (JSONException ignored) {
            // corrupted data -> return empty list
        }

        return result;
    }

    public void addSearch(String query) {
        if (query == null) return;

        String clean = query.trim();
        if (clean.isEmpty()) return;

        List<String> searches = getSearches();

        // remove duplicate (case-insensitive)
        for (int i = searches.size() - 1; i >= 0; i--) {
            if (searches.get(i).toLowerCase(Locale.ROOT)
                    .equals(clean.toLowerCase(Locale.ROOT))) {
                searches.remove(i);
            }
        }

        // newest first
        searches.add(0, clean);

        // limit size
        while (searches.size() > MAX_ITEMS) {
            searches.remove(searches.size() - 1);
        }

        save(searches);
    }

    public void removeSearch(String query) {
        List<String> searches = getSearches();
        searches.remove(query);
        save(searches);
    }

    public void clear() {
        prefs.edit().remove(KEY_SEARCHES).apply();
    }

    private void save(List<String> searches) {
        prefs.edit()
                .putString(KEY_SEARCHES, new JSONArray(searches).toString())
                .apply();
    }
}