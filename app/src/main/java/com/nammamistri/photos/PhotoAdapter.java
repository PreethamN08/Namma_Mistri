package com.nammamistri.photos;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.nammamistri.R;
import com.nammamistri.database.SitePhoto;

import java.io.File;
import java.util.List;

/**
 * PhotoAdapter - RecyclerView adapter for the photo grid.
 *
 * Displays photos in a 2-column grid using Glide for efficient image loading.
 * Supports long-press to delete.
 */
public class PhotoAdapter extends RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder> {

    private final List<SitePhoto> photos;
    private final OnPhotoLongClickListener longClickListener;

    /**
     * Interface for long-press on a photo (used for delete).
     */
    public interface OnPhotoLongClickListener {
        void onPhotoLongClick(SitePhoto photo);
    }

    public PhotoAdapter(List<SitePhoto> photos, OnPhotoLongClickListener longClickListener) {
        this.photos = photos;
        this.longClickListener = longClickListener;
    }

    @NonNull
    @Override
    public PhotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_photo, parent, false);
        return new PhotoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PhotoViewHolder holder, int position) {
        SitePhoto photo = photos.get(position);
        holder.bind(photo, longClickListener);
    }

    @Override
    public int getItemCount() {
        return photos.size();
    }

    /**
     * ViewHolder for photo grid items.
     */
    static class PhotoViewHolder extends RecyclerView.ViewHolder {

        private final ImageView ivPhoto;
        private final TextView tvCaption;
        private final TextView tvDate;

        public PhotoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPhoto   = itemView.findViewById(R.id.iv_photo);
            tvCaption = itemView.findViewById(R.id.tv_photo_caption);
            tvDate    = itemView.findViewById(R.id.tv_photo_date);
        }

        public void bind(SitePhoto photo, OnPhotoLongClickListener listener) {
            // Load image using Glide (handles caching and memory efficiently)
            Glide.with(itemView.getContext())
                    .load(new File(photo.getFilePath()))
                    .centerCrop()
                    .placeholder(R.drawable.ic_photo_placeholder)
                    .error(R.drawable.ic_photo_placeholder)
                    .into(ivPhoto);

            // Show caption if available
            if (photo.getCaption() != null && !photo.getCaption().isEmpty()) {
                tvCaption.setText(photo.getCaption());
                tvCaption.setVisibility(View.VISIBLE);
            } else {
                tvCaption.setVisibility(View.GONE);
            }

            tvDate.setText(photo.getDateTaken());

            // Long press to delete
            itemView.setOnLongClickListener(v -> {
                listener.onPhotoLongClick(photo);
                return true;
            });
        }
    }
}
