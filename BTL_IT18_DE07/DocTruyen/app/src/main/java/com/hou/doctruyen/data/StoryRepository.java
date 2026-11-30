package com.hou.doctruyen.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.hou.doctruyen.data.model.Category;
import com.hou.doctruyen.data.model.Chapter;
import com.hou.doctruyen.data.model.ReadingProgress;
import com.hou.doctruyen.data.model.Story;

import java.util.ArrayList;
import java.util.List;

/**
 * Điểm truy cập dữ liệu duy nhất của ứng dụng. Các hàm ở đây chạy đồng bộ,
 * nên phải được gọi từ luồng nền (AppExecutors.io) — ViewModel đảm nhận việc này.
 */
public class StoryRepository {

    private static StoryRepository instance;
    private final AppDatabase helper;

    /** Câu SELECT chung cho truyện: kèm tên thể loại và số chương. */
    private static final String STORY_SELECT =
            "SELECT s.*, c.name AS category_name, "
                    + "(SELECT COUNT(*) FROM " + AppDatabase.T_CHAPTERS + " ch WHERE ch.story_id = s.id) AS chapter_count "
                    + "FROM " + AppDatabase.T_STORIES + " s "
                    + "JOIN " + AppDatabase.T_CATEGORIES + " c ON c.id = s.category_id ";

    private StoryRepository(Context context) {
        helper = new AppDatabase(context);
    }

    public static synchronized void init(Context context) {
        if (instance == null) {
            instance = new StoryRepository(context);
        }
    }

    public static StoryRepository get() {
        if (instance == null) {
            throw new IllegalStateException("StoryRepository chưa được khởi tạo");
        }
        return instance;
    }

    private SQLiteDatabase db() {
        return helper.getWritableDatabase();
    }

    // ------------------------------------------------------------------ Thể loại

    public List<Category> getCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT c.*, (SELECT COUNT(*) FROM " + AppDatabase.T_STORIES
                + " s WHERE s.category_id = c.id) AS story_count FROM "
                + AppDatabase.T_CATEGORIES + " c ORDER BY c.id";
        try (Cursor cur = db().rawQuery(sql, null)) {
            while (cur.moveToNext()) {
                list.add(readCategory(cur));
            }
        }
        return list;
    }

    public Category getCategory(long id) {
        String sql = "SELECT c.*, (SELECT COUNT(*) FROM " + AppDatabase.T_STORIES
                + " s WHERE s.category_id = c.id) AS story_count FROM "
                + AppDatabase.T_CATEGORIES + " c WHERE c.id = ?";
        try (Cursor cur = db().rawQuery(sql, args(id))) {
            return cur.moveToFirst() ? readCategory(cur) : null;
        }
    }

    // ------------------------------------------------------------------ Danh sách truyện

    /** Truyện mới nhất (theo ngày đăng). limit <= 0: lấy tất cả. */
    public List<Story> getNewest(int limit) {
        return queryStories(STORY_SELECT + "ORDER BY s.created_at DESC" + limitClause(limit), null);
    }

    /** Truyện đọc nhiều (theo lượt đọc). */
    public List<Story> getPopular(int limit) {
        return queryStories(STORY_SELECT + "ORDER BY s.view_count DESC" + limitClause(limit), null);
    }

    /** Truyện nổi bật (được đánh dấu featured, sắp theo điểm đánh giá). */
    public List<Story> getFeatured(int limit) {
        return queryStories(STORY_SELECT + "WHERE s.featured = 1 ORDER BY s.rating DESC" + limitClause(limit), null);
    }

    /** Danh sách truyện của một thể loại. */
    public List<Story> getStoriesByCategory(long categoryId) {
        return queryStories(STORY_SELECT + "WHERE s.category_id = ? ORDER BY s.title COLLATE NOCASE", args(categoryId));
    }

