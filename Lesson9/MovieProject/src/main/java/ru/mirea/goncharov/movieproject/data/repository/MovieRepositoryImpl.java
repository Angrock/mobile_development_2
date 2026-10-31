package ru.mirea.goncharov.movieproject.data.repository;

import android.content.Context;
import android.content.SharedPreferences;

import ru.mirea.goncharov.movieproject.domain.models.Movie;
import ru.mirea.goncharov.movieproject.domain.repository.MovieRepository;

public class MovieRepositoryImpl implements MovieRepository {
    private static final String PREFS_NAME = "favorite_movie_prefs";
    private static final String KEY_MOVIE_ID = "key_movie_id";
    private static final String KEY_MOVIE_NAME = "key_movie_name";

    private final SharedPreferences sharedPreferences;

    public MovieRepositoryImpl(Context context) {
        this.sharedPreferences = context.getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    @Override
    public boolean saveMovie(Movie movie) {
        if (movie == null) {
            return false;
        }
        return sharedPreferences.edit()
                .putInt(KEY_MOVIE_ID, movie.getId())
                .putString(KEY_MOVIE_NAME, movie.getName())
                .commit();
    }

    @Override
    public Movie getMovie() {
        int id = sharedPreferences.getInt(KEY_MOVIE_ID, 1);
        String name = sharedPreferences.getString(KEY_MOVIE_NAME, "Game of thrones");
        return new Movie(id, name);
    }
}
