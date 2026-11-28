/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.navigation;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.moroccotrip.app.HomeActivity;
import com.moroccotrip.app.R;
import com.moroccotrip.app.drip_profile.CreateProfileFirstStepActivity;
import com.moroccotrip.app.search.SearchActivity;
import com.moroccotrip.app.trip.CreateTripActivity;
import com.moroccotrip.app.trip.TripDetailsActivity;
import com.moroccotrip.app.trips.MyTripsActivity;

public final class BottomNavigationManager {

    private static final int SELECTED = Color.rgb(31, 58, 95);
    private static final int UNSELECTED = Color.rgb(100, 116, 139);
    private static final int WHITE = Color.WHITE;

    private BottomNavigationManager() {
    }

    public static void setup(Activity activity, String currentPage) {

        View root = activity.findViewById(R.id.bottomNavigation);

        if (root == null) {
            throw new IllegalStateException(
                    "view_bottom_navigation.xml must be included in this Activity layout."
            );
        }

        View home = root.findViewById(R.id.navHome);
        View discover = root.findViewById(R.id.navDiscover);
        View ai = root.findViewById(R.id.navAi);
        View trips = root.findViewById(R.id.navTrips);
        View profile = root.findViewById(R.id.navProfile);

        home.setOnClickListener(v ->
                open(activity, HomeActivity.class, currentPage)
        );

        discover.setOnClickListener(v ->
                open(activity, SearchActivity.class, currentPage)
        );

        ai.setOnClickListener(v ->
                open(activity, CreateTripActivity.class, currentPage)
        );

        trips.setOnClickListener(v ->
                open(activity, MyTripsActivity.class, currentPage)
        );

        profile.setOnClickListener(v ->
                open(activity, CreateProfileFirstStepActivity.class, currentPage)
        );

        updateSelectedState(root, currentPage);
    }

    private static void open(
            Activity activity,
            Class<? extends Activity> target,
            String currentPage
    ) {

        String targetPage = pageFor(target);

        if (targetPage.equals(currentPage)) {
            return;
        }

        Intent intent = new Intent(activity, target);
        activity.startActivity(intent);

        activity.overridePendingTransition(
                android.R.anim.fade_in,
                android.R.anim.fade_out
        );
    }

    private static String pageFor(
            Class<? extends Activity> activityClass
    ) {

        if (activityClass == HomeActivity.class) {
            return "home";
        }

        if (activityClass == SearchActivity.class) {
            return "discover";
        }

        if (activityClass == CreateTripActivity.class) {
            return "ai";
        }

        if (activityClass == MyTripsActivity.class) {
            return "trips";
        }

        if (activityClass == CreateProfileFirstStepActivity.class) {
            return "profile";
        }

        return "";
    }

    private static void updateSelectedState(
            View root,
            String currentPage
    ) {

        setItemState(
                root.findViewById(R.id.navHome),
                root.findViewById(R.id.navHomeIcon),
                root.findViewById(R.id.navHomeText),
                "home".equals(currentPage),
                false
        );

        setItemState(
                root.findViewById(R.id.navDiscover),
                root.findViewById(R.id.navDiscoverIcon),
                root.findViewById(R.id.navDiscoverText),
                "discover".equals(currentPage),
                false
        );

        setItemState(
                root.findViewById(R.id.navAi),
                root.findViewById(R.id.navAiIcon),
                root.findViewById(R.id.navAiText),
                "ai".equals(currentPage),
                true
        );

        setItemState(
                root.findViewById(R.id.navTrips),
                root.findViewById(R.id.navTripsIcon),
                root.findViewById(R.id.navTripsText),
                "trips".equals(currentPage),
                false
        );

        setItemState(
                root.findViewById(R.id.navProfile),
                root.findViewById(R.id.navProfileIcon),
                root.findViewById(R.id.navProfileText),
                "profile".equals(currentPage),
                false
        );
    }

    private static void setItemState(
            View item,
            ImageView icon,
            TextView text,
            boolean selected,
            boolean ai
    ) {

        if (item == null || icon == null || text == null) {
            return;
        }

        int color = selected ? SELECTED : UNSELECTED;

        icon.setColorFilter(color);
        text.setTextColor(color);

        if (ai) {

            View parent = (View) icon.getParent();

            if (parent != null) {
                parent.setBackgroundResource(
                        selected
                                ? R.drawable.bg_nav_ai_selected
                                : R.drawable.bg_nav_ai
                );
            }

            icon.setColorFilter(WHITE);
            text.setTextColor(
                    selected ? SELECTED : UNSELECTED
            );
        }
    }

    public static void navigate(
            Activity activity,
            String page
    ) {

        switch (page) {

            case "home":
                open(activity, HomeActivity.class, getCurrentPage(activity));
                break;

            case "discover":
                open(activity, SearchActivity.class, getCurrentPage(activity));
                break;

            case "ai":
                open(activity, CreateTripActivity.class, getCurrentPage(activity));
                break;

            case "trips":
                open(activity, TripDetailsActivity.class, getCurrentPage(activity));
                break;

            case "profile":
                open(
                        activity,
                        CreateProfileFirstStepActivity.class,
                        getCurrentPage(activity)
                );
                break;
        }
    }

    private static String getCurrentPage(Activity activity) {

        if (activity instanceof HomeActivity) {
            return "home";
        }

        if (activity instanceof SearchActivity) {
            return "discover";
        }

        if (activity instanceof CreateTripActivity) {
            return "ai";
        }

        if (activity instanceof TripDetailsActivity) {
            return "trips";
        }

        if (activity instanceof CreateProfileFirstStepActivity) {
            return "profile";
        }

        return "";
    }
}