package com.hou.doctruyen.ui.detail;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.hou.doctruyen.R;
import com.hou.doctruyen.data.model.Chapter;

import java.util.ArrayList;
import java.util.List;

/** Danh sách chương; đánh dấu chương đang đọc. */
public class ChapterAdapter extends RecyclerView.Adapter<ChapterAdapter.Holder> {

    public interface Listener {
        void onChapterClick(Chapter chapter);
    }

    private final List<Chapter> items = new ArrayList<>();
    private final Listener listener;
    private int readingIndex = -1;

    public ChapterAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Chapter> chapters) {
        items.clear();
        if (chapters != null) items.addAll(chapters);
        notifyDataSetChanged();
    }

    /** -1 nếu chưa đọc. */
    public void setReadingIndex(int index) {
        readingIndex = index;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chapter, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Chapter c = items.get(position);
        boolean reading = c.index == readingIndex;
        h.title.setText(c.title);
        h.title.setTypeface(null, reading ? Typeface.BOLD : Typeface.NORMAL);
        h.title.setTextColor(ContextCompat.getColor(h.itemView.getContext(),
                reading ? R.color.green_700 : R.color.text_primary));
        h.badge.setVisibility(reading ? View.VISIBLE : View.GONE);
        h.itemView.setOnClickListener(v -> listener.onChapterClick(c));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView badge;

        Holder(View v) {
            super(v);
            title = v.findViewById(R.id.tvChapterTitle);
            badge = v.findViewById(R.id.tvReading);
        }
    }
}
