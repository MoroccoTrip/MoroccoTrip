/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.data;

import com.moroccotrip.app.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * THE single source of truth for places / activities / cities.
 * Search list and details screens both read from here.
 *
 * Today: in-memory sample data.
 * Later: replace the body of getAll() with your API / Room database,
 * the rest of the app does not change.
 */
public final class PlaceRepository {

    private static final List<Place> ALL = new ArrayList<>();

    static {
        // ===================== SAMPLE DATA (remove later) =====================

        ALL.add(new Place.Builder("jemaa_el_fnaa", "Jemaa el-Fnaa", "Marrakech", Place.TYPE_PLACE)
                .tags("Culture · Market")
                .rating(4.7, 328)
                .price("Free entry")
                .about("The heart of Marrakech comes alive with storytellers, market stalls "
                        + "and the aromas of Moroccan cooking. Arrive before sunset to watch "
                        + "the square transform.")
                .info("Open daily · Most lively from 16:00",
                        "Allow 1–2 hours for your visit.")
                .image(R.drawable.jemaa_elfnaa)
                .gallery(R.drawable.jemaa_elfnaa, R.drawable.bahia_palace,
                        R.drawable.majorelle_garden, R.drawable.chefchaouen)
                .build());

        ALL.add(new Place.Builder("bahia_palace", "Bahia Palace", "Marrakech", Place.TYPE_PLACE)
                .tags("Culture · Palace")
                .rating(4.8, 516)
                .price("70 DH")
                .about("A 19th-century palace of painted ceilings, zellige tiles and quiet "
                        + "courtyards, built to be the greatest palace of its time.")
                .info("Open daily · 09:00 – 17:00", "Allow 1 hour for your visit.")
                .image(R.drawable.bahia_palace)
                .gallery(R.drawable.bahia_palace, R.drawable.jemaa_elfnaa)
                .build());

        ALL.add(new Place.Builder("majorelle_garden", "Majorelle Garden", "Marrakech", Place.TYPE_PLACE)
                .tags("Garden · Art")
                .rating(4.6, 721)
                .price("150 DH")
                .about("A cobalt-blue villa surrounded by cacti, bamboo and fountains, "
                        + "once the home of the painter Jacques Majorelle.")
                .info("Open daily · 08:00 – 18:00", "Go early to avoid the queues.")
                .image(R.drawable.majorelle_garden)
                .gallery(R.drawable.majorelle_garden, R.drawable.chefchaouen)
                .build());

        ALL.add(new Place.Builder("desert_quad_adventure", "Desert Quad Adventure",
                "Marrakech", Place.TYPE_ACTIVITY)
                .tags("Adventure · Desert")
                .rating(4.9, 156)
                .price("400 DH / person")
                .about("Ride a quad through the rocky desert outside Marrakech and finish "
                        + "with mint tea in a Berber camp.")
                .info("Duration: 3 hours", "Available times: 09:00 – 15:00")
                .image(R.drawable.jemaa_elfnaa)
                .build());

        ALL.add(new Place.Builder("desert_camel_experience", "Desert Camel Experience",
                "Merzouga", Place.TYPE_ACTIVITY)
                .tags("Adventure")
                .rating(4.9, 245)
                .price("250 DH / person")
                .about("Follow the dunes at sunset on a guided camel ride through Erg Chebbi. "
                        + "Pause for mint tea and wide-open views.")
                .info("Duration: 2 hours", "Available times: 09:00 – 16:30")
                // TODO: replace with your desert photos
                .image(R.drawable.majorelle_garden)
                .gallery(R.drawable.majorelle_garden, R.drawable.jemaa_elfnaa,
                        R.drawable.chefchaouen, R.drawable.bahia_palace)
                .build());

        ALL.add(new Place.Builder("chefchaouen", "Chefchaouen", "Chefchaouen", Place.TYPE_CITY)
                .tags("Blue City · Culture")
                .rating(4.9, 942)
                .about("The blue-washed mountain town of the Rif, made for slow walks "
                        + "through narrow lanes and long coffee breaks.")
                .info("Best visited: spring and autumn", "Allow 1–2 days.")
                .image(R.drawable.chefchaouen)
                .build());

        // =====================================================================
    }

    private PlaceRepository() {
    }

    // ---------- reading ----------

    public static List<Place> getAll() {
        return Collections.unmodifiableList(ALL);
    }

    /** Returns null when the id does not exist. */
    public static Place getById(String id) {
        if (id == null) return null;
        for (Place place : ALL) {
            if (place.getId().equals(id)) return place;
        }
        return null;
    }

    /** First item of a type (used as a fallback when a screen is opened without an id). */
    public static Place getFirstOfType(String type) {
        for (Place place : ALL) {
            if (place.getType().equalsIgnoreCase(type)) return place;
        }
        return ALL.isEmpty() ? null : ALL.get(0);
    }

    /** Search by name / city / tags inside one type. Empty query = whole type. */
    public static List<Place> search(String query, String type) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        List<Place> result = new ArrayList<>();

        for (Place place : ALL) {
            boolean matchesType = type == null || place.getType().equalsIgnoreCase(type);
            boolean matchesQuery = q.isEmpty()
                    || lower(place.getName()).contains(q)
                    || lower(place.getCity()).contains(q)
                    || lower(place.getTags()).contains(q);

            if (matchesType && matchesQuery) result.add(place);
        }
        return result;
    }

    private static String lower(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT);
    }
}
