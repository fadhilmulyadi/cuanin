package com.diellabs.cuanin.util;

import android.content.Context;
import android.content.SharedPreferences;

public class PrefManager {
    private static final String PREF_NAME = "cuanin_prefs";
    private static final String KEY_FIRST_TIME = "is_first_time";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_PIN_HASH = "pin_hash";
    private static final String KEY_BIOMETRIC = "biometric_enabled";
    private static final String KEY_THEME = "theme_mode";

    private final SharedPreferences prefs;

    public PrefManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean isFirstTime() { return prefs.getBoolean(KEY_FIRST_TIME, true); }
    public void setFirstTime(boolean val) { prefs.edit().putBoolean(KEY_FIRST_TIME, val).apply(); }

    public String getUserName() { return prefs.getString(KEY_USER_NAME, ""); }
    public void setUserName(String name) { prefs.edit().putString(KEY_USER_NAME, name).apply(); }

    public String getPinHash() { return prefs.getString(KEY_PIN_HASH, ""); }
    public void setPinHash(String hash) { prefs.edit().putString(KEY_PIN_HASH, hash).apply(); }

    public boolean isBiometricEnabled() { return prefs.getBoolean(KEY_BIOMETRIC, false); }
    public void setBiometricEnabled(boolean val) { prefs.edit().putBoolean(KEY_BIOMETRIC, val).apply(); }

    public int getThemeMode() { return prefs.getInt(KEY_THEME, 0); }
    public void setThemeMode(int mode) { prefs.edit().putInt(KEY_THEME, mode).apply(); }

    public boolean isSetupComplete() {
        return !isFirstTime() && !getPinHash().isEmpty();
    }
}
