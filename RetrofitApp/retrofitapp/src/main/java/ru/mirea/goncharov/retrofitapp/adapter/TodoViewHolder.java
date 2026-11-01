package ru.mirea.goncharov.retrofitapp.adapter;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.goncharov.retrofitapp.R;

public class TodoViewHolder extends RecyclerView.ViewHolder {

    public final ImageView imageViewTodo;
    public final TextView textViewTitle;
    public final TextView textViewId;
    public final CheckBox checkBoxCompleted;

    public TodoViewHolder(@NonNull View itemView) {
        super(itemView);
        imageViewTodo = itemView.findViewById(R.id.imageViewTodo);
        textViewTitle = itemView.findViewById(R.id.textViewTitle);
        textViewId = itemView.findViewById(R.id.textViewId);
        checkBoxCompleted = itemView.findViewById(R.id.checkBoxCompleted);
    }
}
