/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.content.Context;
import android.content.SharedPreferences;

/** One place for the profile keys, shared by the 3 steps. */
public final class ProfileStore {

    private static final String PREFS = "user_profile";

    // step 1
    public static final String COUNTRY = "country";
    public static final String LANGUAGE = "language";
    public static final String TRIP_BUDGET = "trip_budget_dh";
    public static final String TRIP_DURATION_STEP1 = "trip_duration_step1";
    public static final String TRANSPORT_STEP1 = "transport_step1";

    // step 2
    public static final String INTERESTS = "interests";

    // step 3
    public static final String DAILY_BUDGET = "daily_budget";
    public static final String TRIP_DURATION = "trip_duration";
    public static final String TRANSPORT = "transport";
    public static final String TRAVEL_STYLE = "travel_style";

    public static final String PROFILE_DONE = "profile_done";

    /** Intent extra: a step opened from the summary page to edit its answers. */
    public static final String EXTRA_EDIT_MODE = "extra_edit_mode";

    private ProfileStore() {
    }

    public static SharedPreferences prefs(Context context) {
        return context.getApplicationContext()
                .getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean isProfileDone(Context context) {
        return prefs(context).getBoolean(PROFILE_DONE, false);
    }
}
