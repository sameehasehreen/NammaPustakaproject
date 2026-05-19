package com.nammapustaka.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "NammaPustakaSession";
    private static final String KEY_ROLE = "role";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_SCHOOL_CODE = "school_code";
    private static final String KEY_LOGGED_IN = "logged_in";

    public static final String ROLE_TEACHER = "TEACHER";
    public static final String ROLE_STUDENT = "STUDENT";

    private final SharedPreferences prefs;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveSession(String role, int userId, String schoolCode) {
        prefs.edit()
                .putString(KEY_ROLE, role)
                .putInt(KEY_USER_ID, userId)
                .putString(KEY_SCHOOL_CODE, schoolCode)
                .putBoolean(KEY_LOGGED_IN, true)
                .apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean(KEY_LOGGED_IN, false);
    }

    public String getRole() { return prefs.getString(KEY_ROLE, ""); }
    public int getUserId() { return prefs.getInt(KEY_USER_ID, -1); }
    public String getSchoolCode() { return prefs.getString(KEY_SCHOOL_CODE, ""); }
    public boolean isTeacher() { return ROLE_TEACHER.equals(getRole()); }

    public void logout() {
        prefs.edit().clear().apply();
    }
}
