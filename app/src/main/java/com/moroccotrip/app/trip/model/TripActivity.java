/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip.model;

import java.io.Serializable;

public class TripActivity implements Serializable {
    private final String id;
    private String title;
    private String category;
    private String time;
    private String duration;
    private int price;
    private double rating;
    private int reviews;
    private String location;
    private String about;
    private int imageRes;

    public TripActivity(String id, String title, String category,
                        String time, String duration, int price,
                        double rating, int reviews, String location,
                        String about, int imageRes) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.time = time;
        this.duration = duration;
        this.price = price;
        this.rating = rating;
        this.reviews = reviews;
        this.location = location;
        this.about = about;
        this.imageRes = imageRes;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getTime() { return time; }
    public String getDuration() { return duration; }
    public int getPrice() { return price; }
    public double getRating() { return rating; }
    public int getReviews() { return reviews; }
    public String getLocation() { return location; }
    public String getAbout() { return about; }
    public int getImageRes() { return imageRes; }

    public void updateInfo(String title, String category, String time, String duration,
                           int price, String location, String about) {
        this.title = title;
        this.category = category;
        this.time = time;
        this.duration = duration;
        this.price = price;
        this.location = location;
        this.about = about;
    }
}
