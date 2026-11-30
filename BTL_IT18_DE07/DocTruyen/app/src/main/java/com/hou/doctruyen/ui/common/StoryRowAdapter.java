package com.hou.doctruyen.ui.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hou.doctruyen.R;
import com.hou.doctruyen.data.TextUtil;
import com.hou.doctruyen.data.model.Story;
import com.hou.doctruyen.widget.CoverView;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter dòng truyện (bìa nhỏ + tên, tác giả, thể loại, số chương, lượt đọc, tóm tắt).
 * Dùng cho danh sách truyện theo thể loại, "Xem thêm" và kết quả tìm kiếm.
 */
public class StoryRowAdapter extends RecyclerView.Adapter<StoryRowAdapter.Holder> {

    private final List<Story> items = new ArrayList<>();
    private final StoryCardAdapter.Listener listener;

    public StoryRowAdapter(StoryCardAdapter.Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Story> stories) {
        items.clear();
        if (stories != null) items.addAll(stories);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story_row, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Story s = items.get(position);
        Context ctx = h.itemView.getContext();
        h.cover.setStory(s);
        h.title.setText(s.title);
        h.author.setText(ctx.getString(R.string.author_fmt, s.author));
        h.meta.setText(metaLine(ctx, s));
        h.summary.setText(s.summary);
        h.itemView.setOnClickListener(v -> listener.onStoryClick(s));
    }

    /** "Cổ tích Việt Nam · 3 chương · 15,4K lượt đọc" */
    public static String metaLine(Context ctx, Story s) {
        return s.categoryName + " · "
                + ctx.getString(R.string.chapters_fmt, s.chapterCount) + " · "
                + ctx.getString(R.string.views_fmt, TextUtil.formatCount(s.viewCount));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final CoverView cover;
        final TextView title;
        final TextView author;
        final TextView meta;
        final TextView summary;

        Holder(View v) {
            super(v);
            cover = v.findViewById(R.id.cover);
            title = v.findViewById(R.id.tvTitle);
            author = v.findViewById(R.id.tvAuthor);
            meta = v.findViewById(R.id.tvMeta);
            summary = v.findViewById(R.id.tvSummary);
        }
    }
}
