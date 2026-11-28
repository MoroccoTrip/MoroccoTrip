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

public class ExperienceDetailsActivity extends BaseDetailsActivity {

    private static final String EXTRA_PLACE_ID = "extra_experience_id";

    private Place experience;

    /** ExperienceDetailsActivity.start(context, place.getId()); */
    public static void start(Context context, String placeId) {
        Intent intent = new Intent(context, ExperienceDetailsActivity.class);
        intent.putExtra(EXTRA_PLACE_ID, placeId);
        context.startActivity(intent);
    }

    @Override
    protected int layoutRes() {
        return R.layout.activity_experience_details;
    }

    @Override
    protected void loadData() {
        experience = PlaceRepository.getById(this ,getIntent().getStringExtra(EXTRA_PLACE_ID));

        if (experience == null) {                                                    // TODO remove fallback
            experience = PlaceRepository.getFirstOfType(this ,Place.TYPE_ACTIVITY);        // TODO remove fallback
        }
    }

    @Override
    protected String itemId() {
        return experience.getId();
    }

    @Override
    protected String shareText() {
        return joinWithDot(experience.getName(), experience.getCity());
    }

    @Override
    protected List<Integer> imageResIds() {
        return experience.getGalleryImages();
    }

    @Override
    protected void bindContent() {
        setTextOrHide(R.id.titleText, experience.getName());
        setTextOrHide(R.id.subtitleText, joinWithDot(experience.getCity(), experience.getTags()));
        setTextOrHide(R.id.ratingText, ratingLabel(experience.getRating(), experience.getReviews()));
        setTextOrHide(R.id.priceText, experience.getPriceLabel());

        setSection(R.id.aboutSection, R.id.aboutText, experience.getAbout());
        setSection(R.id.infoSection, R.id.infoText, joinLines(experience.getInfoLines()));
    }
}
