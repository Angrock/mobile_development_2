package ru.mirea.goncharov.retrofitapp.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;

import java.util.List;

import ru.mirea.goncharov.retrofitapp.R;
import ru.mirea.goncharov.retrofitapp.models.Todo;

public class TodoAdapter extends RecyclerView.Adapter<TodoViewHolder> {

    private final Context context;
    private final List<Todo> todos;
    private final LayoutInflater layoutInflater;
    private final OnTodoStatusChangeListener statusChangeListener;

    // Picasso configuration options
    private boolean circleCropEnabled = false;
    private boolean resizeEnabled = false;
    private boolean placeholderEnabled = true;

    public interface OnTodoStatusChangeListener {
        void onTodoStatusChanged(Todo todo, boolean isCompleted, TodoViewHolder holder);
    }

    public TodoAdapter(Context context, List<Todo> todos, OnTodoStatusChangeListener statusChangeListener) {
        this.context = context;
        this.todos = todos;
        this.layoutInflater = LayoutInflater.from(context);
        this.statusChangeListener = statusChangeListener;
    }

    public void setPicassoOptions(boolean circleCrop, boolean resize, boolean placeholder) {
        this.circleCropEnabled = circleCrop;
        this.resizeEnabled = resize;
        this.placeholderEnabled = placeholder;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TodoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = layoutInflater.inflate(R.layout.item_todo, parent, false);
        return new TodoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TodoViewHolder holder, int position) {
        Todo todo = todos.get(position);

        holder.textViewTitle.setText(todo.getTitle());
        holder.textViewId.setText(String.format("ID: %d | User ID: %d", todo.getId(), todo.getUserId()));

        // Temporarily clear listener to prevent triggering during binding
        holder.checkBoxCompleted.setOnCheckedChangeListener(null);
        holder.checkBoxCompleted.setChecked(todo.getCompleted());

        // Attach user interaction listener
        holder.checkBoxCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (statusChangeListener != null) {
                statusChangeListener.onTodoStatusChanged(todo, isChecked, holder);
            }
        });

        // Load image with Picasso using dynamic configuration parameters
        RequestCreator request = Picasso.get().load(todo.getImageUrl());

        if (placeholderEnabled) {
            request.placeholder(R.drawable.ic_placeholder)
                   .error(R.drawable.ic_error_image);
        }

        if (resizeEnabled) {
            request.resize(180, 180).centerCrop();
        } else {
            request.fit().centerCrop();
        }

        if (circleCropEnabled) {
            request.transform(new CircleTransform());
        }

        request.into(holder.imageViewTodo);
    }

    @Override
    public int getItemCount() {
        return todos != null ? todos.size() : 0;
    }
}
