/**
 * MoroccoTrip
 *
 * @author Bilal Zouine Ikram Elkhauloufi
 * @project MoroccoTrip
 */

package com.moroccotrip.app.recommendations;

import android.content.Context;

import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.data.PlaceService;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Loads the "recommendations" section of data.json. */
final class RecommendationService {

    private RecommendationService() {}

    static List<RecommendationItem> loadRecommendations(Context context)
            throws IOException, JSONException {

        JSONObject root = new JSONObject(
                PlaceService.readAsset(context, PlaceService.FILE_NAME));

        JSONArray array = root.getJSONArray("recommendations");

        List<RecommendationItem> items = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {

            JSONObject json = array.getJSONObject(i);

            Place place = PlaceRepository.getById(
                    context, json.getString("placeId"));

            if (place != null) {
                items.add(new RecommendationItem(
                        place,
                        json.optInt("matchPercent", 0),
                        json.optString("reason", "")));
            }
        }

        return items;
    }
}