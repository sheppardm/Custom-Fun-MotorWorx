package com.example.customfunmotoworxapp.data;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "motoworx_session";
    private static final String KEY_ACTIVE_USER_ID = "active_user_id";

    private final SharedPreferences pref;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void setActiveUserId(long userId) {
        editor.putLong(KEY_ACTIVE_USER_ID, userId);
        editor.apply();
    }

    public long getActiveUserId() {
        return pref.getLong(KEY_ACTIVE_USER_ID, -1);
    }

    public boolean isLoggedIn() {
        return getActiveUserId() != -1;
    }

    public void logout() {
        editor.remove(KEY_ACTIVE_USER_ID);
        editor.apply();
    }
}