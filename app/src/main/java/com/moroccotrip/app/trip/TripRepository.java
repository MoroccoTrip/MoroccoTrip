/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Context;

import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * In-memory storage for all trips. Sample trips come from data.json.
 * Trips created by the user are lost when the app process is closed.
 */
public final class TripRepository {
    static final String SAMPLE_TRIP_NAME = "5 Days in Marrakech";
    private static final String[] TIME_SLOTS = {"09:00", "11:30", "14:00", "16:30", "19:00"};
    private static final String DURATION_PREFIX = "Duration: ";

    private static final List<Trip> TRIPS = new ArrayList<>();
    private static Trip currentTrip;
    private static Trip lastCreatedTrip;
    private static int nextId = 1;
    private static boolean loaded = false;

    private TripRepository() {
    }

    /**
     * Loads the sample trips once. Call it when the app starts.
     */
    public static void load(Context context) {
        if (loaded) return;

        Context appContext = context.getApplicationContext();
        try {
            for (TripService.SampleTrip sample : TripService.loadSampleTrips(appContext)) {
                Trip trip = addSampleTrip(appContext, sample);
                if (currentTrip == null) currentTrip = trip;
            }
            loaded = true;
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    /**
     * The trip opened or created last.
     */
    public static Trip getCurrentTrip() {
        return currentTrip;
    }

    /**
     * Returns the trip with this id and makes it current. Unknown ids give the current trip.
     */
    public static Trip openTrip(String tripId) {
        for (Trip trip : TRIPS) {
            if (trip.getId().equals(tripId)) currentTrip = trip;
        }
        return currentTrip;
    }

    /**
     * Trips that have not ended yet, soonest first.
     */
    public static List<Trip> getUpcomingTrips() {
        List<Trip> result = filterByPast(false);
        Collections.sort(result, (a, b) -> compareDates(a.getStartDate(), b.getStartDate()));
        return result;
    }

    /**
     * Finished trips, most recent first.
     */
    public static List<Trip> getPastTrips() {
        List<Trip> result = filterByPast(true);
        Collections.sort(result, (a, b) -> compareDates(b.getEndDate(), a.getEndDate()));
        return result;
    }

    /**
     * Creates a trip with one day per date and shares the places between the days.
     *
     * @param dates at least one date, in order
     */
    public static Trip createTrip(String destination, List<String> dates, int budget, List<Place> places) {
        String name = dates.size() + (dates.size() == 1 ? " Day in " : " Days in ") + destination;
        Trip trip = newTrip(name, destination, dates, budget, 0);

        for (int i = 0; i < places.size(); i++) {
            addPlace(trip.getDays().get(i % dates.size()), places.get(i));
        }

        currentTrip = trip;
        lastCreatedTrip = trip;
        return trip;
    }

    /**
     * Trip that receives new places: the last created one if it has not ended,
     * otherwise the ongoing or next upcoming trip. Null when every trip is past.
     */
    public static Trip getTripForNewPlaces() {
        if (lastCreatedTrip != null && !TripDates.isPast(lastCreatedTrip.getEndDate())) {
            return lastCreatedTrip;
        }
        // Sorted by start date, so an ongoing trip comes first
        List<Trip> open = getUpcomingTrips();
        return open.isEmpty() ? null : open.get(0);
    }

    public static boolean containsPlace(Trip trip, Place place) {
        for (TripDay day : trip.getDays()) {
            for (TripActivity activity : day.getActivities()) {
                if (activity.getId().startsWith(place.getId() + "_")) return true;
            }
        }
        return false;
    }

    /**
     * Adds the place to the least busy day that is not over yet.
     * Returns that day, or null when the trip already has the place.
     */
    public static TripDay addPlaceToTrip(Context context, Trip trip, Place place) {
        if (containsPlace(trip, place)) return null;

        TripDay target = null;
        for (TripDay day : trip.getDays()) {
            if (TripDates.isPast(day.getDate())) continue;
            if (target == null || day.getActivities().size() < target.getActivities().size()) {
                target = day;
            }
        }
        if (target == null) target = trip.getDays().get(trip.getDays().size() - 1);

        addPlace(target, place);
        return target;
    }

    // ---------- sample data ----------

    private static Trip addSampleTrip(Context context, TripService.SampleTrip sample) {
        Calendar end = Calendar.getInstance();
        end.setTime(sample.start);
        end.add(Calendar.DAY_OF_MONTH, sample.dayCount - 1);
        List<String> dates = TripDates.range(sample.start, end.getTime(), sample.dayCount);

        Trip trip = newTrip(sample.name, sample.destination, dates, sample.budget, sample.spent);

        for (int i = 0; i < sample.days.size() && i < trip.getDays().size(); i++) {
            addPlaces(context, trip.getDays().get(i), sample.days.get(i));
        }
        return trip;
    }

    private static void addPlaces(Context context, TripDay day, String[] placeIds) {
        for (String placeId : placeIds) {
            Place place = PlaceRepository.getById(context, placeId);
            if (place != null) addPlace(day, place);
        }
    }

    // ---------- helpers ----------

    /** Creates a trip with its empty days and stores it. */
    private static Trip newTrip(String name, String destination, List<String> dates,
                                int budget, int spent) {
        Trip trip = new Trip("trip_" + nextId++, name, destination,
                dates.get(0), dates.get(dates.size() - 1), budget, spent);

        for (int i = 0; i < dates.size(); i++) {
            trip.addDay(new TripDay(i + 1, dates.get(i), "Discover " + destination));
        }
        TRIPS.add(trip);
        return trip;
    }

    private static void addPlace(TripDay day, Place place) {
        String time = TIME_SLOTS[day.getActivities().size() % TIME_SLOTS.length];
        day.addActivity(new TripActivity(
                place.getId() + "_" + nextId++,
                place.getName(),
                place.getTags(),
                time,
                durationOf(place),
                // "400 DH / person" -> 400, "Free entry" or no price -> 0
                TripFormats.parseAmount(place.getPriceLabel(), 0),
                place.getRating(),
                place.getReviews(),
                place.getCity(),
                place.getAbout(),
                place.getImage()));
    }

    private static String durationOf(Place place) {
        for (String line : place.getInfoLines()) {
            if (line.startsWith(DURATION_PREFIX)) return line.substring(DURATION_PREFIX.length());
        }
        return "1 hour";
    }

    private static List<Trip> filterByPast(boolean past) {
        List<Trip> result = new ArrayList<>();
        for (Trip trip : TRIPS) {
            if (TripDates.isPast(trip.getEndDate()) == past) result.add(trip);
        }
        return result;
    }

    /**
     * Unreadable dates are sorted last.
     */
    private static int compareDates(String first, String second) {
        Date a = TripDates.parse(first);
        Date b = TripDates.parse(second);
        if (a == null || b == null) return a == b ? 0 : (a == null ? 1 : -1);
        return a.compareTo(b);
    }
}