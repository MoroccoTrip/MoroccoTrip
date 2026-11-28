/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.home;

import android.content.Intent;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.data.PlaceRepository;
import com.moroccotrip.app.destinations.ExploreDestinationsActivity;
import com.moroccotrip.app.destinations.PopularDestinationsActivity;
import com.moroccotrip.app.details.PlaceDetailsActivity;
import com.moroccotrip.app.navigation.BottomNavigationManager;
import com.moroccotrip.app.recommendations.RecommendationItem;
import com.moroccotrip.app.recommendations.RecommendationRepository;
import com.moroccotrip.app.search.SearchActivity;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        BottomNavigationManager.setup(this, "home");

        setupNavigation();
        showPopularPlaces();
        showRecommendedPlaces();
    }

    // =====================================================
    // SETUP
    // =====================================================



    private void setupNavigation() {
        findViewById(R.id.btnExploreDestinations).setOnClickListener(v ->
                startActivity(new Intent(this, ExploreDestinationsActivity.class)));

        findViewById(R.id.tvSeeAll).setOnClickListener(v ->
                startActivity(new Intent(this, PopularDestinationsActivity.class)));

        findViewById(R.id.tvSeeAllRecommended).setOnClickListener(v ->
                BottomNavigationManager.navigate(this, "recommendation"));

        findViewById(R.id.ivProfileAvatar).setOnClickListener(v ->
                BottomNavigationManager.navigate(this, "profile"));

        findViewById(R.id.btnSearch).setOnClickListener(v ->
                startActivity(new Intent(this, SearchActivity.class)));
    }

    // =====================================================
    // DATA
    // =====================================================

    private void showPopularPlaces() {
        List<HomePlaceAdapter.Card> cards = new ArrayList<>();


        List<Place> popular = PlaceRepository.getPopular(this);

        for (Place place : popular.subList(0, Math.min(3, popular.size()))) {
            String rating = "★ " + place.getRating()
                    + " (" + place.getReviews() + ")";
            cards.add(new HomePlaceAdapter.Card(place, rating));
        }

        showCards(R.id.rvPopular, cards);
    }

    private void showRecommendedPlaces() {
        List<HomePlaceAdapter.Card> cards = new ArrayList<>();
        List<RecommendationItem> recommendation = RecommendationRepository.getRecommendations(this);

        for (RecommendationItem item
                : recommendation.subList(0, Math.min(3, Math.min(2, recommendation.size())))) {
            String match = item.getMatchPercent() + "% match for you";
            cards.add(new HomePlaceAdapter.Card(item.getPlace(), match));
        }

        showCards(R.id.rvRecommended, cards);
    }

    private void showCards(int listId, List<HomePlaceAdapter.Card> cards) {
        RecyclerView list = findViewById(listId);
        list.setLayoutManager(new LinearLayoutManager(
                this, LinearLayoutManager.HORIZONTAL, false));
        list.setAdapter(new HomePlaceAdapter(cards, this::openDetails));
    }

    // =====================================================
    // NAVIGATION
    // =====================================================

    private void openDetails(String placeId) {
        PlaceDetailsActivity.start(this, placeId);
    }

    private void openSearch(String query) {
        Intent intent = new Intent(this, SearchActivity.class);
        intent.putExtra(SearchActivity.EXTRA_QUERY, query);
        startActivity(intent);
    }
}