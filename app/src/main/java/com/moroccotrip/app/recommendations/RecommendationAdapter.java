/**
 * MoroccoTrip
 *
 * @author Bilal Zouine Ikram Elkhauloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.recommendations;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.trip.TripRepository;
import com.moroccotrip.app.trip.model.Trip;

import java.util.List;

public class RecommendationAdapter
        extends RecyclerView.Adapter<RecommendationAdapter.ViewHolder> {

    public interface OnAddToTripListener {
        void onAddToTrip(Place place);
    }

    private final List<RecommendationItem> items;
    private final OnAddToTripListener listener;

    public RecommendationAdapter(List<RecommendationItem> items,
                                 OnAddToTripListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recommendation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(items.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        private final ImageView image;
        private final TextView title;
        private final TextView subtitle;
        private final TextView rating;
        private final TextView matchBadge;
        private final TextView reason;
        private final TextView price;
        private final MaterialButton addButton;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.ivPlaceImage);
            title = itemView.findViewById(R.id.tvPlaceTitle);
            subtitle = itemView.findViewById(R.id.tvPlaceSubtitle);
            rating = itemView.findViewById(R.id.tvRating);
            matchBadge = itemView.findViewById(R.id.tvMatchBadge);
            reason = itemView.findViewById(R.id.tvReason);
            price = itemView.findViewById(R.id.tvPrice);
            addButton = itemView.findViewById(R.id.btnAddToTrip);
        }

        void bind(RecommendationItem item, OnAddToTripListener listener) {
            Place place = item.getPlace();

            bindPlace(place);
            bindRecommendation(item);
            bindAddButton(place, listener);
        }

        private void bindPlace(Place place) {
            Context context = itemView.getContext();

            image.setImageResource(place.getImage());
            title.setText(place.getName());
            subtitle.setText(context.getString(
                    R.string.recommendation_subtitle,
                    place.getCity(), place.getTags()));
            rating.setText(context.getString(
                    R.string.recommendation_rating,
                    place.getRating(), place.getReviews()));
            price.setText(place.getPriceLabel());
        }

        private void bindRecommendation(RecommendationItem item) {
            matchBadge.setText(itemView.getContext().getString(
                    R.string.recommendation_match,
                    item.getMatchPercent()));
            reason.setText(item.getReason());
        }

        private void bindAddButton(Place place, OnAddToTripListener listener) {
            boolean added = isInTargetTrip(place);

            addButton.setEnabled(!added);
            addButton.setText(added
                    ? R.string.recommendation_added
                    : R.string.recommendation_add_to_trip);
            addButton.setOnClickListener(v -> listener.onAddToTrip(place));
        }

        private boolean isInTargetTrip(Place place) {
            Trip trip = TripRepository.getTripForNewPlaces();
            return trip != null && TripRepository.containsPlace(trip, place);
        }
    }
}