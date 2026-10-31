package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class SaveFavoriteBreedUseCase {
    private final BreedRepository breedRepository;

    public SaveFavoriteBreedUseCase(BreedRepository breedRepository) {
        this.breedRepository = breedRepository;
    }

    public boolean execute(Breed breed, User currentUser) {
        if (currentUser == null || currentUser.isGuest()) {
            return false;
        }
        if (breed == null) {
            return false;
        }
        breed.setFavorite(true);
        return breedRepository.saveFavorite(breed);
    }
}
