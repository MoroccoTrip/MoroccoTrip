/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.details;

import android.content.Intent;
import android.graphics.Outline;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.FavoritesStore;

import java.util.List;
import java.util.Locale;

/**
 * Everything the Place and Experience screens have in common:
 * image gallery + counter, back / favorite / share buttons, "Add to Trip".
 * Subclasses only provide their data and fill their own texts.
 */
public abstract class BaseDetailsActivity extends AppCompatActivity {

    private ImageView favoriteButton;
    private boolean isFavorite;

    // ---------- what each screen must provide ----------

    protected abstract int layoutRes();

    /** Read the Intent extra (and fall back to sample data). */
    protected abstract void loadData();

    protected abstract String itemId();

    protected abstract String shareText();

    protected abstract List<Integer> imageResIds();

    /** Fill title / subtitle / rating / price / sections. */
    protected abstract void bindContent();

    /** Called when the user taps "Add to Trip". */
    protected void onAddToTrip() {
        // TODO: save the item in the user's trip (database / API)
        Toast.makeText(this, "Added to your trip", Toast.LENGTH_SHORT).show();
    }

    // ---------- lifecycle ----------

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(layoutRes());

        loadData();
        setupGallery();
        setupActions();
        bindContent();
    }

    // ---------- gallery ----------

    private void setupGallery() {
        View header = findViewById(R.id.imageHeader);

        // round only the BOTTOM corners of the header
        header.setClipToOutline(true);
        header.setOutlineProvider(new ViewOutlineProvider() {
            @Override
            public void getOutline(View view, Outline outline) {
                int r = dp(24);
                outline.setRoundRect(0, -r, view.getWidth(), view.getHeight(), r);
            }
        });

        ViewPager2 pager = findViewById(R.id.imagePager);
        TextView counter = findViewById(R.id.imageCounter);

        List<Integer> images = imageResIds();
        int total = images.size();

        pager.setAdapter(new GalleryImageAdapter(images));

        if (total <= 1) {
            counter.setVisibility(View.GONE);
            return;
        }

        counter.setText(String.format(Locale.US, "1 / %d", total));
        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                counter.setText(String.format(Locale.US, "%d / %d", position + 1, total));
            }
        });
    }

    // ---------- buttons ----------

    private void setupActions() {
        findViewById(R.id.backButton).setOnClickListener(v -> finish());

        favoriteButton = findViewById(R.id.favoriteButton);
        isFavorite = FavoritesStore.isFavorite(this, itemId());
        updateFavoriteIcon();
        favoriteButton.setOnClickListener(v -> {
            isFavorite = FavoritesStore.toggle(this, itemId());
            updateFavoriteIcon();
        });

        findViewById(R.id.shareButton).setOnClickListener(v -> {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT, shareText());
            startActivity(Intent.createChooser(send, "Share"));
        });

            findViewById(R.id.addToTripButton).setOnClickListener(v -> onAddToTrip());
    }

    private void updateFavoriteIcon() {
        favoriteButton.setImageResource(isFavorite
                ? R.drawable.ic_favorite_filled
                : R.drawable.ic_favorite_outline);
    }

    // ---------- helpers for subclasses ----------

    /** Sets the text, or hides the view when the text is empty. */
    protected void setTextOrHide(int viewId, String text) {
        TextView view = findViewById(viewId);
        if (TextUtils.isEmpty(text)) {
            view.setVisibility(View.GONE);
        } else {
            view.setText(text);
            view.setVisibility(View.VISIBLE);
        }
    }

    /** Fills a section (title + text) or hides the whole section when empty. */
    protected void setSection(int sectionId, int textId, String text) {
        View section = findViewById(sectionId);
        if (TextUtils.isEmpty(text)) {
            section.setVisibility(View.GONE);
        } else {
            ((TextView) findViewById(textId)).setText(text);
            section.setVisibility(View.VISIBLE);
        }
    }

    /** "Marrakech · Culture · Market" (blank parts are skipped). */
    protected static String joinWithDot(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (TextUtils.isEmpty(part)) continue;
            if (sb.length() > 0) sb.append(" · ");
            sb.append(part);
        }
        return sb.toString();
    }

    /** "★ 4.7  ·  328 reviews" (empty when there is no rating). */
    protected static String ratingLabel(double rating, int reviewCount) {
        if (rating <= 0) return "";
        String label = String.format(Locale.US, "★ %.1f", rating);
        if (reviewCount > 0) {
            label += "  ·  " + reviewCount + " reviews";
        }
        return label;
    }

    protected static String joinLines(List<String> lines) {
        return TextUtils.join("\n", lines);
    }

    protected int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
