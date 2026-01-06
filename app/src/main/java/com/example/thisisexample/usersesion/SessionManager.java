package com.example.thisisexample.usersesion;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREFS_SESSION = "AppSession";
    private static final String KEY_CURRENT_USER_EMAIL = "currentUserEmail";

    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_SESSION, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void saveCurrentUser(String email) {
        editor.putString(KEY_CURRENT_USER_EMAIL, email);
        editor.apply();
    }

    public String getCurrentUserEmail() {
        return prefs.getString(KEY_CURRENT_USER_EMAIL, null); // Devuelve null si no hay nadie logueado
    }

    public void clearSession() {
        editor.remove(KEY_CURRENT_USER_EMAIL);
        editor.apply();
    }
}

