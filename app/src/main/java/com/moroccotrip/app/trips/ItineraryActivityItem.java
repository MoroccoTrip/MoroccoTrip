package com.moroccotrip.app.trips;
public class ItineraryActivityItem {
    private final String timeSlot;
    private final String title;
    private final String category;
    private final String ratingAndPrice;
    private final int imageResId;

    public ItineraryActivityItem(String timeSlot, String title, String category,
                                 String ratingAndPrice, int imageResId) {
        this.timeSlot = timeSlot;
        this.title = title;
        this.category = category;
        this.ratingAndPrice = ratingAndPrice;
        this.imageResId = imageResId;
    }

    public String getTimeSlot() { return timeSlot; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getRatingAndPrice() { return ratingAndPrice; }
    public int getImageResId() { return imageResId; }
}