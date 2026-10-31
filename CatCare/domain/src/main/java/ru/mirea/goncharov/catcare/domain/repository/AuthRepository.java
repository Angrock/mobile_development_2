package ru.mirea.goncharov.catcare.domain.repository;

import ru.mirea.goncharov.catcare.domain.models.User;

public interface AuthRepository {
    User login(String email, String password);
    User register(String username, String email, String password);
    User loginAsGuest();
    void logout();
    User getCurrentUser();
}
