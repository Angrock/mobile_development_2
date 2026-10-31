package ru.mirea.goncharov.catcare.presentation;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.data.repository.AuthRepositoryImpl;
import ru.mirea.goncharov.catcare.data.repository.BreedRepositoryImpl;
import ru.mirea.goncharov.catcare.data.repository.ClassifierRepositoryImpl;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;
import ru.mirea.goncharov.catcare.domain.repository.ClassifierRepository;
import ru.mirea.goncharov.catcare.domain.usecases.ClassifyPetImageUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetBreedsListUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetCurrentUserUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetFavoriteBreedsUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LoginUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LogoutUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SaveFavoriteBreedUseCase;

public class MainActivity extends AppCompatActivity {

    private AuthRepository authRepository;
    private BreedRepository breedRepository;
    private ClassifierRepository classifierRepository;

    private GetCurrentUserUseCase getCurrentUserUseCase;
    private LoginUseCase loginUseCase;
    private LogoutUseCase logoutUseCase;
    private GetBreedsListUseCase getBreedsListUseCase;
    private SaveFavoriteBreedUseCase saveFavoriteBreedUseCase;
    private GetFavoriteBreedsUseCase getFavoriteBreedsUseCase;
    private ClassifyPetImageUseCase classifyPetImageUseCase;

    private TextView textUserStatus;
    private TextView textOutput;
    private Button buttonAuthToggle;
    private Button buttonLoadBreeds;
    private Button buttonTestClassifier;
    private Button buttonSaveFavorite;
    private Button buttonViewFavorites;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация Data слоя (репозитории)
        authRepository = new AuthRepositoryImpl();
        breedRepository = new BreedRepositoryImpl();
        classifierRepository = new ClassifierRepositoryImpl();

        // Инициализация Domain слоя (Use Cases)
        getCurrentUserUseCase = new GetCurrentUserUseCase(authRepository);
        loginUseCase = new LoginUseCase(authRepository);
        logoutUseCase = new LogoutUseCase(authRepository);
        getBreedsListUseCase = new GetBreedsListUseCase(breedRepository);
        saveFavoriteBreedUseCase = new SaveFavoriteBreedUseCase(breedRepository);
        getFavoriteBreedsUseCase = new GetFavoriteBreedsUseCase(breedRepository);
        classifyPetImageUseCase = new ClassifyPetImageUseCase(classifierRepository);

        // UI компоненты
        textUserStatus = findViewById(R.id.textUserStatus);
        textOutput = findViewById(R.id.textOutput);
        buttonAuthToggle = findViewById(R.id.buttonAuthToggle);
        buttonLoadBreeds = findViewById(R.id.buttonLoadBreeds);
        buttonTestClassifier = findViewById(R.id.buttonTestClassifier);
        buttonSaveFavorite = findViewById(R.id.buttonSaveFavorite);
        buttonViewFavorites = findViewById(R.id.buttonViewFavorites);

        updateUserStatusUi();

        buttonAuthToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User current = getCurrentUserUseCase.execute();
                if (current.isGuest()) {
                    loginUseCase.execute("andrey_goncharov_05@mail.ru", "secret123");
                    Toast.makeText(MainActivity.this, "Вход выполнен: Andrey Goncharov", Toast.LENGTH_SHORT).show();
                } else {
                    logoutUseCase.execute();
                    Toast.makeText(MainActivity.this, "Переключено в гостевой режим", Toast.LENGTH_SHORT).show();
                }
                updateUserStatusUi();
            }
        });

        buttonLoadBreeds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<Breed> breeds = getBreedsListUseCase.execute();
                StringBuilder sb = new StringBuilder("=== КАТАЛОГ ПОРОД (TheCatAPI mock) ===\n\n");
                for (Breed b : breeds) {
                    sb.append("• ").append(b.getName())
                            .append(" (").append(b.getOrigin()).append(")\n")
                            .append("  Темперамент: ").append(b.getTemperament()).append("\n")
                            .append("  Продолжительность жизни: ").append(b.getLifeSpan()).append("\n\n");
                }
                textOutput.setText(sb.toString());
            }
        });

        buttonTestClassifier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                byte[] sampleImage = new byte[]{1, 2, 3, 4}; // Симуляция фото
                ClassificationResult result = classifyPetImageUseCase.execute(sampleImage);
                String out = "=== РЕЗУЛЬТАТ TFLite КЛАССИФИКАЦИИ ===\n\n" +
                        "Порода: " + result.getLabel() + "\n" +
                        "Уверенность: " + result.getFormattedConfidence() + "\n" +
                        "Описание: " + result.getBreedDescription();
                textOutput.setText(out);
            }
        });

        buttonSaveFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User current = getCurrentUserUseCase.execute();
                List<Breed> breeds = getBreedsListUseCase.execute();
                if (breeds.isEmpty()) return;

                Breed breedToSave = breeds.get(0); // Мейн-кун или Сиамская
                boolean success = saveFavoriteBreedUseCase.execute(breedToSave, current);
                if (success) {
                    textOutput.setText("Порода '" + breedToSave.getName() + "' успешно добавлена в избранное (БД)!");
                    Toast.makeText(MainActivity.this, "Сохранено в избранное!", Toast.LENGTH_SHORT).show();
                } else {
                    textOutput.setText("ОШИБКА: Гость не может сохранять в избранное! Авторизуйтесь.");
                    Toast.makeText(MainActivity.this, "Требуется авторизация!", Toast.LENGTH_LONG).show();
                }
            }
        });

        buttonViewFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User current = getCurrentUserUseCase.execute();
                List<Breed> favorites = getFavoriteBreedsUseCase.execute(current);
                if (current.isGuest()) {
                    textOutput.setText("Раздел 'Избранное' доступен только авторизованным пользователям.");
                    return;
                }
                if (favorites.isEmpty()) {
                    textOutput.setText("Список избранных пород пуст. Нажмите 'Добавить в избранное'.");
                    return;
                }
                StringBuilder sb = new StringBuilder("=== ИЗБРАННЫЕ ПОРОДЫ ПОЛЬЗОВАТЕЛЯ ===\n\n");
                for (Breed b : favorites) {
                    sb.append("★ ").append(b.getName()).append(" - ").append(b.getOrigin()).append("\n");
                }
                textOutput.setText(sb.toString());
            }
        });
    }

    private void updateUserStatusUi() {
        User current = getCurrentUserUseCase.execute();
        if (current.isGuest()) {
            textUserStatus.setText("Текущий режим: ГОСТЬ (ограниченный доступ)");
            buttonAuthToggle.setText("Войти в аккаунт");
        } else {
            textUserStatus.setText("Пользователь: " + current.getUsername() + " (" + current.getEmail() + ")");
            buttonAuthToggle.setText("Выйти из аккаунта");
        }
    }
}
