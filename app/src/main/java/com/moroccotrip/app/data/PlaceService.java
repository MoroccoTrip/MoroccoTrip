package com.moroccotrip.app.data;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Reads and parses data.json. */
public final class PlaceService {

    public static final String FILE_NAME = "data.json";

    private PlaceService() {
    }

    // ============================================================
    // LOAD
    // ============================================================

    public static List<Place> loadPlaces(Context context)
            throws IOException, JSONException {

        JSONArray array = readRoot(context).getJSONArray("places");

        List<Place> places = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {

            Place place = parsePlace(context, array.getJSONObject(i));

            if (place != null) {
                places.add(place);
            }
        }

        return places;
    }

    public static List<String> loadPopularIds(Context context)
            throws IOException, JSONException {

        JSONArray array = readRoot(context).getJSONArray("popular");

        List<String> ids = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {
            ids.add(array.getString(i));
        }

        return ids;
    }

    // ============================================================
    // FILE
    // ============================================================

    private static JSONObject readRoot(Context context)
            throws IOException, JSONException {

        return new JSONObject(readAsset(context, FILE_NAME));
    }

    public static String readAsset(Context context, String fileName)
            throws IOException {

        StringBuilder builder = new StringBuilder();

        try (InputStream input = context.getAssets().open(fileName);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(input, StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        }

        return builder.toString();
    }

    // ============================================================
    // JSON -> PLACE
    // ============================================================

    private static Place parsePlace(Context context, JSONObject json) {

        try {

            Place.Builder builder = new Place.Builder(
                    json.getString("id"),
                    json.getString("name"),
                    json.getString("city"),
                    json.getString("type")
            );

            String tags = json.optString("tags", "");
            if (!tags.isEmpty()) {
                builder.tags(tags);
            }

            builder.rating(
                    json.optDouble("rating", 0.0),
                    json.optInt("reviewCount", 0)
            );

            if (!json.isNull("price")) {
                String price = json.optString("price", "");
                if (!price.isEmpty()) {
                    builder.price(price);
                }
            }

            String about = json.optString("about", "");
            if (!about.isEmpty()) {
                builder.about(about);
            }

            parseInfo(json, builder);
            parseCover(context, json, builder);
            parseGallery(context, json, builder);

            return builder.build();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void parseInfo(JSONObject json, Place.Builder builder) {

        JSONArray info = json.optJSONArray("info");

        if (info == null) {
            return;
        }

        List<String> lines = new ArrayList<>();

        for (int i = 0; i < info.length(); i++) {
            String value = info.optString(i, "");
            if (!value.isEmpty()) {
                lines.add(value);
            }
        }

        if (!lines.isEmpty()) {
            builder.info(lines.toArray(new String[0]));
        }
    }

    private static void parseCover(Context context, JSONObject json,
                                   Place.Builder builder) {

        int imageRes = getDrawableId(context, json.optString("image", ""));

        if (imageRes != 0) {
            builder.image(imageRes);
        }
    }

    private static void parseGallery(Context context, JSONObject json,
                                     Place.Builder builder) {

        JSONArray gallery = json.optJSONArray("gallery");

        if (gallery == null) {
            return;
        }

        List<Integer> ids = new ArrayList<>();

        for (int i = 0; i < gallery.length(); i++) {
            int imageRes = getDrawableId(context, gallery.optString(i, ""));
            if (imageRes != 0) {
                ids.add(imageRes);
            }
        }

        if (!ids.isEmpty()) {
            builder.gallery(ids.toArray(new Integer[0]));
        }
    }

    private static int getDrawableId(Context context, String name) {

        if (name.isEmpty()) {
            return 0;
        }

        return context.getResources().getIdentifier(
                name,
                "drawable",
                context.getPackageName()
        );
    }
}