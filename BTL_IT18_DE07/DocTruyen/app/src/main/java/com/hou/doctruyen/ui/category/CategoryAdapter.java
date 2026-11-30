package com.hou.doctruyen.ui.category;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.hou.doctruyen.R;
import com.hou.doctruyen.data.model.Category;

import java.util.ArrayList;
import java.util.List;

/** Danh sách thể loại: ô màu có chữ cái đầu, tên, mô tả và số truyện. */
public class CategoryAdapter extends RecyclerView.Adapter<CategoryAdapter.Holder> {

    public interface Listener {
        void onCategoryClick(Category category);
    }

    private final List<Category> items = new ArrayList<>();
    private final Listener listener;

    public CategoryAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Category> categories) {
        items.clear();
        if (categories != null) items.addAll(categories);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_category, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Category c = items.get(position);
        GradientDrawable badgeBg = new GradientDrawable();
        badgeBg.setColor(c.color);
        badgeBg.setCornerRadius(h.badge.getResources().getDisplayMetrics().density * 12);
        h.badge.setBackground(badgeBg);
        h.badge.setText(c.name.substring(0, 1));
        h.name.setText(c.name);
        h.desc.setText(c.description);
        h.count.setText(h.itemView.getContext().getString(R.string.story_count, c.storyCount));
        h.itemView.setOnClickListener(v -> listener.onCategoryClick(c));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView badge;
        final TextView name;
        final TextView desc;
        final TextView count;

        Holder(View v) {
            super(v);
            badge = v.findViewById(R.id.tvBadge);
            name = v.findViewById(R.id.tvName);
            desc = v.findViewById(R.id.tvDesc);
            count = v.findViewById(R.id.tvCount);
        }
    }
}
