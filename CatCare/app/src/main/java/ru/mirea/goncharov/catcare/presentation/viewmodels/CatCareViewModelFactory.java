package ru.mirea.goncharov.catcare.presentation.viewmodels;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import ru.mirea.goncharov.catcare.data.repository.AuthRepositoryImpl;
import ru.mirea.goncharov.catcare.data.repository.BreedRepositoryImpl;
import ru.mirea.goncharov.catcare.data.repository.ClassifierRepositoryImpl;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;
import ru.mirea.goncharov.catcare.domain.repository.ClassifierRepository;
import ru.mirea.goncharov.catcare.domain.usecases.ClassifyPetImageUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetBreedsListUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetCurrentUserUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.GetFavoriteBreedsUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LoginWithFirebaseUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.RegisterWithFirebaseUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.RemoveFavoriteBreedUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SaveFavoriteBreedUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SignOutUseCase;

public class CatCareViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;

    public CatCareViewModelFactory(Context context) {
        this.context = context.getApplicationContext();
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(AuthViewModel.class)) {
            AuthRepository authRepository = new AuthRepositoryImpl(context);
            LoginWithFirebaseUseCase loginUseCase = new LoginWithFirebaseUseCase(authRepository);
            RegisterWithFirebaseUseCase registerUseCase = new RegisterWithFirebaseUseCase(authRepository);
            GetCurrentUserUseCase getCurrentUserUseCase = new GetCurrentUserUseCase(authRepository);
            SignOutUseCase signOutUseCase = new SignOutUseCase(authRepository);

            return (T) new AuthViewModel(
                    authRepository,
                    loginUseCase,
                    registerUseCase,
                    getCurrentUserUseCase,
                    signOutUseCase
            );
        }

        if (modelClass.isAssignableFrom(MainViewModel.class)) {
            AuthRepository authRepository = new AuthRepositoryImpl(context);
            BreedRepositoryImpl breedRepository = new BreedRepositoryImpl(context);
            ClassifierRepository classifierRepository = new ClassifierRepositoryImpl(context);

            GetCurrentUserUseCase getCurrentUserUseCase = new GetCurrentUserUseCase(authRepository);
            SignOutUseCase signOutUseCase = new SignOutUseCase(authRepository);
            GetBreedsListUseCase getBreedsListUseCase = new GetBreedsListUseCase(breedRepository);
            SaveFavoriteBreedUseCase saveFavoriteBreedUseCase = new SaveFavoriteBreedUseCase(breedRepository);
            GetFavoriteBreedsUseCase getFavoriteBreedsUseCase = new GetFavoriteBreedsUseCase(breedRepository);
            RemoveFavoriteBreedUseCase removeFavoriteBreedUseCase = new RemoveFavoriteBreedUseCase(breedRepository);
            ClassifyPetImageUseCase classifyPetImageUseCase = new ClassifyPetImageUseCase(classifierRepository);

            return (T) new MainViewModel(
                    getCurrentUserUseCase,
                    signOutUseCase,
                    getBreedsListUseCase,
                    saveFavoriteBreedUseCase,
                    getFavoriteBreedsUseCase,
                    removeFavoriteBreedUseCase,
                    classifyPetImageUseCase,
                    breedRepository
            );
        }

        throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
    }
}
