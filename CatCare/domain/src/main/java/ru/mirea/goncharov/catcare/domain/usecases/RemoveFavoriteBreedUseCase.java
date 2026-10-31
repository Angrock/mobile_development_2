package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class RemoveFavoriteBreedUseCase {
    private final BreedRepository breedRepository;

    public RemoveFavoriteBreedUseCase(BreedRepository breedRepository) {
        this.breedRepository = breedRepository;
    }

    public boolean execute(String breedId, User currentUser) {
        if (currentUser == null || currentUser.isGuest()) {
            return false;
        }
        return breedRepository.removeFavorite(breedId);
    }
}
