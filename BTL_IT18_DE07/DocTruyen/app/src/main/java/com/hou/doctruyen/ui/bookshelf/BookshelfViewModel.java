package com.hou.doctruyen.ui.bookshelf;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.ReadingProgress;
import com.hou.doctruyen.data.model.Story;

import java.util.List;

/** Dữ liệu tab Tủ sách: truyện yêu thích hoặc truyện đang đọc. */
public class BookshelfViewModel extends ViewModel {

    public static final int FILTER_FAVORITES = 0;
    public static final int FILTER_READING = 1;

    private final MutableLiveData<List<Story>> stories = new MutableLiveData<>();
    // Đổi ở luồng giao diện, đọc ở luồng nền
    private volatile int filter = FILTER_FAVORITES;

    /** Bản sao tiến độ vừa xoá, để hoàn tác. */
    private volatile ReadingProgress lastRemovedProgress;

    public LiveData<List<Story>> getStories() {
        return stories;
    }

    public int getFilter() {
        return filter;
    }

    public void setFilter(int filter) {
        this.filter = filter;
        load();
    }

    public void load() {
        final int f = filter;
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            stories.postValue(f == FILTER_READING ? repo.getReadingStories() : repo.getFavorites());
        });
    }

    /** Xoá truyện khỏi danh sách đang xem (bỏ yêu thích hoặc xoá tiến độ đọc). */
    public void remove(Story story) {
        final int f = filter;
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            if (f == FILTER_READING) {
                lastRemovedProgress = repo.getProgress(story.id);
                repo.removeProgress(story.id);
            } else {
                repo.setFavorite(story.id, false);
            }
            stories.postValue(f == FILTER_READING ? repo.getReadingStories() : repo.getFavorites());
        });
    }

    /** Hoàn tác thao tác xoá gần nhất. */
    public void undoRemove(Story story, int removedFromFilter) {
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            if (removedFromFilter == FILTER_READING) {
                ReadingProgress p = lastRemovedProgress;
                if (p != null && p.storyId == story.id) {
                    repo.saveProgress(p.storyId, p.chapterIndex, p.scrollPercent);
                }
            } else {
                repo.setFavorite(story.id, true);
            }
            stories.postValue(filter == FILTER_READING ? repo.getReadingStories() : repo.getFavorites());
        });
    }
}
