package com.hou.doctruyen.data.model;

/** Vị trí đọc gần nhất của một truyện (bảng reading_progress). */
public class ReadingProgress {
    public long storyId;
    public int chapterIndex;
    /** Tỉ lệ đã cuộn trong chương, 0..1. */
    public float scrollPercent;
    public long updatedAt;
}
