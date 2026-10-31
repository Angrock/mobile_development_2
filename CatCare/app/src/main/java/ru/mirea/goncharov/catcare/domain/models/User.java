package ru.mirea.goncharov.catcare.domain.models;

public class User {
    private final String id;
    private final String username;
    private final String email;
    private final boolean isGuest;

    public User(String id, String username, String email, boolean isGuest) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.isGuest = isGuest;
    }

    public static User createGuest() {
        return new User("guest_0", "Гость", "", true);
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public boolean isGuest() {
        return isGuest;
    }
}
