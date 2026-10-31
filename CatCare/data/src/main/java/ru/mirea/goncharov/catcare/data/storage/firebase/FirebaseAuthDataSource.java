package ru.mirea.goncharov.catcare.data.storage.firebase;

import java.util.UUID;

import ru.mirea.goncharov.catcare.domain.models.User;

public class FirebaseAuthDataSource {

    public User signInWithEmailAndPassword(String email, String password) {
        String uid = "fb_uid_" + Math.abs(email.hashCode());
        String username = email.split("@")[0];
        return new User(uid, username, email, false);
    }

    public User createUserWithEmailAndPassword(String username, String email, String password) {
        String uid = "fb_uid_" + UUID.randomUUID().toString().substring(0, 8);
        return new User(uid, username, email, false);
    }

    public User signInAnonymously() {
        return User.createGuest();
    }
}
