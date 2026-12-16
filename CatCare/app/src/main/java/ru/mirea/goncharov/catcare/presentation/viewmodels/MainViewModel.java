package ru.mirea.goncharov.catcare.presentation.viewmodels;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import ru.mirea.goncharov.catcare.data.repository.BreedRepositoryImpl;
import ru.mirea.goncharov.catcare.data.storage.room.FavoriteBreedEntity;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.usecases.ClassifyPetImageUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetBreedsListUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetCurrentUserUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetFavoriteBreedsUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.RemoveFavoriteBreedUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SaveFavoriteBreedUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SignOutUseCase;

public class MainViewModel extends ViewModel {

    private static final String TAG = MainViewModel.class.getSimpleName();

    private final GetCurrentUserUseCase getCurrentUserUseCase;
    private final SignOutUseCase signOutUseCase;
    private final GetBreedsListUseCase getBreedsListUseCase;
    private final SaveFavoriteBreedUseCase saveFavoriteBreedUseCase;
    private final GetFavoriteBreedsUseCase getFavoriteBreedsUseCase;
    private final RemoveFavoriteBreedUseCase removeFavoriteBreedUseCase;
    private final ClassifyPetImageUseCase classifyPetImageUseCase;
    private final BreedRepositoryImpl breedRepositoryImpl;

    // Реактивные потоки
    private final MutableLiveData<User> currentUserLiveData = new MutableLiveData<>();
    private final MutableLiveData<ClassificationResult> classificationResultLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> statusMessageLiveData = new MutableLiveData<>();
    private final MutableLiveData<List<Breed>> favoritesListLiveData = new MutableLiveData<>();

    // Источники данных для MediatorLiveData
    private final MutableLiveData<List<Breed>> networkBreedsSource = new MutableLiveData<>();
    private final LiveData<List<FavoriteBreedEntity>> roomFavoritesSource;

    // Результирующий MediatorLiveData, объединяющий сеть (NetworkApi) и базу данных (Room DB)
    private final MediatorLiveData<List<Breed>> catalogMediatorLiveData = new MediatorLiveData<>();

    public MainViewModel(GetCurrentUserUseCase getCurrentUserUseCase,
                         SignOutUseCase signOutUseCase,
                         GetBreedsListUseCase getBreedsListUseCase,
                         SaveFavoriteBreedUseCase saveFavoriteBreedUseCase,
                         GetFavoriteBreedsUseCase getFavoriteBreedsUseCase,
                         RemoveFavoriteBreedUseCase removeFavoriteBreedUseCase,
                         ClassifyPetImageUseCase classifyPetImageUseCase,
                         BreedRepositoryImpl breedRepositoryImpl) {
        Log.d(TAG, "MainViewModel created");
        this.getCurrentUserUseCase = getCurrentUserUseCase;
        this.signOutUseCase = signOutUseCase;
        this.getBreedsListUseCase = getBreedsListUseCase;
        this.saveFavoriteBreedUseCase = saveFavoriteBreedUseCase;
        this.getFavoriteBreedsUseCase = getFavoriteBreedsUseCase;
        this.removeFavoriteBreedUseCase = removeFavoriteBreedUseCase;
        this.classifyPetImageUseCase = classifyPetImageUseCase;
        this.breedRepositoryImpl = breedRepositoryImpl;

        this.roomFavoritesSource = breedRepositoryImpl.getFavoritesLive();

        // Настройка MediatorLiveData: объединение двух реактивных потоков
        catalogMediatorLiveData.addSource(networkBreedsSource, breeds -> {
            mergeNetworkAndRoom(breeds, roomFavoritesSource.getValue());
        });

        catalogMediatorLiveData.addSource(roomFavoritesSource, favEntities -> {
            mergeNetworkAndRoom(networkBreedsSource.getValue(), favEntities);
        });

        refreshCurrentUser();
        loadCatalogFromNetwork();
    }

