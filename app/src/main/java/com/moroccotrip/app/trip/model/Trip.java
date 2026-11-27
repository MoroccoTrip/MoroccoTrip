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

    public void updateInfo(String name, String destination, String startDate, String endDate, int budget) {
        this.name = name;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
    }

    public void addDay(TripDay day) { days.add(day); }
    public void removeDay(TripDay day) { days.remove(day); }
}
