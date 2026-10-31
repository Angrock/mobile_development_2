package ru.mirea.goncharov.catcare.domain.usecases;

import java.util.Collections;
import java.util.List;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class GetFavoriteBreedsUseCase {
    private final BreedRepository breedRepository;

    public GetFavoriteBreedsUseCase(BreedRepository breedRepository) {
        this.breedRepository = breedRepository;
    }

    public List<Breed> execute(User currentUser) {
        if (currentUser == null || currentUser.isGuest()) {
            return Collections.emptyList();
        }
        return breedRepository.getFavorites();
    }
}
