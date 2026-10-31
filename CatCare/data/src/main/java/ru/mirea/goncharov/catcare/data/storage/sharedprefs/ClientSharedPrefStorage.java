package ru.mirea.goncharov.catcare.data.storage.sharedprefs;

import android.content.Context;
import android.content.SharedPreferences;

public class ClientSharedPrefStorage {

    private static final String PREF_NAME = "catcare_client_prefs";
    private static final String KEY_USER_ID = "key_user_id";
    private static final String KEY_USERNAME = "key_username";
    private static final String KEY_EMAIL = "key_email";
    private static final String KEY_IS_GUEST = "key_is_guest";
    private static final String KEY_AUTH_TOKEN = "key_auth_token";
    private static final String KEY_LAST_LOGIN = "key_last_login";

    private final SharedPreferences prefs;

    public ClientSharedPrefStorage(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveSession(String userId, String username, String email, boolean isGuest, String token) {
        prefs.edit()
                .putString(KEY_USER_ID, userId)
                .putString(KEY_USERNAME, username)
                .putString(KEY_EMAIL, email)
                .putBoolean(KEY_IS_GUEST, isGuest)
                .putString(KEY_AUTH_TOKEN, token)
                .putLong(KEY_LAST_LOGIN, System.currentTimeMillis())
                .apply();
    }

    public String getUserId() {
        return prefs.getString(KEY_USER_ID, "guest_0");
    }

    public String getUsername() {
        return prefs.getString(KEY_USERNAME, "Гость");
    }

    public String getEmail() {
        return prefs.getString(KEY_EMAIL, "");
    }

    public boolean isGuest() {
        return prefs.getBoolean(KEY_IS_GUEST, true);
    }

    public String getAuthToken() {
        return prefs.getString(KEY_AUTH_TOKEN, "");
    }

    public long getLastLogin() {
        return prefs.getLong(KEY_LAST_LOGIN, 0);
    }

    public void clearSession() {
        prefs.edit().clear().apply();
    }
}
