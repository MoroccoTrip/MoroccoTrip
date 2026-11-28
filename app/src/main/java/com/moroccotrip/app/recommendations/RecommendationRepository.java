/**
 * MoroccoTrip
 *
 * @author Bilal Zouine Ikram Elkhauloufi
 * @project MoroccoTrip
 */

package com.moroccotrip.app.recommendations;

import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;

import java.util.ArrayList;
import java.util.List;

/** Fake recommendations built on the places of PlaceRepository. */
final class RecommendationRepository {

    private RecommendationRepository() {}

    static List<RecommendationItem> getRecommendations() {
        List<RecommendationItem> items = new ArrayList<>();
        add(items, "jemaa_el_fnaa", 92, "Matches your interest in culture and fits your budget.");
        add(items, "majorelle_garden", 89, "Great fit if you like gardens and art.");
        add(items, "desert_camel_experience", 86, "A calm desert adventure at sunset.");
        add(items, "bahia_palace", 84, "Highlights Moroccan architecture within your budget.");
        add(items, "chefchaouen", 82, "Ideal for slow walks and mountain views.");
        add(items, "desert_quad_adventure", 80, "For travellers who want some action.");
        return items;
    }

    private static void add(List<RecommendationItem> items, String placeId,
                            int matchPercent, String reason) {
        Place place = PlaceRepository.getById(placeId);
        if (place != null) items.add(new RecommendationItem(place, matchPercent, reason));
    }
}