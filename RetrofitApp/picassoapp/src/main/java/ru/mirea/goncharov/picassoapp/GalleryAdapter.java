package ru.mirea.goncharov.picassoapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;

import java.util.List;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.GalleryViewHolder> {

    private final Context context;
    private final List<GalleryItem> items;
    private final LayoutInflater inflater;

    private boolean circleCrop = false;
    private boolean resizeEnabled = true;
    private boolean placeholderEnabled = true;
    private int rotateDegrees = 0;

    public GalleryAdapter(Context context, List<GalleryItem> items) {
        this.context = context;
        this.items = items;
        this.inflater = LayoutInflater.from(context);
    }

    public void updateSettings(boolean circleCrop, boolean resizeEnabled, boolean placeholderEnabled, int rotateDegrees) {
        this.circleCrop = circleCrop;
        this.resizeEnabled = resizeEnabled;
        this.placeholderEnabled = placeholderEnabled;
        this.rotateDegrees = rotateDegrees;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public GalleryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_gallery_image, parent, false);
        return new GalleryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GalleryViewHolder holder, int position) {
        GalleryItem item = items.get(position);
        holder.textTitle.setText(item.getTitle());
        holder.textDetails.setText(item.getDescription());

        RequestCreator request = Picasso.get().load(item.getImageUrl());

        if (placeholderEnabled) {
            request.placeholder(R.drawable.ic_placeholder)
                   .error(R.drawable.ic_error_image);
        }

        if (resizeEnabled) {
            request.resize(400, 250).centerCrop();
        } else {
            request.fit().centerCrop();
        }

        if (rotateDegrees > 0) {
            request.rotate(rotateDegrees);
        }

        if (circleCrop) {
            request.transform(new CircleTransform());
        }

        request.into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class GalleryViewHolder extends RecyclerView.ViewHolder {
        final ImageView imageView;
        final TextView textTitle;
        final TextView textDetails;

        public GalleryViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageGalleryItem);
            textTitle = itemView.findViewById(R.id.textImageTitle);
            textDetails = itemView.findViewById(R.id.textImageDetails);
        }
    }
}
