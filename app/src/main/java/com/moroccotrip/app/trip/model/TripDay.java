/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TripDay implements Serializable {
    private int dayNumber;
    private String date;
    private String title;
    private final List<TripActivity> activities = new ArrayList<>();

    public TripDay(int dayNumber, String date, String title) {
        this.dayNumber = dayNumber;
        this.date = date;
        this.title = title;
    }

    public int getDayNumber() { return dayNumber; }
    public void setDayNumber(int dayNumber) { this.dayNumber = dayNumber; }
    public String getDate() { return date; }
    public String getTitle() { return title; }
    public List<TripActivity> getActivities() { return activities; }

    public void updateInfo(String date, String title) {
        this.date = date;
        this.title = title;
    }

    public void addActivity(TripActivity activity) { activities.add(activity); }
    public void removeActivity(TripActivity activity) { activities.remove(activity); }
}
