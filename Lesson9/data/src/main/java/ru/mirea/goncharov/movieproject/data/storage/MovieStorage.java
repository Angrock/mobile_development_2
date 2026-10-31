package ru.mirea.goncharov.movieproject.data.storage;

import ru.mirea.goncharov.movieproject.data.storage.models.Movie;

public interface MovieStorage {
    Movie get();
    boolean save(Movie movie);
}
