package com.moroccotrip.app.data;

import android.content.Context;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** Keeps the places in memory and searches them. */
public final class PlaceRepository {

    private static final List<Place> ALL = new ArrayList<>();

    private static boolean loaded = false;

    private PlaceRepository() {
    }

    public static void load(Context context) {

        if (loaded) {
            return;
        }

        try {
            List<Place> places =
                    PlaceService.loadPlaces(context.getApplicationContext());

            ALL.clear();
            ALL.addAll(places);
            loaded = true;

        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    public static List<Place> getAll(Context context) {

        load(context);

        return Collections.unmodifiableList(ALL);
    }

    public static Place getById(Context context, String id) {

        load(context);

        for (Place place : ALL) {
            if (place.getId().equals(id)) {
                return place;
            }
        }

        return null;
    }

    public static Place getFirstOfType(Context context, String type) {

        load(context);

        for (Place place : ALL) {
            if (place.getType().equalsIgnoreCase(type)) {
                return place;
            }
        }

        return ALL.isEmpty() ? null : ALL.get(0);
    }

    public static List<Place> getPopular(Context context) {

        List<Place> result = new ArrayList<>();

        try {
            List<String> ids = PlaceService.loadPopularIds(
                    context.getApplicationContext());

            for (String id : ids) {

                Place place = getById(context, id);

                if (place != null) {
                    result.add(place);
                }
            }

        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }

        return result;
    }

    public static List<Place> search(Context context, String query, String type) {

        load(context);

        String q = lower(query).trim();

        List<Place> result = new ArrayList<>();

        for (Place place : ALL) {

            boolean matchesType = type == null
                    || place.getType().equalsIgnoreCase(type);

            boolean matchesQuery = q.isEmpty()
                    || lower(place.getName()).contains(q)
                    || lower(place.getCity()).contains(q)
                    || lower(place.getTags()).contains(q);

            if (matchesType && matchesQuery) {
                result.add(place);
            }
        }

        return result;
    }

    private static String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
}