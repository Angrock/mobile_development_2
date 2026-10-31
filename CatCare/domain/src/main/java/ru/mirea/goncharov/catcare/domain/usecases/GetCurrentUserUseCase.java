package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;

public class GetCurrentUserUseCase {
    private final AuthRepository authRepository;

    public GetCurrentUserUseCase(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public User execute() {
        return authRepository.getCurrentUser();
    }
}
