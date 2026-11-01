package ru.mirea.goncharov.catcare.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.goncharov.catcare.R;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.presentation.adapters.BreedAdapter;
import ru.mirea.goncharov.catcare.presentation.viewmodels.CatCareViewModelFactory;
import ru.mirea.goncharov.catcare.presentation.viewmodels.MainViewModel;

public class MainActivity extends AppCompatActivity {

    private MainViewModel mainViewModel;
    private BreedAdapter breedAdapter;

    private TextView textUserStatus;
    private TextView textOutput;
    private Button buttonLogout;
    private Button buttonLoadBreeds;
    private Button buttonTestClassifier;
    private Button buttonViewFavorites;
    private RecyclerView recyclerViewBreeds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textUserStatus = findViewById(R.id.textUserStatus);
        textOutput = findViewById(R.id.textOutput);
        buttonLogout = findViewById(R.id.buttonAuthToggle);
        buttonLoadBreeds = findViewById(R.id.buttonLoadBreeds);
        buttonTestClassifier = findViewById(R.id.buttonTestClassifier);
        buttonViewFavorites = findViewById(R.id.buttonViewFavorites);
        recyclerViewBreeds = findViewById(R.id.recyclerViewBreeds);

        // Настройка RecyclerView для пород кошек
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerViewBreeds.setLayoutManager(layoutManager);
        recyclerViewBreeds.addItemDecoration(new DividerItemDecoration(this, layoutManager.getOrientation()));

        // Инициализация адаптера с обработчиками кликов
        breedAdapter = new BreedAdapter(
                breed -> {
                    // Клик на карточку породы
                    String info = String.format("Выбрана порода: %s (%s)\n%s",
                            breed.getName(), breed.getOrigin(), breed.getDescription());
                    textOutput.setText(info);
                    Toast.makeText(MainActivity.this, breed.getName(), Toast.LENGTH_SHORT).show();
                },
                breed -> {
                    // Клик на звезду избранного -> переключение в Room через ViewModel
                    mainViewModel.toggleFavoriteBreed(breed);
                }
        );
        recyclerViewBreeds.setAdapter(breedAdapter);

        // Инициализация ViewModel через кастомную фабрику
        CatCareViewModelFactory factory = new CatCareViewModelFactory(this);
        mainViewModel = new ViewModelProvider(this, factory).get(MainViewModel.class);

        // 1. Наблюдатель за пользователем
        mainViewModel.getCurrentUser().observe(this, user -> {
            if (user == null) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
                return;
            }
            if (user.isGuest()) {
                textUserStatus.setText("Режим: ГОСТЬ (ограниченный доступ)");
                buttonLogout.setText("Войти");
            } else {
                textUserStatus.setText("Пользователь: " + user.getUsername() + " (" + user.getEmail() + ")");
                buttonLogout.setText("Выйти");
            }
        });

        // 2. Наблюдатель за каталогом пород в MediatorLiveData (сеть + Room DB)
        mainViewModel.getCatalogMediatorLiveData().observe(this, breeds -> {
            if (breeds != null) {
                breedAdapter.setItems(breeds);
            }
        });

        // 3. Наблюдатель за списком избранного из Room DB
        mainViewModel.getFavoritesListLiveData().observe(this, favs -> {
            if (favs != null) {
                breedAdapter.setItems(favs);
            }
        });

        // 4. Наблюдатель за результатами инференса TFLite нейросети
        mainViewModel.getClassificationResult().observe(this, res -> {
            if (res != null) {
                String msg = "=== ИНФЕРЕНС TFLite КЛАССИФИКАТОРА ===\n" +
                        "Порода: " + res.getLabel() + " | Уверенность: " + res.getFormattedConfidence() + "\n" +
                        res.getBreedDescription();
                textOutput.setText(msg);
            }
        });

        // 5. Наблюдатель за статусами действий
        mainViewModel.getStatusMessage().observe(this, message -> {
            if (message != null) {
                textOutput.setText(message);
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });

        // Обработчики кнопок
        buttonLogout.setOnClickListener(v -> mainViewModel.signOut());

        buttonLoadBreeds.setOnClickListener(v -> {
            textOutput.setText("Загрузка полного каталога пород из NetworkApi...");
            mainViewModel.loadCatalogFromNetwork();
        });

        buttonViewFavorites.setOnClickListener(v -> mainViewModel.loadFavorites());

        buttonTestClassifier.setOnClickListener(v -> {
            byte[] mockImage = new byte[]{1, 2, 3, 4};
            mainViewModel.classifyImage(mockImage);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        mainViewModel.refreshCurrentUser();
    }
}
