package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class GetBreedDetailsUseCase {
    private final BreedRepository breedRepository;

    public GetBreedDetailsUseCase(BreedRepository breedRepository) {
        this.breedRepository = breedRepository;
    }

    public Breed execute(String breedId) {
        if (breedId == null || breedId.trim().isEmpty()) {
            return null;
        }
        return breedRepository.getBreedDetails(breedId);
    }
}
