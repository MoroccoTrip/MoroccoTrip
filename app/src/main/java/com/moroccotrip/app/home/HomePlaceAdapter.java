/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.home;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.data.Place;

import java.util.List;

/** Horizontal place cards of the home screen. */
class HomePlaceAdapter extends RecyclerView.Adapter<HomePlaceAdapter.ViewHolder> {

    /** A place and the line shown under its name. */
    static class Card {
        final Place place;
        final String detail;

        Card(Place place, String detail) {
            this.place = place;
            this.detail = detail;
        }
    }

    interface OnPlaceClickListener {
        void onPlaceClick(String placeId);
    }

    private final List<Card> cards;
    private final OnPlaceClickListener listener;

    HomePlaceAdapter(List<Card> cards, OnPlaceClickListener listener) {
        this.cards = cards;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(com.moroccotrip.app.R.layout.item_home_place, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Card card = cards.get(position);

        holder.image.setImageResource(card.place.getImage());
        holder.image.setContentDescription(card.place.getName());
        holder.name.setText(card.place.getName());
        holder.detail.setText(card.detail);

        holder.itemView.setOnClickListener(v ->
                listener.onPlaceClick(card.place.getId()));
    }

    @Override
    public int getItemCount() {
        return cards.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView detail;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.ivHomePlace);
            name = itemView.findViewById(R.id.tvHomePlaceName);
            detail = itemView.findViewById(R.id.tvHomePlaceDetail);
        }
    }
}