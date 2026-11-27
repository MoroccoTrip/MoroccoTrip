/**
 * MoroccoTrip
 *
 * @author Bilal Zouine
 * @project MoroccoTrip
 */
package com.moroccotrip.app.details;

import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/** Full-width image pages for the ViewPager2 gallery. */
class GalleryImageAdapter extends RecyclerView.Adapter<GalleryImageAdapter.ImageHolder> {

    private final List<Integer> imageResIds;

    GalleryImageAdapter(List<Integer> imageResIds) {
        this.imageResIds = imageResIds;
    }

    @NonNull
    @Override
    public ImageHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ImageView image = new ImageView(parent.getContext());
        image.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT));
        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return new ImageHolder(image);
    }

    @Override
    public void onBindViewHolder(@NonNull ImageHolder holder, int position) {
        holder.image.setImageResource(imageResIds.get(position));
        // Later with URLs (Glide): Glide.with(holder.image).load(url).into(holder.image);
    }

    @Override
    public int getItemCount() {
        return imageResIds.size();
    }

    static class ImageHolder extends RecyclerView.ViewHolder {
        final ImageView image;

        ImageHolder(ImageView image) {
            super(image);
            this.image = image;
        }
    }
}