    /** Truyện cùng thể loại, trừ truyện đang xem. */
    public List<Story> getRelated(long storyId, long categoryId, int limit) {
        return queryStories(STORY_SELECT + "WHERE s.category_id = ? AND s.id <> ? ORDER BY s.view_count DESC"
                + limitClause(limit), args(categoryId, storyId));
    }

    /** Tìm theo tên truyện hoặc tác giả, không phân biệt hoa thường và dấu. */
    public List<Story> search(String query) {
        String key = TextUtil.normalize(query);
        if (key.isEmpty()) return new ArrayList<>();
        // Thoát các ký tự đặc biệt của LIKE bằng '!'
        String escaped = key.replace("!", "!!").replace("%", "!%").replace("_", "!_");
        return queryStories(STORY_SELECT + "WHERE s.search_key LIKE ? ESCAPE '!' ORDER BY s.view_count DESC",
                new String[]{"%" + escaped + "%"});
    }

    public Story getStory(long id) {
        List<Story> list = queryStories(STORY_SELECT + "WHERE s.id = ?", args(id));
        return list.isEmpty() ? null : list.get(0);
    }

    /** Tăng lượt đọc mỗi khi người dùng mở trang đọc. */
    public void incrementViewCount(long storyId) {
        db().execSQL("UPDATE " + AppDatabase.T_STORIES + " SET view_count = view_count + 1 WHERE id = ?",
                new Object[]{storyId});
    }

    // ------------------------------------------------------------------ Chương

    /** Mục lục: chỉ lấy tiêu đề, không lấy nội dung để nhẹ bộ nhớ. */
    public List<Chapter> getChapterTitles(long storyId) {
        List<Chapter> list = new ArrayList<>();
        String sql = "SELECT id, story_id, chapter_index, title FROM " + AppDatabase.T_CHAPTERS
                + " WHERE story_id = ? ORDER BY chapter_index";
        try (Cursor cur = db().rawQuery(sql, args(storyId))) {
            while (cur.moveToNext()) {
                Chapter c = new Chapter();
                c.id = cur.getLong(0);
                c.storyId = cur.getLong(1);
                c.index = cur.getInt(2);
                c.title = cur.getString(3);
                list.add(c);
            }
        }
        return list;
    }

    public Chapter getChapter(long storyId, int index) {
        String sql = "SELECT id, story_id, chapter_index, title, content FROM " + AppDatabase.T_CHAPTERS
                + " WHERE story_id = ? AND chapter_index = ?";
        try (Cursor cur = db().rawQuery(sql, args(storyId, index))) {
            if (!cur.moveToFirst()) return null;
            Chapter c = new Chapter();
            c.id = cur.getLong(0);
            c.storyId = cur.getLong(1);
            c.index = cur.getInt(2);
            c.title = cur.getString(3);
            c.content = cur.getString(4);
            return c;
        }
    }

    // ------------------------------------------------------------------ Tủ sách (yêu thích)

    public boolean isFavorite(long storyId) {
        try (Cursor cur = db().rawQuery("SELECT 1 FROM " + AppDatabase.T_FAVORITES + " WHERE story_id = ?",
                args(storyId))) {
            return cur.moveToFirst();
        }
    }

    public void setFavorite(long storyId, boolean favorite) {
        if (favorite) {
            ContentValues v = new ContentValues();
            v.put("story_id", storyId);
            v.put("added_at", System.currentTimeMillis());
            db().insertWithOnConflict(AppDatabase.T_FAVORITES, null, v, SQLiteDatabase.CONFLICT_REPLACE);
        } else {
            db().delete(AppDatabase.T_FAVORITES, "story_id = ?", args(storyId));
        }
    }

    /** Truyện yêu thích, mới thêm nằm trước. */
    public List<Story> getFavorites() {
        return queryStories(STORY_SELECT + "JOIN " + AppDatabase.T_FAVORITES
                + " f ON f.story_id = s.id ORDER BY f.added_at DESC", null);
    }

