package ru.mirea.goncharov.movieproject.presentation;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import ru.mirea.goncharov.movieproject.domain.models.Movie;
import ru.mirea.goncharov.movieproject.domain.usecases.GetFavoriteFilmUseCase;
import ru.mirea.goncharov.movieproject.domain.usecases.SaveMovieToFavoriteUseCase;

public class MainViewModel extends ViewModel {

    private static final String TAG = MainViewModel.class.getSimpleName();

    private final GetFavoriteFilmUseCase getFavoriteFilmUseCase;
    private final SaveMovieToFavoriteUseCase saveMovieToFavoriteUseCase;

    private final MutableLiveData<String> favoriteMovie = new MutableLiveData<>();

    public MainViewModel(GetFavoriteFilmUseCase getFavoriteFilmUseCase,
                         SaveMovieToFavoriteUseCase saveMovieToFavoriteUseCase) {
        Log.d(TAG, "MainViewModel created");
        this.getFavoriteFilmUseCase = getFavoriteFilmUseCase;
        this.saveMovieToFavoriteUseCase = saveMovieToFavoriteUseCase;
    }

    @Override
    protected void onCleared() {
        Log.d(TAG, "MainViewModel cleared");
        super.onCleared();
    }

    public LiveData<String> getFavoriteMovie() {
        return favoriteMovie;
    }

    public void executeSaveMovie(Movie movie) {
        boolean result = saveMovieToFavoriteUseCase.execute(movie);
        favoriteMovie.setValue(String.format("Save result %s", result));
    }

    public void executeGetFavoriteMovie() {
        Movie movie = getFavoriteFilmUseCase.execute();
        favoriteMovie.setValue(String.format("Save result %s", movie.getName()));
    }
}
