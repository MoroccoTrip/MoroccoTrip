package com.moroccotrip.app.trips;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;

import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.ViewHolder> {

    private final List<TripItem> trips;

    public TripAdapter(List<TripItem> trips) {
        this.trips = trips;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_trip, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TripItem trip = trips.get(position);
        holder.ivTripImage.setImageResource(trip.getImageResId());
        holder.tvTripTitle.setText(trip.getTitle());
        holder.tvTripMeta.setText(trip.getMeta());
        holder.tvTripBudget.setText(trip.getBudgetAndActivities());
        holder.tvTripStatus.setText(trip.getStatus());
        holder.pbTripProgress.setProgress(trip.getProgress());

        holder.itemView.setOnClickListener(v -> Toast.makeText(
                v.getContext(),
                "Opening " + trip.getTitle(),
                Toast.LENGTH_SHORT
        ).show());
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivTripImage;
        TextView tvTripTitle;
        TextView tvTripMeta;
        TextView tvTripBudget;
        TextView tvTripStatus;
        ProgressBar pbTripProgress;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivTripImage = itemView.findViewById(R.id.ivTripImage);
            tvTripTitle = itemView.findViewById(R.id.tvTripTitle);
            tvTripMeta = itemView.findViewById(R.id.tvTripMeta);
            tvTripBudget = itemView.findViewById(R.id.tvTripBudget);
            tvTripStatus = itemView.findViewById(R.id.tvTripStatus);
            pbTripProgress = itemView.findViewById(R.id.pbTripProgress);
        }
    }
}