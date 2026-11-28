/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;

import java.util.ArrayList;
import java.util.List;

public class CreateTripPlaceAdapter
        extends RecyclerView.Adapter<CreateTripPlaceAdapter.PlaceViewHolder> {

    public interface OnSelectionChangedListener {
        void onSelectionChanged();
    }

    private final List<Place> places = new ArrayList<>();
    private final OnSelectionChangedListener listener;

    public CreateTripPlaceAdapter(OnSelectionChangedListener listener) {
        this.listener = listener;
    }

    public void setPlaces(List<Place> newPlaces) {
        places.clear();

        if (newPlaces != null) {
            places.addAll(newPlaces);
        }

        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(
                R.layout.item_create_trip_place,
                parent,
                false
        );

        return new PlaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull PlaceViewHolder holder, int position) {

        Place place = places.get(position);

        holder.placeImage.setImageResource(place.getImage());
        holder.placeName.setText(place.getName());

        String price = place.getPriceLabel().isEmpty()
                ? ""
                : " · " + place.getPriceLabel();

        holder.placeMeta.setText(
                place.getCity() + " · " + place.getType() + price
        );

        holder.placeCheck.setOnCheckedChangeListener(null);
        holder.placeCheck.setChecked(
                TripSelection.contains(place.getId())
        );

        holder.itemView.setOnClickListener(
                v -> toggle(v.getContext(), place));

        holder.placeCheck.setOnClickListener(
                v -> toggle(v.getContext(), place));
    }

    private void toggle(Context context, Place place) {

        if (TripSelection.contains(place.getId())) {
            TripSelection.remove(place.getId());
        } else {
            TripSelection.add(context, place.getId());
        }

        notifyDataSetChanged();
    }
    @Override
    public int getItemCount() {
        return places.size();
    }

    static class PlaceViewHolder extends RecyclerView.ViewHolder {

        ImageView placeImage;
        TextView placeName;
        TextView placeMeta;
        CheckBox placeCheck;

        PlaceViewHolder(@NonNull View itemView) {
            super(itemView);

            placeImage = itemView.findViewById(R.id.placeImage);
            placeName = itemView.findViewById(R.id.placeName);
            placeMeta = itemView.findViewById(R.id.placeMeta);
            placeCheck = itemView.findViewById(R.id.placeCheck);
        }
    }
}
