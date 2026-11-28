/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */

package com.moroccotrip.app.recommendations;
import android.content.Context;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Recommendations loaded from data.json. */
public final class RecommendationRepository {

    private static final List<RecommendationItem> ITEMS = new ArrayList<>();

    private static boolean loaded = false;

    private RecommendationRepository() {}

    public static void load(Context context) {

        if (loaded) {
            return;
        }

        try {
            List<RecommendationItem> items =
                    RecommendationService.loadRecommendations(
                            context.getApplicationContext());

            ITEMS.clear();
            ITEMS.addAll(items);
            loaded = true;

        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    public static List<RecommendationItem> getRecommendations(Context context) {

        return Collections.unmodifiableList(ITEMS);
    }
}