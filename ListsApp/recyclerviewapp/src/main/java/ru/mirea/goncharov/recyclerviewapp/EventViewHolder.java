package ru.mirea.goncharov.recyclerviewapp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class EventViewHolder extends RecyclerView.ViewHolder {

    private final ImageView imageEvent;
    private final TextView textEventTitle;
    private final TextView textEventYear;
    private final TextView textEventDescription;

    public EventViewHolder(@NonNull View itemView) {
        super(itemView);
        this.imageEvent = itemView.findViewById(R.id.imageEvent);
        this.textEventTitle = itemView.findViewById(R.id.textEventTitle);
        this.textEventYear = itemView.findViewById(R.id.textEventYear);
        this.textEventDescription = itemView.findViewById(R.id.textEventDescription);
    }

    public void bind(HistoricalEvent event) {
        textEventTitle.setText(event.getTitle());
        textEventYear.setText(String.format("%s г. (%s)", event.getYear(), event.getEra()));
        textEventDescription.setText(event.getDescription());
    }
}
