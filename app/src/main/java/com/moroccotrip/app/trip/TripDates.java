/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Trip dates are stored as text such as "12 Dec 2026". */
final class TripDates {
    private static final String PATTERN = "d MMM yyyy";

    private TripDates() {}

    /** Returns the date at noon, or null when the text is not a valid date. */
    static Date parse(String text) {
        SimpleDateFormat format = new SimpleDateFormat(PATTERN, Locale.US);
        format.setLenient(false);
        ParsePosition position = new ParsePosition(0);
        Date date = format.parse(text, position);
        if (date == null || position.getIndex() != text.length()) return null;
        return atNoon(date);
    }

    static String format(Date date) {
        return new SimpleDateFormat(PATTERN, Locale.US).format(date);
    }

    /** Today's date moved by the given number of days. */
    static Date fromToday(int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(atNoon(new Date()));
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
    }

    /** True when the date is before today. Unreadable dates count as not past. */
    static boolean isPast(String text) {
        Date date = parse(text);
        return date != null && date.before(fromToday(0));
    }

    /** Every date from start to end (both included), stopping after max dates. */
    static List<String> range(Date start, Date end, int max) {
        List<String> dates = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(start);
        while (!calendar.getTime().after(end) && dates.size() < max) {
            dates.add(format(calendar.getTime()));
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }
        return dates;
    }

    // Noon avoids off-by-one days when the clock changes.
    private static Date atNoon(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 12);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }
}
