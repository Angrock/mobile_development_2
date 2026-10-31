package ru.mirea.goncharov.catcare.data.repository;

import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;

public class AuthRepositoryImpl implements AuthRepository {
    private User currentUser;

    public AuthRepositoryImpl() {
        this.currentUser = User.createGuest();
    }

    @Override
    public User login(String email, String password) {
        this.currentUser = new User("usr_101", "Andrey Goncharov", email, false);
        return currentUser;
    }

    @Override
    public User register(String username, String email, String password) {
        this.currentUser = new User("usr_102", username, email, false);
        return currentUser;
    }

    @Override
    public void logout() {
        this.currentUser = User.createGuest();
    }

    @Override
    public User getCurrentUser() {
        return currentUser;
    }
}
