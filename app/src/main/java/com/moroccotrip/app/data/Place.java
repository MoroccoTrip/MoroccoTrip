/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * ONE model used by the search list AND the details screens.
 * Required: id, name, city, type. Everything else is optional
 * (empty fields are simply hidden on the details screen).
 */
public final class Place {

    public static final String TYPE_PLACE = "Place";
    public static final String TYPE_ACTIVITY = "Activity";
    public static final String TYPE_CITY = "City";

    private final String id;
    private final String name;
    private final String city;
    private final String type;          // TYPE_PLACE / TYPE_ACTIVITY / TYPE_CITY
    private final String tags;          // "Culture · Market"
    private final double rating;
    private final int reviews;
    private final int image;            // cover image used in the list
    private final String priceLabel;    // "Free entry", "250 DH / person"
    private final String about;
    private final List<String> infoLines;   // "Opening hours" (place) / "Good to know" (activity)
    private final List<Integer> gallery;    // images of the details gallery

    private Place(Builder b) {
        id = b.id;
        name = b.name;
        city = b.city;
        type = b.type;
        tags = b.tags;
        rating = b.rating;
        reviews = b.reviews;
        priceLabel = b.priceLabel;
        about = b.about;
        infoLines = Collections.unmodifiableList(new ArrayList<>(b.infoLines));
        gallery = Collections.unmodifiableList(new ArrayList<>(b.gallery));
        image = b.image != 0 ? b.image : (gallery.isEmpty() ? 0 : gallery.get(0));
    }

    // ---------- getters (same names as your old Place) ----------

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public String getType() { return type; }
    public String getTags() { return tags; }
    public double getRating() { return rating; }
    public int getReviews() { return reviews; }
    public int getImage() { return image; }

    // ---------- details only ----------

    public String getPriceLabel() { return priceLabel; }
    public String getAbout() { return about; }
    public List<String> getInfoLines() { return infoLines; }

    /** Gallery images; falls back to the cover image when no gallery is set. */
    public List<Integer> getGalleryImages() {
        if (!gallery.isEmpty()) return gallery;
        return image != 0 ? Collections.singletonList(image) : Collections.<Integer>emptyList();
    }

    // ---------- builder ----------

    public static final class Builder {
        private final String id, name, city, type;
        private String tags = "";
        private double rating = 0;
        private int reviews = 0;
        private int image = 0;
        private String priceLabel = "";
        private String about = "";
        private List<String> infoLines = new ArrayList<>();
        private List<Integer> gallery = new ArrayList<>();

        public Builder(String id, String name, String city, String type) {
            this.id = id;
            this.name = name;
            this.city = city;
            this.type = type;
        }

        public Builder tags(String v) { tags = v; return this; }
        public Builder rating(double v, int reviewCount) { rating = v; reviews = reviewCount; return this; }
        public Builder image(int drawableRes) { image = drawableRes; return this; }
        public Builder price(String v) { priceLabel = v; return this; }
        public Builder about(String v) { about = v; return this; }
        public Builder info(String... lines) { infoLines = Arrays.asList(lines); return this; }
        public Builder gallery(Integer... drawableRes) { gallery = Arrays.asList(drawableRes); return this; }

        public Place build() { return new Place(this); }
    }
}
