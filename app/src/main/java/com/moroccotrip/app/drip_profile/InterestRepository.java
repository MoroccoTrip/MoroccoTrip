/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.content.Context;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Keeps the interests in memory. */
final class InterestRepository {

    private static final List<Interest> ALL = new ArrayList<>();

    private static boolean loaded = false;

    private InterestRepository() {
    }

    static void load(Context context) {

        if (loaded) {
            return;
        }

        try {
            List<Interest> interests =
                    InterestService.loadInterests(context.getApplicationContext());

            ALL.clear();
            ALL.addAll(interests);
            loaded = true;

        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    static List<Interest> getAll(Context context) {

        load(context);

        return Collections.unmodifiableList(ALL);
    }
}
