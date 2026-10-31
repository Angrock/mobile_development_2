package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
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
import ru.mirea.goncharov.catcare.domain.usecases.RemoveFavoriteBreedUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SaveFavoriteBreedUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SignOutUseCase;

public class MainActivity extends AppCompatActivity {

    private AuthRepository authRepository;
    private BreedRepository breedRepository;
    private ClassifierRepository classifierRepository;

    private GetCurrentUserUseCase getCurrentUserUseCase;
    private SignOutUseCase signOutUseCase;
    private GetBreedsListUseCase getBreedsListUseCase;
    private SaveFavoriteBreedUseCase saveFavoriteBreedUseCase;
    private GetFavoriteBreedsUseCase getFavoriteBreedsUseCase;
    private RemoveFavoriteBreedUseCase removeFavoriteBreedUseCase;
    private ClassifyPetImageUseCase classifyPetImageUseCase;

    private TextView textUserStatus;
    private TextView textOutput;
    private Button buttonLogout;
    private Button buttonLoadBreeds;
    private Button buttonTestClassifier;
    private Button buttonSaveFavorite;
    private Button buttonViewFavorites;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализация слоя Data (репозитории с SharedPreferences, Room и NetworkApi)
        authRepository = new AuthRepositoryImpl(this);
        breedRepository = new BreedRepositoryImpl(this);
        classifierRepository = new ClassifierRepositoryImpl();

        // Инициализация слоя Domain (Use Cases)
        getCurrentUserUseCase = new GetCurrentUserUseCase(authRepository);
        signOutUseCase = new SignOutUseCase(authRepository);
        getBreedsListUseCase = new GetBreedsListUseCase(breedRepository);
        saveFavoriteBreedUseCase = new SaveFavoriteBreedUseCase(breedRepository);
        getFavoriteBreedsUseCase = new GetFavoriteBreedsUseCase(breedRepository);
        removeFavoriteBreedUseCase = new RemoveFavoriteBreedUseCase(breedRepository);
        classifyPetImageUseCase = new ClassifyPetImageUseCase(classifierRepository);

        textUserStatus = findViewById(R.id.textUserStatus);
        textOutput = findViewById(R.id.textOutput);
        buttonLogout = findViewById(R.id.buttonAuthToggle);
        buttonLoadBreeds = findViewById(R.id.buttonLoadBreeds);
        buttonTestClassifier = findViewById(R.id.buttonTestClassifier);
        buttonSaveFavorite = findViewById(R.id.buttonSaveFavorite);
        buttonViewFavorites = findViewById(R.id.buttonViewFavorites);

        updateUserStatusUi();

        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                signOutUseCase.execute();
                Toast.makeText(MainActivity.this, "Выход из профиля", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        buttonLoadBreeds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Запрос через NetworkApi + Room
                List<Breed> breeds = getBreedsListUseCase.execute();
                StringBuilder sb = new StringBuilder("=== КАТАЛОГ ПОРОД (NetworkApi + Room) ===\n\n");
                for (Breed b : breeds) {
                    sb.append(b.isFavorite() ? "★ " : "• ")
                            .append(b.getName()).append(" (").append(b.getOrigin()).append(")\n")
                            .append("  Темперамент: ").append(b.getTemperament()).append("\n")
                            .append("  Продолжительность жизни: ").append(b.getLifeSpan()).append("\n\n");
                }
                textOutput.setText(sb.toString());
            }
        });

        buttonTestClassifier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                byte[] mockImage = new byte[]{1, 2, 3, 4};
                ClassificationResult res = classifyPetImageUseCase.execute(mockImage);
                String msg = "=== ИНФЕРЕНС TFLite КЛАССИФИКАТОРА ===\n\n" +
                        "Порода: " + res.getLabel() + "\n" +
                        "Уверенность нейросети: " + res.getFormattedConfidence() + "\n" +
                        "Описание: " + res.getBreedDescription();
                textOutput.setText(msg);
            }
        });

        buttonSaveFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User current = getCurrentUserUseCase.execute();
                List<Breed> breeds = getBreedsListUseCase.execute();
                if (breeds.isEmpty()) return;

                Breed breedToSave = breeds.get(0); // Сиамская
                boolean ok = saveFavoriteBreedUseCase.execute(breedToSave, current);
                if (ok) {
                    textOutput.setText("Порода '" + breedToSave.getName() + "' успешно сохранена в базу данных Room!");
                    Toast.makeText(MainActivity.this, "Сохранено в Room DB!", Toast.LENGTH_SHORT).show();
                } else {
                    textOutput.setText("ОТКАЗ: Гость не может сохранять в Room БД! Войдите в аккаунт.");
                    Toast.makeText(MainActivity.this, "Требуется авторизация Firebase!", Toast.LENGTH_LONG).show();
                }
            }
        });

        buttonViewFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User current = getCurrentUserUseCase.execute();
                List<Breed> favs = getFavoriteBreedsUseCase.execute(current);
                if (current.isGuest()) {
                    textOutput.setText("Раздел избранного доступен только авторизованным пользователям.");
                    return;
                }
                if (favs.isEmpty()) {
                    textOutput.setText("В локальной базе Room пока нет избранных пород.\nНажмите '+ В избранное' для добавления.");
                    return;
                }
                StringBuilder sb = new StringBuilder("=== ИЗБРАННЫЕ ПОРОДЫ ИЗ ROOM DATABASE ===\n\n");
                for (Breed b : favs) {
                    sb.append("★ ").append(b.getName()).append(" (").append(b.getOrigin()).append(")\n")
                            .append("  ").append(b.getDescription()).append("\n\n");
                }
                textOutput.setText(sb.toString());
            }
        });
    }

    private void updateUserStatusUi() {
        User current = getCurrentUserUseCase.execute();
        if (current.isGuest()) {
            textUserStatus.setText("Режим: ГОСТЬ (ограниченный доступ)");
            buttonLogout.setText("Сменить аккаунт");
        } else {
            textUserStatus.setText("Пользователь: " + current.getUsername() + " (" + current.getEmail() + ")");
            buttonLogout.setText("Выйти из аккаунта");
        }
    }
}
