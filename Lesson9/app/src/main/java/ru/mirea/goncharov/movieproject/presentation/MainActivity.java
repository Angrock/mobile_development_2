package ru.mirea.goncharov.movieproject.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import ru.mirea.goncharov.movieproject.R;
import ru.mirea.goncharov.movieproject.data.repository.MovieRepositoryImpl;
import ru.mirea.goncharov.movieproject.data.storage.MovieStorage;
import ru.mirea.goncharov.movieproject.data.storage.sharedprefs.SharedPrefMovieStorage;
import ru.mirea.goncharov.movieproject.domain.models.Movie;
import ru.mirea.goncharov.movieproject.domain.repository.MovieRepository;
import ru.mirea.goncharov.movieproject.domain.usecases.GetFavoriteFilmUseCase;
import ru.mirea.goncharov.movieproject.domain.usecases.SaveMovieToFavoriteUseCase;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText text = findViewById(R.id.editTextMovie);
        TextView textView = findViewById(R.id.textViewMovie);
        Button buttonSave = findViewById(R.id.buttonSaveMovie);
        Button buttonGet = findViewById(R.id.buttonGetMovie);

        // Инициализация хранилища данных и репозитория
        MovieStorage sharedPrefMovieStorage = new SharedPrefMovieStorage(this);
        MovieRepository movieRepository = new MovieRepositoryImpl(sharedPrefMovieStorage);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String movieName = text.getText().toString();
                boolean result = new SaveMovieToFavoriteUseCase(movieRepository)
                        .execute(new Movie(2, movieName));
                textView.setText(String.format("Save result %s", result));
                if (result) {
                    Toast.makeText(MainActivity.this, "Фильм сохранен в SharedPreferences!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Название фильма не может быть пустым!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonGet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Movie movie = new GetFavoriteFilmUseCase(movieRepository).execute();
                textView.setText(String.format("Save result %s", movie.getName()));
            }
        });
    }
}
