package com.hou.doctruyen.data;

import android.content.Context;
import android.content.SharedPreferences;

/** Cài đặt trang đọc (cỡ chữ, màu nền) lưu trong SharedPreferences. */
public class ReaderSettings {

    public static final int THEME_LIGHT = 0;
    public static final int THEME_SEPIA = 1;
    public static final int THEME_DARK = 2;

    public static final int MIN_FONT = 14;
    public static final int MAX_FONT = 30;
    private static final int DEFAULT_FONT = 19;

    private static final String PREFS = "reader_settings";
    private static final String KEY_FONT = "font_size";
    private static final String KEY_THEME = "theme";

    private final SharedPreferences prefs;

    public ReaderSettings(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public int getFontSize() {
        return prefs.getInt(KEY_FONT, DEFAULT_FONT);
    }

    public void setFontSize(int sp) {
        int v = Math.max(MIN_FONT, Math.min(MAX_FONT, sp));
        prefs.edit().putInt(KEY_FONT, v).apply();
    }

    public int getTheme() {
        return prefs.getInt(KEY_THEME, THEME_LIGHT);
    }

    public void setTheme(int theme) {
        prefs.edit().putInt(KEY_THEME, theme).apply();
    }
}
