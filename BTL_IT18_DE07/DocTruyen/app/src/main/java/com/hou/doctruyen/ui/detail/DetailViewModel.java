package com.hou.doctruyen.ui.detail;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.Chapter;
import com.hou.doctruyen.data.model.ReadingProgress;
import com.hou.doctruyen.data.model.Story;

import java.util.List;

/** Dữ liệu màn Thông tin truyện. */
public class DetailViewModel extends ViewModel {

    private static final int RELATED_LIMIT = 10;

    private final MutableLiveData<Story> story = new MutableLiveData<>();
    private final MutableLiveData<List<Chapter>> chapters = new MutableLiveData<>();
    private final MutableLiveData<List<Story>> related = new MutableLiveData<>();
    private final MutableLiveData<Boolean> favorite = new MutableLiveData<>(false);
    /** null nếu chưa đọc truyện này. */
    private final MutableLiveData<ReadingProgress> progress = new MutableLiveData<>();

    public LiveData<Story> getStory() {
        return story;
    }

    public LiveData<List<Chapter>> getChapters() {
        return chapters;
    }

    public LiveData<List<Story>> getRelated() {
        return related;
    }

    public LiveData<Boolean> getFavorite() {
        return favorite;
    }

    public LiveData<ReadingProgress> getProgress() {
        return progress;
    }

    public void load(long storyId) {
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            Story s = repo.getStory(storyId);
            story.postValue(s);
            if (s == null) return;
            chapters.postValue(repo.getChapterTitles(storyId));
            related.postValue(repo.getRelated(storyId, s.categoryId, RELATED_LIMIT));
            favorite.postValue(repo.isFavorite(storyId));
            progress.postValue(repo.getProgress(storyId));
        });
    }

    /** Tải lại phần thay đổi sau khi đọc (lượt đọc, tiến độ). */
    public void refreshState(long storyId) {
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            Story s = repo.getStory(storyId);
            if (s != null) story.postValue(s);
            favorite.postValue(repo.isFavorite(storyId));
            progress.postValue(repo.getProgress(storyId));
        });
    }

    /** Đảo trạng thái yêu thích; trả kết quả mới qua LiveData favorite. */
    public void toggleFavorite(long storyId) {
        boolean newValue = !Boolean.TRUE.equals(favorite.getValue());
        favorite.setValue(newValue);
        AppExecutors.io(() -> StoryRepository.get().setFavorite(storyId, newValue));
    }
}
