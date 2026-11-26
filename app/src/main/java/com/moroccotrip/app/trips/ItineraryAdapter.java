package com.moroccotrip.app.trips;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;

import java.util.List;

public class ItineraryAdapter extends RecyclerView.Adapter<ItineraryAdapter.ViewHolder> {

    private final List<ItineraryActivityItem> activities;

    public ItineraryAdapter(List<ItineraryActivityItem> activities) {
        this.activities = activities;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_itinerary_activity, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ItineraryActivityItem item = activities.get(position);
        holder.tvActivityTime.setText(item.getTimeSlot());
        holder.tvActivityTitle.setText(item.getTitle());
        holder.tvActivityCategory.setText(item.getCategory());
        holder.tvActivityRatingPrice.setText(item.getRatingAndPrice());
        holder.ivActivityThumb.setImageResource(item.getImageResId());

        holder.tvActionEdit.setOnClickListener(v -> Toast.makeText(
                v.getContext(), "Edit " + item.getTitle(), Toast.LENGTH_SHORT).show());

        holder.tvActionMove.setOnClickListener(v -> Toast.makeText(
                v.getContext(), "Move " + item.getTitle(), Toast.LENGTH_SHORT).show());

        holder.tvActionRemove.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                activities.remove(pos);
                notifyItemRemoved(pos);
            }
        });
    }

    @Override
    public int getItemCount() {
        return activities.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvActivityTime, tvActivityTitle, tvActivityCategory, tvActivityRatingPrice;
        TextView tvActionEdit, tvActionMove, tvActionRemove;
        ImageView ivActivityThumb;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvActivityTime = itemView.findViewById(R.id.tvActivityTime);
            tvActivityTitle = itemView.findViewById(R.id.tvActivityTitle);
            tvActivityCategory = itemView.findViewById(R.id.tvActivityCategory);
            tvActivityRatingPrice = itemView.findViewById(R.id.tvActivityRatingPrice);
            tvActionEdit = itemView.findViewById(R.id.tvActionEdit);
            tvActionMove = itemView.findViewById(R.id.tvActionMove);
            tvActionRemove = itemView.findViewById(R.id.tvActionRemove);
            ivActivityThumb = itemView.findViewById(R.id.ivActivityThumb);
        }
    }
}