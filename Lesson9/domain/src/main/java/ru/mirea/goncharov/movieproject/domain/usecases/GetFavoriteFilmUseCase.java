package ru.mirea.goncharov.movieproject.domain.usecases;

import ru.mirea.goncharov.movieproject.domain.models.Movie;
import ru.mirea.goncharov.movieproject.domain.repository.MovieRepository;

public class GetFavoriteFilmUseCase {
    private final MovieRepository movieRepository;

    public GetFavoriteFilmUseCase(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie execute() {
        return movieRepository.getMovie();
    }
}
