package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;

public class RegisterWithFirebaseUseCase {
    private final AuthRepository authRepository;

    public RegisterWithFirebaseUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public User execute(String username, String email, String password) {
        if (username == null || username.trim().isEmpty() ||
            email == null || !email.contains("@") ||
            password == null || password.length() < 6) {
            return null;
        }
        return authRepository.register(username, email, password);
    }
}
