package ru.mirea.goncharov.catcare.presentation.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.Breed;

public class BreedAdapter extends RecyclerView.Adapter<BreedViewHolder> {

    private final List<Breed> items = new ArrayList<>();
    private final BreedViewHolder.OnBreedClickListener clickListener;
    private final BreedViewHolder.OnFavoriteToggleListener favListener;

    public BreedAdapter(BreedViewHolder.OnBreedClickListener clickListener,
                        BreedViewHolder.OnFavoriteToggleListener favListener) {
        this.clickListener = clickListener;
        this.favListener = favListener;
    }

    public void setItems(List<Breed> newItems) {
        this.items.clear();
        if (newItems != null) {
            this.items.addAll(newItems);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BreedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_breed_card, parent, false);
        return new BreedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BreedViewHolder holder, int position) {
        holder.bind(items.get(position), clickListener, favListener);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
