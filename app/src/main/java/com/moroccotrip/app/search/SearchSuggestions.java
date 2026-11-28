/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.search;

import com.moroccotrip.app.data.Place;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Builds search suggestions from place names and cities. */
final class SearchSuggestions {

    private static final int MAX_SUGGESTIONS = 5;

    private SearchSuggestions() {
    }

    /**
     * @param query lowercase text typed by the user
     * @return matching values, those starting with the query first
     */
    static List<String> build(List<Place> places, String query) {
        // The lowercase key removes duplicates such as repeated city names
        Map<String, String> startsWith = new LinkedHashMap<>();
        Map<String, String> contains = new LinkedHashMap<>();

        for (Place place : places) {
            add(place.getName(), query, startsWith, contains);
            add(place.getCity(), query, startsWith, contains);
        }

        List<String> result = new ArrayList<>(startsWith.values());
        result.addAll(contains.values());

        return result.subList(0, Math.min(result.size(), MAX_SUGGESTIONS));
    }

    private static void add(String value, String query,
                            Map<String, String> startsWith,
                            Map<String, String> contains) {
        if (value == null) return;

        String lower = value.toLowerCase(Locale.ROOT);

        // Skip what the user has already typed in full
        if (lower.equals(query)) return;

        if (lower.startsWith(query)) {
            startsWith.put(lower, value);
        } else if (lower.contains(query)) {
            contains.put(lower, value);
        }
    }
}