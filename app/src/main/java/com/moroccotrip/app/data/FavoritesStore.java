/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.data;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

/**
 * Favorites shared by the list (heart on each card) and the details screens.
 * Uses the same SharedPreferences keys as the first version of the details
 * screens, so favorites already saved are kept.
 */
public final class FavoritesStore {

    private static final String PREFS = "favorites";
    private static final String KEY_IDS = "favorite_ids";

    private FavoritesStore() {
    }

    public static boolean isFavorite(Context context, String placeId) {
        return ids(context).contains(placeId);
    }

    /** Flips the favorite state and returns the NEW state. */
    public static boolean toggle(Context context, String placeId) {
        Set<String> ids = new HashSet<>(ids(context));
        boolean nowFavorite;

        if (ids.contains(placeId)) {
            ids.remove(placeId);
            nowFavorite = false;
        } else {
            ids.add(placeId);
            nowFavorite = true;
        }

        prefs(context).edit().putStringSet(KEY_IDS, ids).apply();
        return nowFavorite;
    }

    /** All favorite ids (for a future "Favorites" screen). */
    public static Set<String> getAll(Context context) {
        return new HashSet<>(ids(context));
    }

    private static Set<String> ids(Context context) {
        return prefs(context).getStringSet(KEY_IDS, new HashSet<String>());
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }
}
