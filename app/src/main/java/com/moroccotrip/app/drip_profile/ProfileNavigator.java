/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.TextView;

public final class ProfileNavigator {

    private static final Class<?> MAIN_SCREEN = null;

    private ProfileNavigator() {
    }

    public static void openMain(Context context) {
        if (MAIN_SCREEN == null) {
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
            return;
        }

        Intent intent = new Intent(context, MAIN_SCREEN);
        intent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        context.startActivity(intent);
    }

    public static void openSummary(Context context) {
        Intent intent = new Intent(
                context,
                ProfileSummaryActivity.class
        );

        intent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        context.startActivity(intent);
    }

    /**
     * Opens the complete profile creation/edit flow.
     *
     * New profile:
     *   Step 1 -> Step 2 -> Step 3 -> Summary
     *
     * Existing profile:
     *   Step 1 in edit mode -> save -> Summary
     */
    public static void openProfileFlow(Context context) {
        boolean profileDone =
                ProfileStore.isProfileDone(context);

        Intent intent = new Intent(
                context,
                CreateProfileFirstStepActivity.class
        );

        if (profileDone) {
            intent.putExtra(
                    ProfileStore.EXTRA_EDIT_MODE,
                    true
            );
        }

        context.startActivity(intent);
    }

    /**
     * Opens one profile step directly from the summary.
     */
    public static void openEdit(Context context, int step) {
        Class<?> target;

        switch (step) {
            case 1:
                target = CreateProfileFirstStepActivity.class;
                break;

            case 2:
                target = CreateProfileSecondStepActivity.class;
                break;

            default:
                target = CreateProfileThirdStepActivity.class;
                break;
        }

        Intent intent = new Intent(context, target);
        intent.putExtra(
                ProfileStore.EXTRA_EDIT_MODE,
                true
        );

        context.startActivity(intent);
    }

    public static boolean isEditMode(Activity activity) {
        return activity.getIntent().getBooleanExtra(
                ProfileStore.EXTRA_EDIT_MODE,
                false
        );
    }

    public static void applyEditMode(
            Activity activity,
            TextView button
    ) {
        if (isEditMode(activity)) {
            button.setText("Save changes");
        }
    }
}
