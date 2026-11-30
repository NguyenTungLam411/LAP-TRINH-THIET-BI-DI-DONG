package com.hou.doctruyen.data;

import android.os.Handler;
import android.os.Looper;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Luồng nền dùng chung cho truy vấn CSDL và luồng giao diện chính. */
public final class AppExecutors {

    private static final ExecutorService IO = Executors.newSingleThreadExecutor();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private AppExecutors() {
    }

    /** Chạy công việc trên luồng nền (truy vấn SQLite). */
    public static void io(Runnable r) {
        IO.execute(r);
    }

    /** Chạy công việc trên luồng giao diện. */
    public static void main(Runnable r) {
        MAIN.post(r);
    }
}
