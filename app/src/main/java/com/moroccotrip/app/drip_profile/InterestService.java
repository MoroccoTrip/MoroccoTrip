/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.content.Context;

import com.moroccotrip.app.data.PlaceService;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/** Reads the "interests" section of data.json. */
final class InterestService {

    private InterestService() {
    }

    static List<Interest> loadInterests(Context context)
            throws IOException, JSONException {

        JSONObject root = new JSONObject(
                PlaceService.readAsset(context, PlaceService.FILE_NAME));

        JSONArray array = root.getJSONArray("interests");

        List<Interest> interests = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {

            JSONObject json = array.getJSONObject(i);

            interests.add(new Interest(
                    json.getString("name"),
                    getDrawableId(context, json.getString("image")),
                    json.optBoolean("selected", false)));
        }

        return interests;
    }

    /** Returns 0 when the image does not exist. */
    private static int getDrawableId(Context context, String name) {
        return context.getResources().getIdentifier(
                name, "drawable", context.getPackageName());
    }
}
