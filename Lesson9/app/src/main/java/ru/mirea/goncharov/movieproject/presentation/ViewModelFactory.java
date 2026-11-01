package ru.mirea.goncharov.movieproject.presentation;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.goncharov.movieproject.data.repository.MovieRepositoryImpl;
import ru.mirea.goncharov.movieproject.data.storage.MovieStorage;
import ru.mirea.goncharov.movieproject.data.storage.sharedprefs.SharedPrefMovieStorage;
import ru.mirea.goncharov.movieproject.domain.repository.MovieRepository;
import ru.mirea.goncharov.movieproject.domain.usecases.GetFavoriteFilmUseCase;
import ru.mirea.goncharov.movieproject.domain.usecases.SaveMovieToFavoriteUseCase;

public class ViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;

    public ViewModelFactory(Context context) {
        this.context = context.getApplicationContext();
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(MainViewModel.class)) {
            MovieStorage movieStorage = new SharedPrefMovieStorage(context);
            MovieRepository movieRepository = new MovieRepositoryImpl(movieStorage);
            GetFavoriteFilmUseCase getFavoriteFilmUseCase = new GetFavoriteFilmUseCase(movieRepository);
            SaveMovieToFavoriteUseCase saveMovieToFavoriteUseCase = new SaveMovieToFavoriteUseCase(movieRepository);
            return (T) new MainViewModel(getFavoriteFilmUseCase, saveMovieToFavoriteUseCase);
        }
        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
