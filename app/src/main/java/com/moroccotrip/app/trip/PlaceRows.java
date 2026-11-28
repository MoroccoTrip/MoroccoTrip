/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;

/** Builds the place row shared by Explore and Create Trip. */
final class PlaceRows {
    private PlaceRows() {}

    static View create(LayoutInflater inflater, ViewGroup parent, Place place) {
        View row = inflater.inflate(R.layout.item_select_place, parent, false);
        ((ImageView) row.findViewById(R.id.placeImage)).setImageResource(place.getImage());
        ((TextView) row.findViewById(R.id.placeName)).setText(place.getName());

        String price = place.getPriceLabel().isEmpty() ? "" : " · " + place.getPriceLabel();
        ((TextView) row.findViewById(R.id.placeMeta))
                .setText(place.getCity() + " · " + place.getType() + price);
        return row;
    }
}
