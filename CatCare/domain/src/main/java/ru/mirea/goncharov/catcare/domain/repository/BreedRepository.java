package ru.mirea.goncharov.catcare.domain.repository;

import java.util.List;
import ru.mirea.goncharov.catcare.domain.models.Breed;

public interface BreedRepository {
    List<Breed> getBreeds();
    Breed getBreedDetails(String breedId);
    boolean saveFavorite(Breed breed);
    List<Breed> getFavorites();
    boolean removeFavorite(String breedId);
}
