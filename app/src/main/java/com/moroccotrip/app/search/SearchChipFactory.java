/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.search;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.moroccotrip.app.R;

/** Creates the chips of the search screen. */
final class SearchChipFactory {

    private static final int TEXT_COLOR = Color.parseColor("#173F63");

    private final Context context;

    SearchChipFactory(Context context) {
        this.context = context;
    }

    TextView createFilterChip(String label) {
        TextView chip = new TextView(context);
        chip.setText(label);
        chip.setTextSize(12);
        chip.setGravity(Gravity.CENTER);
        chip.setLayoutParams(chipParams(LinearLayout.LayoutParams.MATCH_PARENT));
        return chip;
    }

    void setSelected(TextView chip, boolean selected) {
        chip.setBackgroundResource(
                selected ? R.drawable.bg_chip_selected : R.drawable.bg_chip);
        chip.setTextColor(selected ? Color.WHITE : TEXT_COLOR);
        // Set after the background, which can reset the padding
        chip.setPadding(dp(14), 0, dp(14), 0);
    }

    View createSuggestionChip(String label, Runnable onClick) {
        LinearLayout chip = createContainer(onClick);
        chip.setPadding(dp(12), 0, dp(12), 0);
        chip.addView(createLabel(label));
        return chip;
    }

    View createRecentChip(String label, Runnable onClick, Runnable onRemove) {
        LinearLayout chip = createContainer(onClick);
        chip.setPadding(dp(12), 0, dp(6), 0);

        TextView text = createLabel(label);
        text.setTypeface(null, Typeface.BOLD);
        chip.addView(text);

        chip.addView(createCloseButton(label, onRemove),
                new LinearLayout.LayoutParams(dp(26), dp(26)));
        return chip;
    }

    private LinearLayout createContainer(Runnable onClick) {
        LinearLayout chip = new LinearLayout(context);
        chip.setOrientation(LinearLayout.HORIZONTAL);
        chip.setGravity(Gravity.CENTER_VERTICAL);
        chip.setBackgroundResource(R.drawable.bg_chip);
        chip.setLayoutParams(chipParams(dp(32)));
        chip.setOnClickListener(v -> onClick.run());
        return chip;
    }

    private TextView createLabel(String label) {
        TextView text = new TextView(context);
        text.setText(label);
        text.setTextSize(12);
        text.setTextColor(TEXT_COLOR);
        text.setSingleLine(true);
        text.setEllipsize(TextUtils.TruncateAt.END);
        text.setMaxWidth(dp(150));
        return text;
    }

    private ImageView createCloseButton(String label, Runnable onRemove) {
        ImageView close = new ImageView(context);
        close.setImageResource(R.drawable.ic_close);
        close.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        close.setPadding(dp(6), dp(6), dp(6), dp(6));
        close.setColorFilter(Color.RED);
        close.setContentDescription(context.getString(R.string.search_remove, label));
        close.setOnClickListener(v -> onRemove.run());
        return close;
    }

    private LinearLayout.LayoutParams chipParams(int height) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, height);
        params.setMarginEnd(dp(8));
        return params;
    }

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                context.getResources().getDisplayMetrics());
    }
}