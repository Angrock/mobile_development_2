package ru.mirea.goncharov.catcare.domain;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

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
import ru.mirea.goncharov.catcare.domain.usecases.LoginWithFirebaseUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SaveFavoriteBreedUseCase;

public class CatCareDomainTest {

    private AuthRepository testAuthRepo;
    private BreedRepository testBreedRepo;
    private ClassifierRepository testClassifierRepo;

    @Before
    public void setUp() {
        testAuthRepo = new AuthRepository() {
            private User user = User.createGuest();

            @Override
            public User login(String email, String password) {
                user = new User("uid_1", "Andrey", email, false);
                return user;
            }

            @Override
            public User register(String username, String email, String password) {
                user = new User("uid_2", username, email, false);
                return user;
            }

            @Override
            public User loginAsGuest() {
                user = User.createGuest();
                return user;
            }

            @Override
            public void logout() {
                user = User.createGuest();
            }

            @Override
            public User getCurrentUser() {
                return user;
            }
        };

        testBreedRepo = new BreedRepository() {
            private final List<Breed> favs = new ArrayList<>();

            @Override
            public List<Breed> getBreeds() {
                List<Breed> list = new ArrayList<>();
                list.add(new Breed("siam", "Siamese", "Friendly", "Thailand", "Desc", "15", "img", false));
                return list;
            }

            @Override
            public Breed getBreedDetails(String breedId) {
                return getBreeds().get(0);
            }

            @Override
            public boolean saveFavorite(Breed breed) {
                favs.add(breed);
                return true;
            }

            @Override
            public List<Breed> getFavorites() {
                return new ArrayList<>(favs);
            }

            @Override
            public boolean removeFavorite(String breedId) {
                return favs.removeIf(b -> b.getId().equals(breedId));
            }
        };

        testClassifierRepo = new ClassifierRepository() {
            @Override
            public ClassificationResult classifyImage(byte[] imageBytes) {
                return new ClassificationResult("Siamese", 0.95f, "High probability");
            }
        };
    }

    @Test
    public void testGuestCannotSaveFavorite() {
        SaveFavoriteBreedUseCase useCase = new SaveFavoriteBreedUseCase(testBreedRepo);
        User guest = User.createGuest();
        Breed breed = testBreedRepo.getBreeds().get(0);

        boolean result = useCase.execute(breed, guest);
        assertFalse(result);
    }

    @Test
    public void testAuthUserCanSaveFavorite() {
        LoginWithFirebaseUseCase login = new LoginWithFirebaseUseCase(testAuthRepo);
        User user = login.execute("test@mail.ru", "123456");
        assertNotNull(user);
        assertFalse(user.isGuest());

        SaveFavoriteBreedUseCase saveUseCase = new SaveFavoriteBreedUseCase(testBreedRepo);
        GetFavoriteBreedsUseCase getFavsUseCase = new GetFavoriteBreedsUseCase(testBreedRepo);

        Breed breed = testBreedRepo.getBreeds().get(0);
        boolean ok = saveUseCase.execute(breed, user);
        assertTrue(ok);

        List<Breed> favs = getFavsUseCase.execute(user);
        assertEquals(1, favs.size());
    }

    @Test
    public void testClassifierInference() {
        ClassifyPetImageUseCase useCase = new ClassifyPetImageUseCase(testClassifierRepo);
        ClassificationResult result = useCase.execute(new byte[]{1, 2, 3});
        assertNotNull(result);
        assertEquals("Siamese", result.getLabel());
        assertTrue(result.getConfidence() > 0.9f);
    }
}
