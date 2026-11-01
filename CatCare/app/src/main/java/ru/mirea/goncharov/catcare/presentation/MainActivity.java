package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import java.util.List;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class MainActivity extends AppCompatActivity {

    private MainViewModel mainViewModel;

    private TextView textUserStatus;
    private TextView textOutput;
    private Button buttonLogout;
    private Button buttonLoadBreeds;
    private Button buttonTestClassifier;
    private Button buttonSaveFavorite;
    private Button buttonViewFavorites;

    private List<Breed> currentLoadedBreeds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textUserStatus = findViewById(R.id.textUserStatus);
        textOutput = findViewById(R.id.textOutput);
        buttonLogout = findViewById(R.id.buttonAuthToggle);
        buttonLoadBreeds = findViewById(R.id.buttonLoadBreeds);
        buttonTestClassifier = findViewById(R.id.buttonTestClassifier);
        buttonSaveFavorite = findViewById(R.id.buttonSaveFavorite);
        buttonViewFavorites = findViewById(R.id.buttonViewFavorites);

        // Инициализация ViewModel через кастомную фабрику
        CatCareViewModelFactory factory = new CatCareViewModelFactory(this);
        mainViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);

        // 1. Подписка на пользователя через LiveData
        mainViewModel.getCurrentUser().observe(this, new Observer<User>() {
            @Override
            public void onChanged(User user) {
                if (user == null) {
                    Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();
                    return;
                }
                if (user.isGuest()) {
                    textUserStatus.setText("Режим: ГОСТЬ (ограниченный доступ)");
                    buttonLogout.setText("Сменить аккаунт");
                } else {
                    textUserStatus.setText("Пользователь: " + user.getUsername() + " (" + user.getEmail() + ")");
                    buttonLogout.setText("Выйти из аккаунта");
                }
            }
        });

        // 2. Подписка на MediatorLiveData (объединение NetworkApi + Room DB)
        mainViewModel.getCatalogMediatorLiveData().observe(this, new Observer<List<Breed>>() {
            @Override
            public void onChanged(List<Breed> breeds) {
                currentLoadedBreeds = breeds;
                if (breeds == null || breeds.isEmpty()) {
                    return;
                }
                StringBuilder sb = new StringBuilder("=== КАТАЛОГ ПОРОД (MediatorLiveData: NetworkApi + Room DB) ===\n\n");
                for (Breed b : breeds) {
                    sb.append(b.isFavorite() ? "★ " : "• ")
                            .append(b.getName()).append(" (").append(b.getOrigin()).append(")\n")
                            .append("  Темперамент: ").append(b.getTemperament()).append("\n")
                            .append("  Продолжительность жизни: ").append(b.getLifeSpan()).append("\n\n");
                }
                textOutput.setText(sb.toString());
            }
        });

        // 3. Подписка на список избранного из Room DB
        mainViewModel.getFavoritesListLiveData().observe(this, new Observer<List<Breed>>() {
            @Override
            public void onChanged(List<Breed> favs) {
                if (favs == null || favs.isEmpty()) {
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

        // 4. Подписка на результат инференса TFLite классификатора
        mainViewModel.getClassificationResult().observe(this, new Observer<ClassificationResult>() {
            @Override
            public void onChanged(ClassificationResult res) {
                if (res != null) {
                    String msg = "=== ИНФЕРЕНС TFLite КЛАССИФИКАТОРА ===\n\n" +
                            "Порода: " + res.getLabel() + "\n" +
                            "Уверенность нейросети: " + res.getFormattedConfidence() + "\n" +
                            "Описание: " + res.getBreedDescription();
                    textOutput.setText(msg);
                }
            }
        });

        // 5. Подписка на информационные сообщения и статусы действий
        mainViewModel.getStatusMessage().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String message) {
                if (message != null) {
                    textOutput.setText(message);
                    Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Назначение слушателей событий UI
        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainViewModel.signOut();
            }
        });

        buttonLoadBreeds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Запуск загрузки через ViewModel -> MediatorLiveData объединит с Room DB
                mainViewModel.loadCatalogFromNetwork();
            }
        });

        buttonTestClassifier.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                byte[] mockImage = new byte[]{1, 2, 3, 4};
                mainViewModel.classifyImage(mockImage);
            }
        });

        buttonSaveFavorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentLoadedBreeds != null && !currentLoadedBreeds.isEmpty()) {
                    mainViewModel.saveBreedToFavorite(currentLoadedBreeds.get(0));
                } else {
                    mainViewModel.loadCatalogFromNetwork();
                    Toast.makeText(MainActivity.this, "Загрузите породы перед сохранением", Toast.LENGTH_SHORT).show();
                }
            }
        });

        buttonViewFavorites.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mainViewModel.loadFavorites();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        mainViewModel.refreshCurrentUser();
    }
}
