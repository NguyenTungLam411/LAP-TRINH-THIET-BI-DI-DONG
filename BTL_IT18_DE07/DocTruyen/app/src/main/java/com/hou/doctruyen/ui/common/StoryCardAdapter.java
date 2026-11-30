package com.hou.doctruyen.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hou.doctruyen.R;
import com.hou.doctruyen.data.model.Story;
import com.hou.doctruyen.widget.CoverView;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter thẻ truyện (bìa + tên) dùng chung cho danh sách ngang ở Kho sách
 * và lưới ở Tủ sách / Danh mục / Tìm kiếm.
 */
public class StoryCardAdapter extends RecyclerView.Adapter<StoryCardAdapter.Holder> {

    public interface Listener {
        void onStoryClick(Story story);

        /** Nhấn giữ; trả về true nếu đã xử lý. */
        default boolean onStoryLongClick(Story story) {
            return false;
        }
    }

    private final List<Story> items = new ArrayList<>();
    private final boolean grid;
    private final Listener listener;

    /**
     * @param grid true: thẻ rộng theo ô lưới; false: thẻ cố định chiều rộng cho danh sách ngang.
     */
    public StoryCardAdapter(boolean grid, Listener listener) {
        this.grid = grid;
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
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story_card, parent, false);
        if (grid) {
            ViewGroup.LayoutParams lp = v.getLayoutParams();
            lp.width = ViewGroup.LayoutParams.MATCH_PARENT;
            v.setLayoutParams(lp);
        }
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Story s = items.get(position);
        h.cover.setStory(s);
        h.title.setText(s.title);
        h.itemView.setOnClickListener(v -> listener.onStoryClick(s));
        h.itemView.setOnLongClickListener(v -> listener.onStoryLongClick(s));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final CoverView cover;
        final TextView title;

        Holder(View v) {
            super(v);
            cover = v.findViewById(R.id.cover);
            title = v.findViewById(R.id.tvTitle);
        }
    }
}
