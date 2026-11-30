package com.hou.doctruyen.data.model;

/** Thông tin một truyện (bảng stories, kèm tên thể loại và số chương). */
public class Story {
    public long id;
    public long categoryId;
    public String categoryName;
    public String title;
    public String author;
    public String summary;
    public String status;
    public int coverStart;
    public int coverEnd;
    public int viewCount;
    public float rating;
    public boolean featured;
    public long createdAt;
    public int chapterCount;
}
