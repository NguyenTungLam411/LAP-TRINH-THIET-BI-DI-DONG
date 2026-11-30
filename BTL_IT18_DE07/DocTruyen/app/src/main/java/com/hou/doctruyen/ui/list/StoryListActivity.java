package com.hou.doctruyen.ui.list;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.hou.doctruyen.R;
import com.hou.doctruyen.ui.common.Nav;
import com.hou.doctruyen.ui.common.StoryRowAdapter;

/**
 * Danh sách truyện dạng dòng. Dùng cho:
 * - Truyện theo thể loại (MODE_CATEGORY) — yêu cầu R1 của đề;
 * - "Xem thêm" ở Kho sách (MODE_NEWEST / MODE_POPULAR / MODE_FEATURED).
 */
public class StoryListActivity extends AppCompatActivity {

    public static final String EXTRA_MODE = "mode";
    public static final String EXTRA_CATEGORY_ID = "category_id";

    public static final int MODE_NEWEST = 0;
    public static final int MODE_POPULAR = 1;
    public static final int MODE_FEATURED = 2;
    public static final int MODE_CATEGORY = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_list);

        int mode = getIntent().getIntExtra(EXTRA_MODE, MODE_NEWEST);
        long categoryId = getIntent().getLongExtra(EXTRA_CATEGORY_ID, -1);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        setTitle(titleFor(mode));

        TextView tvHeader = findViewById(R.id.tvHeader);
        TextView tvEmpty = findViewById(R.id.tvEmpty);
        RecyclerView rv = findViewById(R.id.rvStories);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        StoryRowAdapter adapter = new StoryRowAdapter(story -> Nav.openDetail(this, story.id));
        rv.setAdapter(adapter);

        StoryListViewModel vm = new ViewModelProvider(this).get(StoryListViewModel.class);
        vm.getStories().observe(this, list -> {
            adapter.submit(list);
            boolean empty = list == null || list.isEmpty();
            tvEmpty.setText(R.string.search_empty);
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
        });
        vm.getCategory().observe(this, category -> {
            if (category == null) return;
            setTitle(category.name);
            if (getSupportActionBar() != null) {
                getSupportActionBar().setSubtitle(getString(R.string.story_count, category.storyCount));
            }
            tvHeader.setText(category.description);
            tvHeader.setVisibility(View.VISIBLE);
        });
        vm.load(mode, categoryId);
    }

    private int titleFor(int mode) {
        switch (mode) {
            case MODE_POPULAR:
                return R.string.section_popular;
            case MODE_FEATURED:
                return R.string.section_featured;
            case MODE_CATEGORY:
                return R.string.nav_category;
            default:
                return R.string.section_newest;
        }
    }
}
