package com.moroccotrip.app.recommendations;
public class RecommendationItem {
    private final String title;
    private final String subtitle;
    private final String ratingText;
    private final String matchBadge;
    private final String reason;
    private final String price;
    private final int imageResId;

    public RecommendationItem(String title, String subtitle, String ratingText,
                              String matchBadge, String reason, String price,
                              int imageResId) {
        this.title = title;
        this.subtitle = subtitle;
        this.ratingText = ratingText;
        this.matchBadge = matchBadge;
        this.reason = reason;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getRatingText() {
        return ratingText;
    }

    public String getMatchBadge() {
        return matchBadge;
    }

    public String getReason() {
        return reason;
    }

    public String getPrice() {
        return price;
    }

    public int getImageResId() {
        return imageResId;
    }
}