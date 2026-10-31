package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;

public class LoginWithFirebaseUseCase {
    private final AuthRepository authRepository;

    public LoginWithFirebaseUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public User execute(String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.length() < 6) {
            return null;
        }
        return authRepository.login(email, password);
    }
}
