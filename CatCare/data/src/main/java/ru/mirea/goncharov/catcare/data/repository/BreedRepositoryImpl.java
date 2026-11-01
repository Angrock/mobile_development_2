package ru.mirea.goncharov.catcare.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.ArrayList;
import java.util.List;

import ru.mirea.goncharov.catcare.data.mappers.BreedMapper;
import ru.mirea.goncharov.catcare.data.models.BreedDataModel;
import ru.mirea.goncharov.catcare.data.storage.network.NetworkApi;
import ru.mirea.goncharov.catcare.data.storage.room.AppDatabase;
import ru.mirea.goncharov.catcare.data.storage.room.BreedDao;
import ru.mirea.goncharov.catcare.data.storage.room.FavoriteBreedEntity;
import ru.mirea.goncharov.catcare.data.storage.sharedprefs.ClientSharedPrefStorage;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class BreedRepositoryImpl implements BreedRepository {

    private final NetworkApi networkApi;
    private final BreedDao breedDao;
    private final ClientSharedPrefStorage clientStorage;

    public BreedRepositoryImpl(Context context) {
        this.networkApi = new NetworkApi();
        this.breedDao = AppDatabase.getInstance(context).breedDao();
        this.clientStorage = new ClientSharedPrefStorage(context);
    }

    @Override
    public List<Breed> getBreeds() {
        // Запрос данных из NetworkApi (сеть / JSON)
        List<BreedDataModel> dataModels = networkApi.fetchBreedsFromJson();
        List<Breed> result = new ArrayList<>();

        for (BreedDataModel dm : dataModels) {
            // Проверка, сохранена ли порода в Room
            boolean isFav = (breedDao.getById(dm.getId()) != null);
            result.add(BreedMapper.fromDataModel(dm, isFav));
        }
        return result;
    }

    @Override
    public Breed getBreedDetails(String breedId) {
        List<Breed> all = getBreeds();
        for (Breed b : all) {
            if (b.getId().equalsIgnoreCase(breedId)) {
                return b;
            }
        }
        return all.isEmpty() ? null : all.get(0);
    }

    @Override
    public boolean saveFavorite(Breed breed) {
        if (breed == null || clientStorage.isGuest()) {
            return false;
        }
        // Сохранение в базу данных Room
        FavoriteBreedEntity entity = BreedMapper.toEntity(breed);
        breedDao.insert(entity);
        return true;
    }

    @Override
    public List<Breed> getFavorites() {
        if (clientStorage.isGuest()) {
            return new ArrayList<>();
        }
        // Извлечение из базы данных Room
        List<FavoriteBreedEntity> entities = breedDao.getAllFavorites();
        List<Breed> result = new ArrayList<>();
        for (FavoriteBreedEntity e : entities) {
            result.add(BreedMapper.fromEntity(e));
        }
        return result;
    }

    @Override
    public boolean removeFavorite(String breedId) {
        if (clientStorage.isGuest()) {
            return false;
        }
        breedDao.deleteById(breedId);
        return true;
    }

    /**
     * Реактивный источник данных из базы данных Room (LiveData)
     */
    public LiveData<List<FavoriteBreedEntity>> getFavoritesLive() {
        return breedDao.getAllFavoritesLive();
    }
}
