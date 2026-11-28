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

import androidx.appcompat.widget.TooltipCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.moroccotrip.app.home.HomeActivity;
import com.moroccotrip.app.R;
import com.moroccotrip.app.assistant.AiAssistantActivity;
import com.moroccotrip.app.drip_profile.ProfileSummaryActivity;
import com.moroccotrip.app.recommendations.RecommendationsActivity;
import com.moroccotrip.app.search.SearchActivity;
import com.moroccotrip.app.trip.MyTripsActivity;

public final class BottomNavigationManager {

    private static final int SELECTED_COLOR =
            Color.rgb(22, 58, 95);

    private static final int NORMAL_COLOR =
            Color.rgb(90, 90, 90);

    private enum Tab {

        HOME(
                "home",
                R.id.navHome,
                HomeActivity.class
        ),

        DISCOVER(
                "discover",
                R.id.navDiscover,
                SearchActivity.class
        ),

        AI(
                "ai",
                R.id.navAi,
                AiAssistantActivity.class
        ),

        TRIPS(
                "trips",
                R.id.navTrips,
                MyTripsActivity.class
        ),

        RECOMMENDATION(
                "recommendation",
                R.id.navRecommendation,
                RecommendationsActivity.class
        );

        private final String page;
        private final int viewId;
        private final Class<? extends Activity> screen;

        Tab(
                String page,
                int viewId,
                Class<? extends Activity> screen
        ) {
            this.page = page;
            this.viewId = viewId;
            this.screen = screen;
        }

        private boolean matches(String name) {

            return page.equalsIgnoreCase(name)
                    || (
                    this == RECOMMENDATION
                            && "recommendations"
                            .equalsIgnoreCase(name)
            );
        }
    }

    private BottomNavigationManager() {
        // Utility class
    }

    /**
     * Initializes the bottom navigation.
     */
    public static void setup(
            Activity activity,
            String currentPage
    ) {

        View root =
                activity.findViewById(
                        R.id.bottomNavigation
                );

        if (root == null) {
            throw new IllegalStateException(
                    "view_bottom_navigation.xml must be included "
                            + "in this Activity layout."
            );
        }

        applyBottomInset(root);

        for (Tab tab : Tab.values()) {

            ImageView button =
                    root.findViewById(tab.viewId);

            if (button == null) {
                continue;
            }

            boolean selected =
                    tab.matches(currentPage);

            button.setSelected(selected);
            button.setActivated(selected);

            TooltipCompat.setTooltipText(
                    button,
                    button.getContentDescription()
            );

            updateTabAppearance(
                    button,
                    selected
            );

            button.setOnClickListener(
                    v -> open(
                            activity,
                            tab.screen
                    )
            );
        }
    }

    /**
     * Navigate programmatically.
     */
    public static void navigate(
            Activity activity,
            String page
    ) {

        if ("profile".equalsIgnoreCase(page)) {

            open(
                    activity,
                    ProfileSummaryActivity.class
            );

            return;
        }

        for (Tab tab : Tab.values()) {

            if (tab.matches(page)) {

                open(
                        activity,
                        tab.screen
                );

                return;
            }
        }
    }

    /**
     * Updates selected/unselected icon appearance.
     *
     * The selected icon floats slightly above
     * the navigation bar.
     */
    private static void updateTabAppearance(
            ImageView button,
            boolean selected
    ) {

        float density =
                button.getResources()
                        .getDisplayMetrics()
                        .density;

        /*
         * Safe floating distance.
         *
         * Using dp instead of raw pixels keeps
         * the animation consistent on different
         * screen densities.
         */
        float floatingOffset =
                -8f * density;

        if (selected) {

            button.animate()
                    .translationY(floatingOffset)
                    .scaleX(1.001f)
                    .scaleY(1.001f)
                    .setDuration(180)
                    .start();

            button.setSelected(true);
            button.setActivated(true);

        } else {

            button.animate()
                    .translationY(0f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(180)
                    .start();

            button.setSelected(false);
            button.setActivated(false);
        }
    }

    /**
     * Opens the requested navigation screen.
     */
    private static void open(
            Activity activity,
            Class<? extends Activity> target
    ) {

        /*
         * Don't reopen the current Activity.
         */
        if (target.isInstance(activity)) {
            return;
        }

        Intent intent =
                new Intent(
                        activity,
                        target
                );

        intent.addFlags(
                Intent.FLAG_ACTIVITY_CLEAR_TOP
                        | Intent.FLAG_ACTIVITY_SINGLE_TOP
        );

        activity.startActivity(intent);

        activity.overridePendingTransition(
                android.R.anim.fade_in,
                android.R.anim.fade_out
        );

        /*
         * Keep Home as the root of the navigation flow.
         *
         * When moving between navigation tabs,
         * close the previous tab Activity.
         */
        if (
                isTabScreen(activity)
                        && !(activity instanceof HomeActivity)
        ) {
            activity.finish();
        }
    }

    /**
     * Checks whether the current Activity
     * is one of the bottom navigation screens.
     */
    private static boolean isTabScreen(
            Activity activity
    ) {

        for (Tab tab : Tab.values()) {

            if (tab.screen.isInstance(activity)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Applies system navigation-bar inset
     * without destroying the XML padding.
     */
    private static void applyBottomInset(
            View bar
    ) {

        final int originalBottomPadding =
                bar.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(
                bar,
                (view, insets) -> {

                    int bottom =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars()
                            ).bottom;

                    view.setPadding(
                            view.getPaddingLeft(),
                            view.getPaddingTop(),
                            view.getPaddingRight(),
                            originalBottomPadding + bottom
                    );

                    return insets;
                }
        );

        ViewCompat.requestApplyInsets(bar);
    }
}