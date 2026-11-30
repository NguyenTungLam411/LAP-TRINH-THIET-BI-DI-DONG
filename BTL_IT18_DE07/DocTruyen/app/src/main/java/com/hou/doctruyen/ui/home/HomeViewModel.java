package com.hou.doctruyen.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.Story;

import java.util.List;

/** Dữ liệu cho tab Kho sách: ba nhóm truyện. */
public class HomeViewModel extends ViewModel {

    private static final int SECTION_LIMIT = 10;

    private final MutableLiveData<List<Story>> newest = new MutableLiveData<>();
    private final MutableLiveData<List<Story>> popular = new MutableLiveData<>();
    private final MutableLiveData<List<Story>> featured = new MutableLiveData<>();

    public LiveData<List<Story>> getNewest() {
        return newest;
    }

    public LiveData<List<Story>> getPopular() {
        return popular;
    }

    public LiveData<List<Story>> getFeatured() {
        return featured;
    }

    public void load() {
        AppExecutors.io(() -> {
            StoryRepository repo = StoryRepository.get();
            newest.postValue(repo.getNewest(SECTION_LIMIT));
            popular.postValue(repo.getPopular(SECTION_LIMIT));
            featured.postValue(repo.getFeatured(0));
        });
    }
}
