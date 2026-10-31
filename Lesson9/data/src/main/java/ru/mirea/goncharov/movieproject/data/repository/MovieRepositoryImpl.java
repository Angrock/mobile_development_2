package ru.mirea.goncharov.movieproject.data.repository;

import java.time.LocalDate;

import ru.mirea.goncharov.movieproject.data.storage.MovieStorage;
import ru.mirea.goncharov.movieproject.domain.models.Movie;
import ru.mirea.goncharov.movieproject.domain.repository.MovieRepository;

public class MovieRepositoryImpl implements MovieRepository {
    private final MovieStorage movieStorage;

    public MovieRepositoryImpl(MovieStorage movieStorage) {
        this.movieStorage = movieStorage;
    }

    @Override
    public boolean saveMovie(Movie movie) {
        if (movie == null) {
            return false;
        }
        return movieStorage.save(mapToStorage(movie));
    }

    @Override
    public Movie getMovie() {
        ru.mirea.goncharov.movieproject.data.storage.models.Movie movie = movieStorage.get();
        return mapToDomain(movie);
    }

    private ru.mirea.goncharov.movieproject.data.storage.models.Movie mapToStorage(Movie movie) {
        String name = movie.getName();
        return new ru.mirea.goncharov.movieproject.data.storage.models.Movie(movie.getId(), name, LocalDate.now().toString());
    }

    private Movie mapToDomain(ru.mirea.goncharov.movieproject.data.storage.models.Movie movie) {
        String name = movie.getName();
        return new Movie(movie.getId(), name);
    }
}
