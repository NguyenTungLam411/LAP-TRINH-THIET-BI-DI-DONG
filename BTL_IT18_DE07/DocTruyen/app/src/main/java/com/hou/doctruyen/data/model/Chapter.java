package com.hou.doctruyen.data.model;

/** Một chương truyện (bảng chapters). content có thể null khi chỉ lấy mục lục. */
public class Chapter {
    public long id;
    public long storyId;
    /** Thứ tự chương, bắt đầu từ 0. */
    public int index;
    public String title;
    public String content;
}