    // ------------------------------------------------------------------ Tiến độ đọc

    public ReadingProgress getProgress(long storyId) {
        try (Cursor cur = db().rawQuery("SELECT story_id, chapter_index, scroll_percent, updated_at FROM "
                + AppDatabase.T_PROGRESS + " WHERE story_id = ?", args(storyId))) {
            if (!cur.moveToFirst()) return null;
            ReadingProgress p = new ReadingProgress();
            p.storyId = cur.getLong(0);
            p.chapterIndex = cur.getInt(1);
            p.scrollPercent = cur.getFloat(2);
            p.updatedAt = cur.getLong(3);
            return p;
        }
    }

    public void saveProgress(long storyId, int chapterIndex, float scrollPercent) {
        ContentValues v = new ContentValues();
        v.put("story_id", storyId);
        v.put("chapter_index", chapterIndex);
        v.put("scroll_percent", scrollPercent);
        v.put("updated_at", System.currentTimeMillis());
        db().insertWithOnConflict(AppDatabase.T_PROGRESS, null, v, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public void removeProgress(long storyId) {
        db().delete(AppDatabase.T_PROGRESS, "story_id = ?", args(storyId));
    }

    /** Truyện đang đọc, đọc gần nhất nằm trước. */
    public List<Story> getReadingStories() {
        return queryStories(STORY_SELECT + "JOIN " + AppDatabase.T_PROGRESS
                + " p ON p.story_id = s.id ORDER BY p.updated_at DESC", null);
    }

    // ------------------------------------------------------------------ Hàm phụ

    private List<Story> queryStories(String sql, String[] selectionArgs) {
        List<Story> list = new ArrayList<>();
        try (Cursor cur = db().rawQuery(sql, selectionArgs)) {
            while (cur.moveToNext()) {
                list.add(readStory(cur));
            }
        }
        return list;
    }

    private static Story readStory(Cursor c) {
        Story s = new Story();
        s.id = c.getLong(c.getColumnIndexOrThrow("id"));
        s.categoryId = c.getLong(c.getColumnIndexOrThrow("category_id"));
        s.categoryName = c.getString(c.getColumnIndexOrThrow("category_name"));
        s.title = c.getString(c.getColumnIndexOrThrow("title"));
        s.author = c.getString(c.getColumnIndexOrThrow("author"));
        s.summary = c.getString(c.getColumnIndexOrThrow("summary"));
        s.status = c.getString(c.getColumnIndexOrThrow("status"));
        s.coverStart = c.getInt(c.getColumnIndexOrThrow("cover_color_start"));
        s.coverEnd = c.getInt(c.getColumnIndexOrThrow("cover_color_end"));
        s.viewCount = c.getInt(c.getColumnIndexOrThrow("view_count"));
        s.rating = c.getFloat(c.getColumnIndexOrThrow("rating"));
        s.featured = c.getInt(c.getColumnIndexOrThrow("featured")) == 1;
        s.createdAt = c.getLong(c.getColumnIndexOrThrow("created_at"));
        s.chapterCount = c.getInt(c.getColumnIndexOrThrow("chapter_count"));
        return s;
    }

    private static Category readCategory(Cursor c) {
        Category cat = new Category();
        cat.id = c.getLong(c.getColumnIndexOrThrow("id"));
        cat.name = c.getString(c.getColumnIndexOrThrow("name"));
        cat.description = c.getString(c.getColumnIndexOrThrow("description"));
        cat.color = c.getInt(c.getColumnIndexOrThrow("icon_color"));
        cat.storyCount = c.getInt(c.getColumnIndexOrThrow("story_count"));
        return cat;
    }

    private static String limitClause(int limit) {
        return limit > 0 ? " LIMIT " + limit : "";
    }

    private static String[] args(Object... values) {
        String[] out = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            out[i] = String.valueOf(values[i]);
        }
        return out;
    }
}
