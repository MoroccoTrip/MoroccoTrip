/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.details;

import android.content.Context;
import android.content.Intent;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;

import java.util.List;

public class PlaceDetailsActivity extends BaseDetailsActivity {

    private static final String EXTRA_PLACE_ID = "extra_place_id";

    private Place place;

    /** PlaceDetailsActivity.start(context, place.getId()); */
    public static void start(Context context, String placeId) {
        Intent intent = new Intent(context, PlaceDetailsActivity.class);
        intent.putExtra(EXTRA_PLACE_ID, placeId);
        context.startActivity(intent);
    }

    @Override
    protected int layoutRes() {
        return R.layout.activity_place_details;
    }

    @Override
    protected void loadData() {
        place = PlaceRepository.getById(this, getIntent().getStringExtra(EXTRA_PLACE_ID));

        if (place == null) {                                                // TODO remove fallback
            place = PlaceRepository.getFirstOfType(this,Place.TYPE_PLACE);       // TODO remove fallback
        }
    }

    @Override
    protected String itemId() {
        return place.getId();
    }

    @Override
    protected String shareText() {
        return joinWithDot(place.getName(), place.getCity());
    }

    @Override
    protected List<Integer> imageResIds() {
        return place.getGalleryImages();
    }

    @Override
    protected void bindContent() {
        setTextOrHide(R.id.titleText, place.getName());
        setTextOrHide(R.id.subtitleText, joinWithDot(place.getCity(), place.getTags()));
        setTextOrHide(R.id.ratingText, ratingLabel(place.getRating(), place.getReviews()));
        setTextOrHide(R.id.priceText, place.getPriceLabel());

        setSection(R.id.aboutSection, R.id.aboutText, place.getAbout());
        setSection(R.id.infoSection, R.id.infoText, joinLines(place.getInfoLines()));
    }
}
