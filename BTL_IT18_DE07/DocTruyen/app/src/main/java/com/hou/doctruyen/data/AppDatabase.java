package com.hou.doctruyen.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * CSDL SQLite của ứng dụng. Tạo bảng và nạp dữ liệu mẫu ở lần chạy đầu tiên.
 */
public class AppDatabase extends SQLiteOpenHelper {

    public static final String DB_NAME = "doctruyen.db";
    public static final int DB_VERSION = 1;

    // Tên bảng
    public static final String T_CATEGORIES = "categories";
    public static final String T_STORIES = "stories";
    public static final String T_CHAPTERS = "chapters";
    public static final String T_FAVORITES = "favorites";
    public static final String T_PROGRESS = "reading_progress";

    private final Context appContext;

    public AppDatabase(Context context) {
        super(context.getApplicationContext(), DB_NAME, null, DB_VERSION);
        this.appContext = context.getApplicationContext();
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + T_CATEGORIES + " ("
                + "id INTEGER PRIMARY KEY,"
                + "name TEXT NOT NULL,"
                + "description TEXT,"
                + "icon_color INTEGER NOT NULL)");

        db.execSQL("CREATE TABLE " + T_STORIES + " ("
                + "id INTEGER PRIMARY KEY,"
                + "category_id INTEGER NOT NULL REFERENCES " + T_CATEGORIES + "(id) ON DELETE CASCADE,"
                + "title TEXT NOT NULL,"
                + "author TEXT NOT NULL,"
                + "summary TEXT,"
                + "status TEXT,"
                + "cover_color_start INTEGER NOT NULL,"
                + "cover_color_end INTEGER NOT NULL,"
                + "view_count INTEGER NOT NULL DEFAULT 0,"
                + "rating REAL NOT NULL DEFAULT 0,"
                + "featured INTEGER NOT NULL DEFAULT 0,"
                + "created_at INTEGER NOT NULL,"
                + "search_key TEXT NOT NULL)");
        db.execSQL("CREATE INDEX idx_stories_category ON " + T_STORIES + "(category_id)");

        db.execSQL("CREATE TABLE " + T_CHAPTERS + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "story_id INTEGER NOT NULL REFERENCES " + T_STORIES + "(id) ON DELETE CASCADE,"
                + "chapter_index INTEGER NOT NULL,"
                + "title TEXT NOT NULL,"
                + "content TEXT NOT NULL,"
                + "UNIQUE(story_id, chapter_index))");
        db.execSQL("CREATE INDEX idx_chapters_story ON " + T_CHAPTERS + "(story_id)");

        db.execSQL("CREATE TABLE " + T_FAVORITES + " ("
                + "story_id INTEGER PRIMARY KEY REFERENCES " + T_STORIES + "(id) ON DELETE CASCADE,"
                + "added_at INTEGER NOT NULL)");

        db.execSQL("CREATE TABLE " + T_PROGRESS + " ("
                + "story_id INTEGER PRIMARY KEY REFERENCES " + T_STORIES + "(id) ON DELETE CASCADE,"
                + "chapter_index INTEGER NOT NULL,"
                + "scroll_percent REAL NOT NULL DEFAULT 0,"
                + "updated_at INTEGER NOT NULL)");

        new SeedLoader(appContext).seed(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Phiên bản đầu tiên: xoá và tạo lại.
        db.execSQL("DROP TABLE IF EXISTS " + T_PROGRESS);
        db.execSQL("DROP TABLE IF EXISTS " + T_FAVORITES);
        db.execSQL("DROP TABLE IF EXISTS " + T_CHAPTERS);
        db.execSQL("DROP TABLE IF EXISTS " + T_STORIES);
        db.execSQL("DROP TABLE IF EXISTS " + T_CATEGORIES);
        onCreate(db);
    }
}
