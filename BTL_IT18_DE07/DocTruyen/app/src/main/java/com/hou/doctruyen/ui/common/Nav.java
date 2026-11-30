package com.hou.doctruyen.ui.common;

import android.content.Context;
import android.content.Intent;

import com.hou.doctruyen.ui.detail.StoryDetailActivity;
import com.hou.doctruyen.ui.list.StoryListActivity;
import com.hou.doctruyen.ui.reader.ReaderActivity;
import com.hou.doctruyen.ui.search.SearchActivity;

/** Gom các lệnh mở màn hình để code gọn và thống nhất tham số Intent. */
public final class Nav {

    private Nav() {
    }

    public static void openDetail(Context ctx, long storyId) {
        Intent i = new Intent(ctx, StoryDetailActivity.class);
        i.putExtra(StoryDetailActivity.EXTRA_STORY_ID, storyId);
        ctx.startActivity(i);
    }

    /**
     * @param restoreScroll true: cuộn tới vị trí đã lưu (Đọc tiếp); false: đọc từ đầu chương.
     */
    public static void openReader(Context ctx, long storyId, int chapterIndex, boolean restoreScroll) {
        Intent i = new Intent(ctx, ReaderActivity.class);
        i.putExtra(ReaderActivity.EXTRA_STORY_ID, storyId);
        i.putExtra(ReaderActivity.EXTRA_CHAPTER, chapterIndex);
        i.putExtra(ReaderActivity.EXTRA_RESTORE_SCROLL, restoreScroll);
        ctx.startActivity(i);
    }

    /** Danh sách theo chế độ (mới nhất / đọc nhiều / nổi bật). */
    public static void openList(Context ctx, int mode) {
        Intent i = new Intent(ctx, StoryListActivity.class);
        i.putExtra(StoryListActivity.EXTRA_MODE, mode);
        ctx.startActivity(i);
    }

    /** Danh sách truyện của một thể loại. */
    public static void openCategory(Context ctx, long categoryId) {
        Intent i = new Intent(ctx, StoryListActivity.class);
        i.putExtra(StoryListActivity.EXTRA_MODE, StoryListActivity.MODE_CATEGORY);
        i.putExtra(StoryListActivity.EXTRA_CATEGORY_ID, categoryId);
        ctx.startActivity(i);
    }

    public static void openSearch(Context ctx) {
        ctx.startActivity(new Intent(ctx, SearchActivity.class));
    }
}
