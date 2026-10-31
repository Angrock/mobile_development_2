package ru.mirea.goncharov.catcare;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import ru.mirea.goncharov.catcare.data.repository.AuthRepositoryImpl;
import ru.mirea.goncharov.catcare.data.repository.BreedRepositoryImpl;
import ru.mirea.goncharov.catcare.data.repository.ClassifierRepositoryImpl;
import ru.mirea.goncharov.catcare.domain.models.Breed;
import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;
import ru.mirea.goncharov.catcare.domain.repository.BreedRepository;
import ru.mirea.goncharov.catcare.domain.repository.ClassifierRepository;
import ru.mirea.goncharov.catcare.domain.usecases.ClassifyPetImageUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetBreedsListUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetCurrentUserUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetFavoriteBreedsUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LoginUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LogoutUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SaveFavoriteBreedUseCase;

public class CatCareDomainTest {

    private AuthRepository authRepository;
    private BreedRepository breedRepository;
    private ClassifierRepository classifierRepository;

    @Before
    public void setUp() {
        authRepository = new AuthRepositoryImpl();
        breedRepository = new BreedRepositoryImpl();
        classifierRepository = new ClassifierRepositoryImpl();
    }

    @Test
    public void testInitialUserIsGuest() {
        GetCurrentUserUseCase useCase = new GetCurrentUserUseCase(authRepository);
        User user = useCase.execute();
        assertNotNull(user);
        assertTrue(user.isGuest());
    }

    @Test
    public void testLoginUseCase() {
        LoginUseCase useCase = new LoginUseCase(authRepository);
        User user = useCase.execute("test@example.com", "123456");
        assertNotNull(user);
        assertFalse(user.isGuest());
        assertEquals("test@example.com", user.getEmail());
    }

    @Test
    public void testGetBreedsListUseCase() {
        GetBreedsListUseCase useCase = new GetBreedsListUseCase(breedRepository);
        List<Breed> breeds = useCase.execute();
        assertNotNull(breeds);
        assertFalse(breeds.isEmpty());
        assertEquals(5, breeds.size());
    }

    @Test
    public void testGuestCannotSaveFavorite() {
        SaveFavoriteBreedUseCase saveUseCase = new SaveFavoriteBreedUseCase(breedRepository);
        User guest = User.createGuest();
        Breed breed = breedRepository.getBreeds().get(0);

        boolean result = saveUseCase.execute(breed, guest);
        assertFalse("Гость не должен иметь права сохранять в избранное", result);
    }

    @Test
    public void testAuthorizedUserCanSaveAndRetrieveFavorite() {
        LoginUseCase loginUseCase = new LoginUseCase(authRepository);
        User authUser = loginUseCase.execute("andrey@mail.ru", "qwerty123");

        SaveFavoriteBreedUseCase saveUseCase = new SaveFavoriteBreedUseCase(breedRepository);
        GetFavoriteBreedsUseCase getFavoritesUseCase = new GetFavoriteBreedsUseCase(breedRepository);

        Breed breed = breedRepository.getBreeds().get(1); // Мейн-кун
        boolean saved = saveUseCase.execute(breed, authUser);
        assertTrue(saved);

        List<Breed> favorites = getFavoritesUseCase.execute(authUser);
        assertEquals(1, favorites.size());
        assertEquals("Мейн-кун (Maine Coon)", favorites.get(0).getName());
    }

    @Test
    public void testClassifierUseCase() {
        ClassifyPetImageUseCase useCase = new ClassifyPetImageUseCase(classifierRepository);
        byte[] dummyImage = new byte[]{10, 20, 30};
        ClassificationResult result = useCase.execute(dummyImage);
        assertNotNull(result);
        assertEquals("Сиамская кошка (Siamese)", result.getLabel());
        assertTrue(result.getConfidence() > 0.9f);
    }
}
