package com.hou.doctruyen.data.model;

/** Thể loại truyện (bảng categories). */
public class Category {
    public long id;
    public String name;
    public String description;
    public int color;
    /** Số truyện thuộc thể loại (tính khi truy vấn). */
    public int storyCount;
}
