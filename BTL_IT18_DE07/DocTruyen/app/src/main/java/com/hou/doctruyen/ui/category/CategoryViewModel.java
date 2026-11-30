package com.hou.doctruyen.ui.category;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.Category;

import java.util.List;

public class CategoryViewModel extends ViewModel {

    private final MutableLiveData<List<Category>> categories = new MutableLiveData<>();

    public LiveData<List<Category>> getCategories() {
        return categories;
    }

    public void load() {
        AppExecutors.io(() -> categories.postValue(StoryRepository.get().getCategories()));
    }
}
