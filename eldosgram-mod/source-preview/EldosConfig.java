/*
 * eldosgram — a mod of Telegram for Android.
 * Licensed under GNU GPL v2 or later, same as the rest of this project.
 *
 * Central place for every toggle the eldosgram mod adds. Values are kept in
 * their own SharedPreferences file so they never collide with stock Telegram
 * settings and survive app updates.
 */
package org.telegram.messenger;

import android.content.SharedPreferences;

public class EldosConfig {

    private static SharedPreferences prefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences("eldosgram_config", android.content.Context.MODE_PRIVATE);
    }

    // --- Приватность ---

    public static boolean hideTyping() {
        return prefs().getBoolean("hideTyping", false);
    }

    public static void setHideTyping(boolean value) {
        prefs().edit().putBoolean("hideTyping", value).apply();
    }

    public static boolean ghostMode() {
        return prefs().getBoolean("ghostMode", false);
    }

    public static void setGhostMode(boolean value) {
        prefs().edit().putBoolean("ghostMode", value).apply();
    }

    // --- Удобство ---

    public static boolean ignoreNoForwards() {
        return prefs().getBoolean("ignoreNoForwards", false);
    }

    public static void setIgnoreNoForwards(boolean value) {
        prefs().edit().putBoolean("ignoreNoForwards", value).apply();
    }

    // --- Интерфейс ---

    public static boolean hideSponsoredMessages() {
        return prefs().getBoolean("hideSponsoredMessages", true);
    }

    public static void setHideSponsoredMessages(boolean value) {
        prefs().edit().putBoolean("hideSponsoredMessages", value).apply();
    }

    // --- Видеть удалённые сообщения ---

    public static boolean keepDeletedMessages() {
        return prefs().getBoolean("keepDeletedMessages", true);
    }

    public static void setKeepDeletedMessages(boolean value) {
        prefs().edit().putBoolean("keepDeletedMessages", value).apply();
    }
}
