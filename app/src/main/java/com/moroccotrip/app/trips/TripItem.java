package com.moroccotrip.app.trips;
public class TripItem {
    private final String title;
    private final String meta;
    private final String budgetAndActivities;
    private final String status;
    private final int progress;
    private final int imageResId;

    public TripItem(String title, String meta, String budgetAndActivities,
                    String status, int progress, int imageResId) {
        this.title = title;
        this.meta = meta;
        this.budgetAndActivities = budgetAndActivities;
        this.status = status;
        this.progress = progress;
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public String getMeta() {
        return meta;
    }

    public String getBudgetAndActivities() {
        return budgetAndActivities;
    }

    public String getStatus() {
        return status;
    }

    public int getProgress() {
        return progress;
    }

    public int getImageResId() {
        return imageResId;
    }
}
