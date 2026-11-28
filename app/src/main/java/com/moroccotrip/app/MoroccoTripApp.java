package com.moroccotrip.app;

import android.app.Application;

import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.recommendations.RecommendationRepository;
import com.moroccotrip.app.trip.TripRepository;

/** Loads the app data once, before any screen opens. */
public class MoroccoTripApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        PlaceRepository.load(this);
        TripRepository.load(this);
        RecommendationRepository.load(this);

    }
}