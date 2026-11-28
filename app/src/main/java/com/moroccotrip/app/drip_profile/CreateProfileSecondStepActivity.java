/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.drip_profile;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.moroccotrip.app.R;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class CreateProfileSecondStepActivity extends AppCompatActivity {

    private static final String[] INTEREST_NAMES = {
            "Culture", "Gastronomy", "Nature",
            "Adventure", "Shopping", "Relaxation"
    };

    private static final int[] INTEREST_IMAGES = {
            R.drawable.bahia_palace,
            R.drawable.jemaa_elfnaa,
            R.drawable.chefchaouen,
            R.drawable.majorelle_garden,
            R.drawable.jemaa_elfnaa,
            R.drawable.majorelle_garden
    };

    private GridLayout interestsGrid;
    private TextView interestsCount;
    private final Set<String> selectedInterests = new LinkedHashSet<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_second_step);

        interestsGrid = findViewById(R.id.interestsGrid);
        interestsCount = findViewById(R.id.interestsCount);

        loadSavedInterests();

        buildCards();
        updateCount();

        ImageButton back = findViewById(R.id.backButton);
        back.setOnClickListener(v -> finish());

        TextView continueButton = findViewById(R.id.continueButton);
        ProfileNavigator.applyEditMode(this, continueButton);
        continueButton.setOnClickListener(v -> onContinue());
    }

    private void loadSavedInterests() {
        Set<String> saved = ProfileStore.prefs(this)
                .getStringSet(ProfileStore.INTERESTS, null);

        if (saved != null) {
            selectedInterests.addAll(saved);
        } else {
            selectedInterests.addAll(
                    Arrays.asList("Culture", "Nature")
            );
        }
    }

    private void onContinue() {
        if (selectedInterests.isEmpty()) {
            Toast.makeText(
                    this,
                    "Choose at least one interest",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        ProfileStore.prefs(this).edit()
                .putStringSet(
                        ProfileStore.INTERESTS,
                        new HashSet<>(selectedInterests)
                )
                .apply();

        if (ProfileNavigator.isEditMode(this)) {
            finish();
        } else {
            startActivity(
                    new Intent(this, CreateProfileThirdStepActivity.class)
            );
        }
    }

    private void buildCards() {
        interestsGrid.removeAllViews();

        for (int i = 0; i < INTEREST_NAMES.length; i++) {
            interestsGrid.addView(
                    createCard(
                            INTEREST_NAMES[i],
                            INTEREST_IMAGES[i]
                    )
            );
        }
    }

    private View createCard(String name, int imageRes) {
        FrameLayout card = new FrameLayout(this);

        GridLayout.LayoutParams cardParams =
                new GridLayout.LayoutParams(
                        GridLayout.spec(GridLayout.UNDEFINED),
                        GridLayout.spec(GridLayout.UNDEFINED, 1f)
                );

        cardParams.width = 0;
        cardParams.height = GridLayout.LayoutParams.WRAP_CONTENT;
        cardParams.setMargins(dp(6), dp(6), dp(6), dp(6));
        card.setLayoutParams(cardParams);
        card.setPadding(dp(8), dp(8), dp(8), dp(8));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);

        ImageView image = new ImageView(this);
        image.setImageResource(imageRes);
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        image.setClipToOutline(true);
        image.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(
                        0,
                        0,
                        view.getWidth(),
                        view.getHeight(),
                        dp(10)
                );
            }
        });

        content.addView(
                image,
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        dp(72)
                )
        );

        TextView label = new TextView(this);
        label.setText(name);
        label.setTextSize(12);
        label.setTypeface(null, Typeface.BOLD);
        label.setTextColor(Color.parseColor("#173F63"));

        LinearLayout.LayoutParams labelParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        labelParams.topMargin = dp(8);
        labelParams.bottomMargin = dp(2);
        content.addView(label, labelParams);

        card.addView(
                content,
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.MATCH_PARENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT
                )
        );

        ImageView badge = new ImageView(this);
        badge.setBackgroundResource(R.drawable.bg_check_badge);
        badge.setImageResource(R.drawable.ic_check);
        badge.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        badge.setPadding(dp(4), dp(4), dp(4), dp(4));

        FrameLayout.LayoutParams badgeParams =
                new FrameLayout.LayoutParams(
                        dp(20),
                        dp(20),
                        Gravity.TOP | Gravity.END
                );

        badgeParams.setMargins(0, dp(6), dp(6), 0);
        card.addView(badge, badgeParams);

        applyStyle(
                card,
                badge,
                selectedInterests.contains(name)
        );

        card.setOnClickListener(v -> {
            if (!selectedInterests.remove(name)) {
                selectedInterests.add(name);
            }

            applyStyle(
                    card,
                    badge,
                    selectedInterests.contains(name)
            );

            updateCount();
        });

        return card;
    }

    private void applyStyle(View card, View badge, boolean selected) {
        card.setBackgroundResource(
                selected
                        ? R.drawable.bg_interest_card_selected
                        : R.drawable.bg_interest_card
        );

        badge.setVisibility(
                selected ? View.VISIBLE : View.GONE
        );
    }

    private void updateCount() {
        int count = selectedInterests.size();

        interestsCount.setText(
                (count == 1
                        ? "1 interest selected"
                        : count + " interests selected")
                        + " · You can change these later."
        );
    }

    private int dp(int value) {
        return (int) (
                value * getResources()
                        .getDisplayMetrics()
                        .density + 0.5f
        );
    }
}
