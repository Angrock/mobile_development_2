package ru.mirea.goncharov.catcare.domain.usecases;

import java.util.List;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;

public class GetBreedsListUseCase {
    private final BreedRepository breedRepository;

    public GetBreedsListUseCase(BreedRepository breedRepository) {
        this.breedRepository = breedRepository;
    }

    public List<Breed> execute() {
        return breedRepository.getBreeds();
    }
}
