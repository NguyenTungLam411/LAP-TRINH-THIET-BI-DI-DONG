package com.hou.doctruyen.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Đọc file assets/stories.json và ghi vào SQLite. Chỉ chạy một lần trong onCreate của CSDL.
 */
class SeedLoader {

    private static final long DAY_MS = 24L * 60 * 60 * 1000;
    private final Context context;

    SeedLoader(Context context) {
        this.context = context;
    }

    void seed(SQLiteDatabase db) {
        try {
            JSONObject root = new JSONObject(readAsset("stories.json"));
            long now = System.currentTimeMillis();

            JSONArray cats = root.getJSONArray("categories");
            for (int i = 0; i < cats.length(); i++) {
                JSONObject c = cats.getJSONObject(i);
                ContentValues v = new ContentValues();
                v.put("id", c.getLong("id"));
                v.put("name", c.getString("name"));
                v.put("description", c.optString("description"));
                v.put("icon_color", Color.parseColor(c.getString("color")));
                db.insertOrThrow(AppDatabase.T_CATEGORIES, null, v);
            }

            JSONArray stories = root.getJSONArray("stories");
            for (int i = 0; i < stories.length(); i++) {
                JSONObject s = stories.getJSONObject(i);
                long storyId = s.getLong("id");
                String title = s.getString("title");
                String author = s.getString("author");

                ContentValues v = new ContentValues();
                v.put("id", storyId);
                v.put("category_id", s.getLong("categoryId"));
                v.put("title", title);
                v.put("author", author);
                v.put("summary", s.optString("summary"));
                v.put("status", s.optString("status", "Hoàn thành"));
                v.put("cover_color_start", Color.parseColor(s.getString("coverStart")));
                v.put("cover_color_end", Color.parseColor(s.getString("coverEnd")));
                v.put("view_count", s.optInt("views", 0));
                v.put("rating", s.optDouble("rating", 0));
                v.put("featured", s.optBoolean("featured", false) ? 1 : 0);
                v.put("created_at", now - s.optInt("daysAgo", 0) * DAY_MS);
                v.put("search_key", TextUtil.normalize(title + " " + author));
                db.insertOrThrow(AppDatabase.T_STORIES, null, v);

                JSONArray chapters = s.getJSONArray("chapters");
                for (int j = 0; j < chapters.length(); j++) {
                    JSONObject ch = chapters.getJSONObject(j);
                    ContentValues cv = new ContentValues();
                    cv.put("story_id", storyId);
                    cv.put("chapter_index", j);
                    cv.put("title", ch.getString("title"));
                    cv.put("content", ch.getString("content"));
                    db.insertOrThrow(AppDatabase.T_CHAPTERS, null, cv);
                }
            }
        } catch (IOException | JSONException e) {
            throw new IllegalStateException("Không nạp được dữ liệu mẫu stories.json", e);
        }
    }

    private String readAsset(String name) throws IOException {
        try (InputStream in = context.getAssets().open(name);
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) != -1) {
                out.write(buf, 0, n);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }
}
