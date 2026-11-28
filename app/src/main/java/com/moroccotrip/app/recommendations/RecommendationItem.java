    /**
     * MoroccoTrip
     *
     * @author Bilal Zouine Ikram Elkhauloufi
     * @project MoroccoTrip
     */

    package com.moroccotrip.app.recommendations;

    import com.moroccotrip.app.data.Place;

    public class RecommendationItem {
        private final Place place;
        private final int matchPercent;
        private final String reason;

        public RecommendationItem(Place place, int matchPercent, String reason) {
            this.place = place;
            this.matchPercent = matchPercent;
            this.reason = reason;
        }

        public Place getPlace() { return place; }
        public int getMatchPercent() { return matchPercent; }
        public String getReason() { return reason; }
    }