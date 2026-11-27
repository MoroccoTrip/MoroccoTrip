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

/**
 * All navigation of the profile flow in ONE place.
 * To change where a button goes later, edit only this file.
 */
public final class ProfileNavigator {

    /**
     * Your main / home screen.
     * TODO: set it, e.g.  = MainActivity.class  (import it above).
     * While it is null, "openMain" just closes the profile screens.
     */
    private static final Class<?> MAIN_SCREEN = null;

    private ProfileNavigator() {
    }

    // ---------- main ----------

    public static void openMain(Context context) {
        if (MAIN_SCREEN == null) {
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
            return;
        }
        Intent intent = new Intent(context, MAIN_SCREEN);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(intent);
    }

    // ---------- profile summary ----------

    /** Opens the summary and clears the 3 steps from the back stack. */
    public static void openSummary(Context context) {
        Intent intent = new Intent(context, ProfileSummaryActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        context.startActivity(intent);
    }

    // ---------- edit one step ----------

    /** step = 1, 2 or 3. The step saves, then returns to the summary. */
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
        intent.putExtra(ProfileStore.EXTRA_EDIT_MODE, true);
        context.startActivity(intent);
    }

    // ---------- helpers used by the 3 steps ----------

    public static boolean isEditMode(Activity activity) {
        return activity.getIntent().getBooleanExtra(ProfileStore.EXTRA_EDIT_MODE, false);
    }

    /** In edit mode the main button says "Save changes". */
    public static void applyEditMode(Activity activity, TextView button) {
        if (isEditMode(activity)) {
            button.setText("Save changes");
        }
    }
}
