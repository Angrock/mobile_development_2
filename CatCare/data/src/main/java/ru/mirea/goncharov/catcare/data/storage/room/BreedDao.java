package ru.mirea.goncharov.catcare.data.storage.room;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface BreedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FavoriteBreedEntity breed);

    @Query("SELECT * FROM favorite_breeds ORDER BY timestamp DESC")
    List<FavoriteBreedEntity> getAllFavorites();

    @Query("SELECT * FROM favorite_breeds ORDER BY timestamp DESC")
    LiveData<List<FavoriteBreedEntity>> getAllFavoritesLive();

    @Query("SELECT * FROM favorite_breeds WHERE id = :breedId LIMIT 1")
    FavoriteBreedEntity getById(String breedId);

    @Query("DELETE FROM favorite_breeds WHERE id = :breedId")
    void deleteById(String breedId);

    @Query("DELETE FROM favorite_breeds")
    void clearAll();
}
