/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import java.util.Locale;

/** Formatting and parsing shared by the trip screens. */
final class TripFormats {
    private TripFormats() {}

    /** 3000 -> "3,000 DH" */
    static String dh(int amount) {
        return String.format(Locale.US, "%,d DH", amount);
    }

    /** Keeps only the digits of the text. Returns the fallback if no valid number remains. */
    static int parseAmount(String text, int fallback) {
        try {
            return Integer.parseInt(text.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }
}
