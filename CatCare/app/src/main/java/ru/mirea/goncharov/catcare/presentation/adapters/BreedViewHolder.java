package ru.mirea.goncharov.catcare.presentation.adapters;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.Breed;

public class BreedViewHolder extends RecyclerView.ViewHolder {

    private final ImageView imageBreedAvatar;
    private final TextView textBreedName;
    private final TextView textBreedOriginLife;
    private final TextView textBreedTemperament;
    private final ImageView buttonFavoriteStar;

    public BreedViewHolder(@NonNull View itemView) {
        super(itemView);
        this.imageBreedAvatar = itemView.findViewById(R.id.imageBreedAvatar);
        this.textBreedName = itemView.findViewById(R.id.textBreedName);
        this.textBreedOriginLife = itemView.findViewById(R.id.textBreedOriginLife);
        this.textBreedTemperament = itemView.findViewById(R.id.textBreedTemperament);
        this.buttonFavoriteStar = itemView.findViewById(R.id.buttonFavoriteStar);
    }

    public void bind(Breed breed, OnBreedClickListener clickListener, OnFavoriteToggleListener favListener) {
        textBreedName.setText(breed.getName());
        textBreedOriginLife.setText(String.format("Страна: %s | Жизнь: %s", breed.getOrigin(), breed.getLifeSpan()));
        textBreedTemperament.setText(String.format("Темперамент: %s", breed.getTemperament()));

        // Asynchronous image loading with Picasso and caching
        if (breed.getImageUrl() != null && !breed.getImageUrl().trim().isEmpty()) {
            Picasso.get()
                    .load(breed.getImageUrl())
                    .placeholder(R.drawable.ic_cat_avatar)
                    .error(R.drawable.ic_cat_avatar)
                    .fit()
                    .centerCrop()
                    .into(imageBreedAvatar);
        } else {
            imageBreedAvatar.setImageResource(R.drawable.ic_cat_avatar);
        }

        if (breed.isFavorite()) {
            buttonFavoriteStar.setImageResource(R.drawable.ic_star_filled);
        } else {
            buttonFavoriteStar.setImageResource(R.drawable.ic_star_border);
        }

        itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onBreedClick(breed);
            }
        });

        buttonFavoriteStar.setOnClickListener(v -> {
            if (favListener != null) {
                favListener.onToggleFavorite(breed);
            }
        });
    }

    public interface OnBreedClickListener {
        void onBreedClick(Breed breed);
    }

    public interface OnFavoriteToggleListener {
        void onToggleFavorite(Breed breed);
    }
}
