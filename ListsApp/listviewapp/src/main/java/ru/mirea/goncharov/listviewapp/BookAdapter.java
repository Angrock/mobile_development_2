package ru.mirea.goncharov.listviewapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class BookAdapter extends ArrayAdapter<Book> {

    private final LayoutInflater inflater;

    static class ViewHolder {
        TextView titleView;
        TextView authorView;
        TextView genreYearView;
    }

    public BookAdapter(@NonNull Context context, @NonNull List<Book> books) {
        super(context, 0, books);
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_book, parent, false);
            holder = new ViewHolder();
            holder.titleView = convertView.findViewById(R.id.textBookTitle);
            holder.authorView = convertView.findViewById(R.id.textBookAuthor);
            holder.genreYearView = convertView.findViewById(R.id.textBookGenreYear);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Book book = getItem(position);
        if (book != null) {
            holder.titleView.setText(String.format("%d. %s", position + 1, book.getTitle()));
            holder.authorView.setText(String.format("Автор: %s", book.getAuthor()));
            holder.genreYearView.setText(String.format("Жанр: %s | Год: %d", book.getGenre(), book.getYear()));
        }

        return convertView;
    }
}
