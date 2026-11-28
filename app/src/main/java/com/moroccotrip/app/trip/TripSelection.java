package com.moroccotrip.app.trip;

import android.content.Context;

import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Places picked in Explore for the trip being created.
 * Any screen can call TripSelection.add(placeId).
 */
public final class TripSelection {
    private static final Set<String> PLACE_IDS = new LinkedHashSet<>();

    private TripSelection() {}

    /** Returns false when the place is unknown or already selected. */
    public static boolean add(Context context ,String placeId) {
        return PlaceRepository.getById(context ,placeId) != null && PLACE_IDS.add(placeId);
    }

    public static void remove(String placeId) {
        PLACE_IDS.remove(placeId);
    }

    public static boolean contains(String placeId) {
        return PLACE_IDS.contains(placeId);
    }

    /** Selected places, in the order they were added. */
    public static List<Place> getPlaces(Context context) {
        List<Place> places = new ArrayList<>();
        for (String id : PLACE_IDS) places.add(PlaceRepository.getById(context, id));
        return places;
    }

    public static void clear() {
        PLACE_IDS.clear();
    }
}
