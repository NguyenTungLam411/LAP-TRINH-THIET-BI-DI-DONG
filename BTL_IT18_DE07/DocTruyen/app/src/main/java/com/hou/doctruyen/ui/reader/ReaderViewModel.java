package com.hou.doctruyen.ui.reader;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.Chapter;
import com.hou.doctruyen.data.model.ReadingProgress;
import com.hou.doctruyen.data.model.Story;

import java.util.ArrayList;
import java.util.List;

/**
 * Quản lý chương đang đọc và tiến độ đọc. Giữ trạng thái khi xoay màn hình.
 */
public class ReaderViewModel extends ViewModel {

    private final MutableLiveData<Story> story = new MutableLiveData<>();
    private final MutableLiveData<Chapter> chapter = new MutableLiveData<>();
    private final MutableLiveData<Boolean> loading = new MutableLiveData<>(false);

    private long storyId = -1;
    private volatile List<Chapter> toc = new ArrayList<>();
    private int currentIndex = 0;
    /** Vị trí cuộn cần khôi phục cho chương vừa tải (0..1). */
    private volatile float pendingScroll = 0f;
    private boolean initialized = false;

    public LiveData<Story> getStory() {
        return story;
    }

    public LiveData<Chapter> getChapter() {
        return chapter;
    }

    public LiveData<Boolean> getLoading() {
        return loading;
    }

    public List<Chapter> getToc() {
        return toc;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getChapterCount() {
        return toc.size();
    }

    /**
     * Chỉ chạy một lần cho mỗi lần mở màn đọc: tải thông tin truyện, mục lục,
     * tăng lượt đọc, rồi tải chương bắt đầu.
     */
    public void init(long storyId, int startIndex, boolean restoreScroll) {
        if (initialized) return;
        initialized = true;
        this.storyId = storyId;
        this.currentIndex = Math.max(0, startIndex);
        loading.setValue(true);
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            repo.incrementViewCount(storyId);
            story.postValue(repo.getStory(storyId));
            toc = repo.getChapterTitles(storyId);

            float scroll = 0f;
            if (restoreScroll) {
                ReadingProgress p = repo.getProgress(storyId);
                if (p != null && p.chapterIndex == currentIndex) scroll = p.scrollPercent;
            }
            pendingScroll = scroll;
            // Ghi tiến độ ngay khi mở, để truyện vào mục "Đang đọc" kể cả khi app bị hệ thống tắt
            repo.saveProgress(storyId, currentIndex, scroll);
            postChapter(repo, currentIndex);
        });
    }

    /** Chuyển sang chương index (bắt đầu từ đầu chương). Trả false nếu ngoài phạm vi. */
    public boolean goTo(int index) {
        if (index < 0 || index >= toc.size()) return false;
        currentIndex = index;
        pendingScroll = 0f;
        loading.setValue(true);
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            repo.saveProgress(storyId, index, 0f);
            postChapter(repo, index);
        });
        return true;
    }

    public boolean hasPrev() {
        return currentIndex > 0;
    }

    public boolean hasNext() {
        return currentIndex < toc.size() - 1;
    }

    /** Lấy vị trí cuộn cần khôi phục (chỉ dùng một lần). */
    public float consumePendingScroll() {
        float v = pendingScroll;
        pendingScroll = 0f;
        return v;
    }

    /** Lưu vị trí đang đọc (gọi khi rời màn hình). */
    public void saveProgress(float scrollPercent) {
        if (storyId < 0 || !initialized) return;
        final int index = currentIndex;
        AppExecutors.io(() -> StoryRepository.get().saveProgress(storyId, index, scrollPercent));
    }

    private void postChapter(StoryRepository repo, int index) {
        Chapter c = repo.getChapter(storyId, index);
        chapter.postValue(c);
        loading.postValue(false);
    }
}
