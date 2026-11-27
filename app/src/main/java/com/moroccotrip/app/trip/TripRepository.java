/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

public final class TripRepository {
    private static Trip currentTrip;
    private TripRepository() {}

    public static Trip getCurrentTrip() {
        if (currentTrip == null) buildSampleTrip();
        return currentTrip;
    }

    public static void createTrip(String name, String destination, String startDate, String endDate, int budget) {
        currentTrip = new Trip("trip_" + System.currentTimeMillis(), name, destination, startDate, endDate, budget, 0);
        currentTrip.addDay(new TripDay(1, startDate, "Your first day"));
    }

    private static void buildSampleTrip() {
        currentTrip = new Trip("trip_001", "5 Days in Marrakech", "Marrakech", "15 Nov 2026", "20 Nov 2026", 3000, 1250);
        TripDay day1 = new TripDay(1, "15 Nov 2026", "The heart of Marrakech");
        day1.addActivity(new TripActivity("activity_bahia", "Bahia Palace", "Marrakech · Culture", "09:00", "1.5 hours", 80, 4.7, 850, "Marrakech", "Explore one of Marrakech's most beautiful historic palaces, with gardens, courtyards and traditional Moroccan architecture.", R.drawable.img_bahia_palace));
        TripDay day2 = new TripDay(2, "16 Nov 2026", "Mountains & villages");
        day2.addActivity(new TripActivity("activity_atlas", "Atlas Mountains", "Nature · Adventure", "08:30", "6 hours", 200, 4.8, 410, "Atlas Mountains", "A nature activity planned around your interests. Walk through mountain villages and stop for panoramic views of the Atlas Mountains.", R.drawable.img_atlas_mountains));
        currentTrip.addDay(day1);
        currentTrip.addDay(day2);
        currentTrip.addDay(new TripDay(3, "17 Nov 2026", "Medina & souks"));
        currentTrip.addDay(new TripDay(4, "18 Nov 2026", "Gardens & culture"));
        currentTrip.addDay(new TripDay(5, "19 Nov 2026", "Relax & discover"));
    }
}
