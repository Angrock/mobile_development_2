package ru.mirea.goncharov.catcare.presentation.viewmodels;

import android.text.TextUtils;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;
import ru.mirea.goncharov.catcare.domain.usecases.GetCurrentUserUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.LoginWithFirebaseUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.RegisterWithFirebaseUseCase;
import ru.mirea.goncharov.catcare.domain.usecases.SignOutUseCase;

public class AuthViewModel extends ViewModel {

    private static final String TAG = AuthViewModel.class.getSimpleName();

    private final AuthRepository authRepository;
    private final LoginWithFirebaseUseCase loginUseCase;
    private final RegisterWithFirebaseUseCase registerUseCase;
    private final GetCurrentUserUseCase getCurrentUserUseCase;
    private final SignOutUseCase signOutUseCase;

    private final MutableLiveData<User> currentUserLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> authErrorLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> authSuccessLiveData = new MutableLiveData<>();

    public AuthViewModel(AuthRepository authRepository,
                         LoginWithFirebaseUseCase loginUseCase,
                         RegisterWithFirebaseUseCase registerUseCase,
                         GetCurrentUserUseCase getCurrentUserUseCase,
                         SignOutUseCase signOutUseCase) {
        Log.d(TAG, "AuthViewModel created");
        this.authRepository = authRepository;
        this.loginUseCase = loginUseCase;
        this.registerUseCase = registerUseCase;
        this.getCurrentUserUseCase = getCurrentUserUseCase;
        this.signOutUseCase = signOutUseCase;

        loadCurrentUser();
    }

    public LiveData<User> getCurrentUser() {
        return currentUserLiveData;
    }

    public LiveData<String> getAuthError() {
        return authErrorLiveData;
    }

    public LiveData<Boolean> getAuthSuccess() {
        return authSuccessLiveData;
    }

    public void loadCurrentUser() {
        User user = getCurrentUserUseCase.execute();
        currentUserLiveData.setValue(user);
    }

    public void login(String email, String password) {
        if (TextUtils.isEmpty(email) || !email.contains("@")) {
            authErrorLiveData.setValue("Введите корректный email");
            return;
        }
        if (TextUtils.isEmpty(password) || password.length() < 6) {
            authErrorLiveData.setValue("Пароль должен содержать не менее 6 символов");
            return;
        }

        User user = loginUseCase.execute(email, password);
        if (user != null) {
            currentUserLiveData.setValue(user);
            authSuccessLiveData.setValue(true);
        } else {
            authErrorLiveData.setValue("Ошибка аутентификации Firebase");
        }
    }

    public void register(String email, String password) {
        if (TextUtils.isEmpty(email) || !email.contains("@")) {
            authErrorLiveData.setValue("Введите корректный email");
            return;
        }
        if (TextUtils.isEmpty(password) || password.length() < 6) {
            authErrorLiveData.setValue("Пароль должен быть от 6 символов");
            return;
        }

        String username = email.split("@")[0];
        User user = registerUseCase.execute(username, email, password);
        if (user != null) {
            currentUserLiveData.setValue(user);
            authSuccessLiveData.setValue(true);
        } else {
            authErrorLiveData.setValue("Ошибка регистрации");
        }
    }

    public void loginAsGuest() {
        authRepository.loginAsGuest();
        loadCurrentUser();
        authSuccessLiveData.setValue(true);
    }

    public void signOut() {
        signOutUseCase.execute();
        currentUserLiveData.setValue(null);
    }

    @Override
    protected void onCleared() {
        Log.d(TAG, "AuthViewModel cleared");
        super.onCleared();
    }
}
