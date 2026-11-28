/**
 * MoroccoTrip
 *
 * @author Bilal Zouine, Ikram Elkhayloufi
 * @project MoroccoTrip
 */
package com.moroccotrip.app.trip;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.moroccotrip.app.R;
import com.moroccotrip.app.trip.model.Trip;
import com.moroccotrip.app.trip.model.TripActivity;
import com.moroccotrip.app.trip.model.TripDay;

import java.util.List;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.ViewHolder> {

    private final List<Trip> trips;
    private final String status;

    /** @param status label shown on every card, for example "Planned" */
    public TripAdapter(List<Trip> trips, String status) {
        this.trips = trips;
        this.status = status;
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
        holder.bind(trips.get(position), status);
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final ImageView image;
        private final TextView title;
        private final TextView meta;
        private final TextView budget;
        private final TextView status;
        private final ProgressBar progress;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.ivTripImage);
            title = itemView.findViewById(R.id.tvTripTitle);
            meta = itemView.findViewById(R.id.tvTripMeta);
            budget = itemView.findViewById(R.id.tvTripBudget);
            status = itemView.findViewById(R.id.tvTripStatus);
            progress = itemView.findViewById(R.id.pbTripProgress);
        }

        void bind(Trip trip, String statusLabel) {
            int cover = trip.getCoverImage();
            image.setImageResource(cover != 0 ? cover : R.drawable.culture1);
            title.setText(trip.getName());
            meta.setText(trip.getStartDate() + " – " + trip.getEndDate() + " · " + trip.getDestination()
                    + activityNames(trip));
            int count = trip.getActivityCount();
            budget.setText(TripFormats.dh(trip.getBudget()) + " · " + count
                    + (count == 1 ? " activity" : " activities"));
            status.setText(statusLabel);
            progress.setProgress(trip.getPlanningProgress());

            itemView.setOnClickListener(v -> v.getContext().startActivity(
                    TripDetailsActivity.newIntent(v.getContext(), trip.getId())));
        }

        /** A second line listing the activities, empty when there are none. */
        private static String activityNames(Trip trip) {
            StringBuilder names = new StringBuilder();
            for (TripDay day : trip.getDays()) {
                for (TripActivity activity : day.getActivities()) {
                    names.append(names.length() == 0 ? "\n" : ", ").append(activity.getTitle());
                }
            }
            return names.toString();
        }
    }
}
