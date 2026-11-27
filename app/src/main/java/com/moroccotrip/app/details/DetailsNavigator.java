/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.details;

import android.content.Context;

import com.moroccotrip.app.data.Place;

/** Opens the right details screen for an item. Use this from any list. */
public final class DetailsNavigator {

    private DetailsNavigator() {
    }

    public static void open(Context context, Place place) {
        if (Place.TYPE_ACTIVITY.equalsIgnoreCase(place.getType())) {
            ExperienceDetailsActivity.start(context, place.getId());
        } else {
            PlaceDetailsActivity.start(context, place.getId());   // Place + City
        }
    }
}
