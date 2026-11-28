/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Context;

import com.moroccotrip.app.data.PlaceService;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/** Reads the "trips" section of data.json. */
final class TripService {

    /** One trip as described in the JSON file. */
    static final class SampleTrip {
        String name;
        String destination;
        Date start;
        int dayCount;
        int budget;
        int spent;
        /** Place ids for each day, in day order. */
        final List<String[]> days = new ArrayList<>();
    }

    private TripService() {
    }

    static List<SampleTrip> loadSampleTrips(Context context)
            throws IOException, JSONException {

        JSONObject root = new JSONObject(
                PlaceService.readAsset(context, PlaceService.FILE_NAME));

        JSONArray array = root.getJSONArray("trips");

        List<SampleTrip> trips = new ArrayList<>();

        for (int i = 0; i < array.length(); i++) {

            SampleTrip trip = parseTrip(array.getJSONObject(i));

            // A trip with an unreadable date is skipped
            if (trip.start != null) {
                trips.add(trip);
            }
        }

        return trips;
    }

    private static SampleTrip parseTrip(JSONObject json) throws JSONException {

        SampleTrip trip = new SampleTrip();

        trip.name = json.getString("name");
        trip.destination = json.getString("destination");
        trip.start = parseStart(json);
        trip.dayCount = json.getInt("dayCount");
        trip.budget = json.getInt("budget");
        trip.spent = json.optInt("spent", 0);

        JSONArray days = json.getJSONArray("days");

        for (int i = 0; i < days.length(); i++) {
            trip.days.add(toStrings(days.getJSONArray(i)));
        }

        return trip;
    }

    /** "startInDays" is counted from today, "startDate" is a fixed date. */
    private static Date parseStart(JSONObject json) throws JSONException {

        if (json.has("startInDays")) {
            return TripDates.fromToday(json.getInt("startInDays"));
        }

        return TripDates.parse(json.getString("startDate"));
    }

    private static String[] toStrings(JSONArray array) throws JSONException {

        String[] values = new String[array.length()];

        for (int i = 0; i < values.length; i++) {
            values[i] = array.getString(i);
        }

        return values;
    }
}