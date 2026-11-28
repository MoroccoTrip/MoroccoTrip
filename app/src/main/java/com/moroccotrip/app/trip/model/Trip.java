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

public class Trip implements Serializable {
    private final String id;
    private String name;
    private String destination;
    private String startDate;
    private String endDate;
    private int budget;
    private int spent;
    private final List<TripDay> days = new ArrayList<>();

    public Trip(String id, String name, String destination,
                String startDate, String endDate, int budget, int spent) {
        this.id = id;
        this.name = name;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.spent = spent;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDestination() { return destination; }
    public String getStartDate() { return startDate; }
    public String getEndDate() { return endDate; }
    public int getBudget() { return budget; }
    public int getSpent() { return spent; }
    public int getRemaining() { return budget - spent; }
    public List<TripDay> getDays() { return days; }

    public int getActivityCount() {
        int count = 0;
        for (TripDay day : days) count += day.getActivities().size();
        return count;
    }

    /** Image of the first activity, or 0 when the trip has none. */
    public int getCoverImage() {
        for (TripDay day : days) {
            if (!day.getActivities().isEmpty()) return day.getActivities().get(0).getImageRes();
        }
        return 0;
    }

    /** Percentage of days that have at least one activity. */
    public int getPlanningProgress() {
        if (days.isEmpty()) return 0;
        int planned = 0;
        for (TripDay day : days) {
            if (!day.getActivities().isEmpty()) planned++;
        }
        return planned * 100 / days.size();
    }

    public void updateInfo(String name, String destination, String startDate, String endDate, int budget) {
        this.name = name;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
    }

    public void addDay(TripDay day) { days.add(day); }

    /** Removes the day and keeps day numbering continuous. */
    public void removeDay(TripDay day) {
        days.remove(day);
        for (int i = 0; i < days.size(); i++) {
            days.get(i).setDayNumber(i + 1);
        }
    }

    /** Returns the activity with this id, or null if there is none. */
    public TripActivity findActivity(String activityId) {
        for (TripDay day : days) {
            for (TripActivity activity : day.getActivities()) {
                if (activity.getId().equals(activityId)) return activity;
            }
        }
        return null;
    }

    /** Returns the day that contains this activity, or null if there is none. */
    public TripDay findDayOf(TripActivity activity) {
        for (TripDay day : days) {
            if (day.getActivities().contains(activity)) return day;
        }
        return null;
    }
}
