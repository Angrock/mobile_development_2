package ru.mirea.goncharov.movieproject.domain.repository;

import ru.mirea.goncharov.movieproject.domain.models.Movie;

public interface MovieRepository {
    boolean saveMovie(Movie movie);
    Movie getMovie();
}