    private void mergeNetworkAndRoom(List<Breed> networkBreeds, List<FavoriteBreedEntity> favEntities) {
        if (networkBreeds == null) {
            return;
        }
        Set<String> favIds = new HashSet<>();
        if (favEntities != null) {
            for (FavoriteBreedEntity entity : favEntities) {
                favIds.add(entity.getId());
            }
        }

        List<Breed> merged = new ArrayList<>();
        for (Breed b : networkBreeds) {
            boolean isFav = favIds.contains(b.getId());
            merged.add(new Breed(
                    b.getId(),
                    b.getName(),
                    b.getTemperament(),
                    b.getOrigin(),
                    b.getDescription(),
                    b.getLifeSpan(),
                    b.getImageUrl(),
                    isFav
            ));
        }
        catalogMediatorLiveData.setValue(merged);
    }

    public LiveData<User> getCurrentUser() {
        return currentUserLiveData;
    }

    public LiveData<List<Breed>> getCatalogMediatorLiveData() {
        return catalogMediatorLiveData;
    }

    public LiveData<List<Breed>> getFavoritesListLiveData() {
        return favoritesListLiveData;
    }

    public LiveData<ClassificationResult> getClassificationResult() {
        return classificationResultLiveData;
    }

    public LiveData<String> getStatusMessage() {
        return statusMessageLiveData;
    }

    public void refreshCurrentUser() {
        User user = getCurrentUserUseCase.execute();
        currentUserLiveData.setValue(user);
    }

        public void loadCatalogFromNetwork() {
        new Thread(() -> {
            List<Breed> breeds = getBreedsListUseCase.execute();
            networkBreedsSource.postValue(breeds);
        }).start();
    }

    public void toggleFavoriteBreed(Breed breed) {
        User current = getCurrentUserUseCase.execute();
        if (current == null || current.isGuest()) {
            statusMessageLiveData.setValue("ОТКАЗ: Гость не может изменять избранное в Room БД! Войдите в аккаунт.");
            return;
        }

        if (breed.isFavorite()) {
            boolean ok = removeFavoriteBreedUseCase.execute(breed.getId(), current);
            if (ok) {
                statusMessageLiveData.setValue("Порода '" + breed.getName() + "' удалена из базы данных Room!");
            } else {
                statusMessageLiveData.setValue("Ошибка при удалении из базы данных Room");
            }
        } else {
            boolean ok = saveFavoriteBreedUseCase.execute(breed, current);
            if (ok) {
                statusMessageLiveData.setValue("Порода '" + breed.getName() + "' сохранена в базу данных Room!");
            } else {
                statusMessageLiveData.setValue("Ошибка при сохранении в базу данных Room");
            }
        }
    }

    public void saveBreedToFavorite(Breed breed) {
        toggleFavoriteBreed(breed);
    }

    public void loadFavorites() {
        User current = getCurrentUserUseCase.execute();
        if (current == null || current.isGuest()) {
            statusMessageLiveData.setValue("Раздел избранного доступен только авторизованным пользователям.");
            return;
        }
        List<Breed> favs = getFavoriteBreedsUseCase.execute(current);
        favoritesListLiveData.setValue(favs);
        if (favs.isEmpty()) {
            statusMessageLiveData.setValue("В базе данных Room пока нет избранных пород.");
        } else {
            statusMessageLiveData.setValue("Отображено " + favs.size() + " избранных пород из Room DB.");
        }
    }

    public void classifyImage(byte[] imageBytes) {
        new Thread(() -> {
            ClassificationResult result = classifyPetImageUseCase.execute(imageBytes);
            classificationResultLiveData.postValue(result);
        }).start();
    }

    public void signOut() {
        signOutUseCase.execute();
        currentUserLiveData.setValue(null);
    }

    @Override
    protected void onCleared() {
        Log.d(TAG, "MainViewModel cleared");
        super.onCleared();
    }
}
