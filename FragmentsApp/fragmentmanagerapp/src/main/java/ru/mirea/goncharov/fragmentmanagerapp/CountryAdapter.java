package ru.mirea.goncharov.fragmentmanagerapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.CountryViewHolder> {

    public interface OnCountryClickListener {
        void onCountryClick(Country country);
    }

    private final List<Country> countries;
    private final OnCountryClickListener listener;

    public CountryAdapter(List<Country> countries, OnCountryClickListener listener) {
        this.countries = countries;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CountryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_country, parent, false);
        return new CountryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CountryViewHolder holder, int position) {
        Country country = countries.get(position);
        holder.textFlagEmoji.setText(country.getFlagEmoji());
        holder.textCountryName.setText(country.getName());
        holder.textCountryCapital.setText(String.format("Столица: %s | Население: %s", country.getCapital(), country.getPopulation()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCountryClick(country);
            }
        });
    }

    @Override
    public int getItemCount() {
        return countries.size();
    }

    public static class CountryViewHolder extends RecyclerView.ViewHolder {
        final TextView textFlagEmoji;
        final TextView textCountryName;
        final TextView textCountryCapital;

        public CountryViewHolder(@NonNull View itemView) {
            super(itemView);
            textFlagEmoji = itemView.findViewById(R.id.textFlagEmoji);
            textCountryName = itemView.findViewById(R.id.textCountryName);
            textCountryCapital = itemView.findViewById(R.id.textCountryCapital);
        }
    }
}
