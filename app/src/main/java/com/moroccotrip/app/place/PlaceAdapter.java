/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.place;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.FavoritesStore;
import com.moroccotrip.app.data.Place;
import com.moroccotrip.app.details.DetailsNavigator;

import java.util.List;

public class PlaceAdapter
        extends RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder> {

    private final List<Place> places;

    public PlaceAdapter(List<Place> places) {
        this.places = places;
    }

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_place_card, parent, false);
        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {

        Place place = places.get(position);

        holder.placeImage.setImageResource(place.getImage());
        holder.placeName.setText(place.getName());
        holder.placeDetails.setText(place.getCity() + " · " + place.getTags());
        holder.placeRating.setText(
                "★ " + place.getRating() + " (" + place.getReviews() + " reviews)");

        // ----- favorite heart (shared with the details screen) -----
        showFavorite(holder, FavoritesStore.isFavorite(holder.itemView.getContext(), place.getId()));

        holder.favoriteButton.setOnClickListener(v -> {
            boolean now = FavoritesStore.toggle(v.getContext(), place.getId());
            showFavorite(holder, now);
        });

        // ----- open details (Place/City -> place screen, Activity -> experience screen) -----
        holder.itemView.setOnClickListener(v -> DetailsNavigator.open(v.getContext(), place));
    }

    private void showFavorite(PlaceViewHolder holder, boolean favorite) {
        holder.favoriteButton.setImageResource(favorite
                ? R.drawable.ic_favorite_filled
                : R.drawable.ic_favorite_outline);
    }

    @Override
    public int getItemCount() {
        return places.size();
    }

    static class PlaceViewHolder extends RecyclerView.ViewHolder {

        ImageView placeImage;
        ImageButton favoriteButton;
        TextView placeName;
        TextView placeDetails;
        TextView placeRating;

        public PlaceViewHolder(@NonNull View itemView) {
            super(itemView);

            placeImage = itemView.findViewById(R.id.placeImage);
            favoriteButton = itemView.findViewById(R.id.favoriteButton);
            placeName = itemView.findViewById(R.id.placeName);
            placeDetails = itemView.findViewById(R.id.placeDetails);
            placeRating = itemView.findViewById(R.id.placeRating);
        }
    }
}
