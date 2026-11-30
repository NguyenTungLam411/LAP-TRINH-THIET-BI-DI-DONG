package com.hou.doctruyen;

import android.app.Application;

import com.hou.doctruyen.data.StoryRepository;

/**
 * Lớp Application: khởi tạo Repository một lần duy nhất cho toàn ứng dụng.
 */
public class App extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        StoryRepository.init(this);
    }
}
