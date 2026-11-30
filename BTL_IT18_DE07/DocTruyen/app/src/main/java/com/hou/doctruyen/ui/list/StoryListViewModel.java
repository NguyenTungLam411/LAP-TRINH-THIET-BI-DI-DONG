package com.hou.doctruyen.ui.list;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.Category;
import com.hou.doctruyen.data.model.Story;

import java.util.List;

public class StoryListViewModel extends ViewModel {

    private final MutableLiveData<List<Story>> stories = new MutableLiveData<>();
    private final MutableLiveData<Category> category = new MutableLiveData<>();

    public LiveData<List<Story>> getStories() {
        return stories;
    }

    /** Chỉ có giá trị ở chế độ MODE_CATEGORY. */
    public LiveData<Category> getCategory() {
        return category;
    }

    public void load(int mode, long categoryId) {
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            switch (mode) {
                case StoryListActivity.MODE_CATEGORY:
                    category.postValue(repo.getCategory(categoryId));
                    stories.postValue(repo.getStoriesByCategory(categoryId));
                    break;
                case StoryListActivity.MODE_POPULAR:
                    stories.postValue(repo.getPopular(0));
                    break;
                case StoryListActivity.MODE_FEATURED:
                    stories.postValue(repo.getFeatured(0));
                    break;
                case StoryListActivity.MODE_NEWEST:
                default:
                    stories.postValue(repo.getNewest(0));
                    break;
            }
        });
    }
}
