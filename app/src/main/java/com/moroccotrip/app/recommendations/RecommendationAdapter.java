package com.moroccotrip.app.recommendations;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.moroccotrip.app.R;
import com.moroccotrip.app.trips.MyTripsActivity;

import java.util.List;

public class RecommendationAdapter extends RecyclerView.Adapter<RecommendationAdapter.ViewHolder> {

    private final List<RecommendationItem> items;

    public RecommendationAdapter(List<RecommendationItem> items) {
        this.items = items;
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
        RecommendationItem item = items.get(position);
        holder.ivPlaceImage.setImageResource(item.getImageResId());
        holder.tvPlaceTitle.setText(item.getTitle());
        holder.tvPlaceSubtitle.setText(item.getSubtitle());
        holder.tvRating.setText(item.getRatingText());
        holder.tvMatchBadge.setText(item.getMatchBadge());
        holder.tvReason.setText(item.getReason());
        holder.tvPrice.setText(item.getPrice());

        // Add to Trip button: shows a message, then opens the My Trips page
        holder.btnAddToTrip.setOnClickListener(v -> {
            Context context = v.getContext();
            Toast.makeText(
                    context,
                    item.getTitle() + " added to trip",
                    Toast.LENGTH_SHORT
            ).show();
            context.startActivity(new Intent(context, MyTripsActivity.class));
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPlaceImage;
        TextView tvPlaceTitle;
        TextView tvPlaceSubtitle;
        TextView tvRating;
        TextView tvMatchBadge;
        TextView tvReason;
        TextView tvPrice;
        MaterialButton btnAddToTrip;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPlaceImage = itemView.findViewById(R.id.ivPlaceImage);
            tvPlaceTitle = itemView.findViewById(R.id.tvPlaceTitle);
            tvPlaceSubtitle = itemView.findViewById(R.id.tvPlaceSubtitle);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvMatchBadge = itemView.findViewById(R.id.tvMatchBadge);
            tvReason = itemView.findViewById(R.id.tvReason);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnAddToTrip = itemView.findViewById(R.id.btnAddToTrip);
        }
    }
}