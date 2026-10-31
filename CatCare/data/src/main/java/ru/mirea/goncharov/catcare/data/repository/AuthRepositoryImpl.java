package ru.mirea.goncharov.catcare.data.repository;

import android.content.Context;

import ru.mirea.goncharov.catcare.data.storage.firebase.FirebaseAuthDataSource;
import ru.mirea.goncharov.catcare.data.storage.sharedprefs.ClientSharedPrefStorage;
import ru.mirea.goncharov.catcare.domain.models.User;
import ru.mirea.goncharov.catcare.domain.repository.AuthRepository;

public class AuthRepositoryImpl implements AuthRepository {

    private final FirebaseAuthDataSource firebaseAuthDataSource;
    private final ClientSharedPrefStorage clientSharedPrefStorage;

    public AuthRepositoryImpl(Context context) {
        this.firebaseAuthDataSource = new FirebaseAuthDataSource();
        this.clientSharedPrefStorage = new ClientSharedPrefStorage(context);
    }

    @Override
    public User login(String email, String password) {
        User user = firebaseAuthDataSource.signInWithEmailAndPassword(email, password);
        clientSharedPrefStorage.saveSession(user.getId(), user.getUsername(), user.getEmail(), false, "token_" + user.getId());
        return user;
    }

    @Override
    public User register(String username, String email, String password) {
        User user = firebaseAuthDataSource.createUserWithEmailAndPassword(username, email, password);
        clientSharedPrefStorage.saveSession(user.getId(), user.getUsername(), user.getEmail(), false, "token_" + user.getId());
        return user;
    }

    @Override
    public User loginAsGuest() {
        User user = firebaseAuthDataSource.signInAnonymously();
        clientSharedPrefStorage.saveSession(user.getId(), user.getUsername(), "", true, "guest_token");
        return user;
    }

    @Override
    public void logout() {
        clientSharedPrefStorage.clearSession();
    }

    @Override
    public User getCurrentUser() {
        return new User(
                clientSharedPrefStorage.getUserId(),
                clientSharedPrefStorage.getUsername(),
                clientSharedPrefStorage.getEmail(),
                clientSharedPrefStorage.isGuest()
        );
    }
}
