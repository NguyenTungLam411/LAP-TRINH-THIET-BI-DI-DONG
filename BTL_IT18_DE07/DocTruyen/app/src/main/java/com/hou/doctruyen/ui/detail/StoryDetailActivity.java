package com.hou.doctruyen.ui.detail;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.hou.doctruyen.R;
import com.hou.doctruyen.data.TextUtil;
import com.hou.doctruyen.data.model.Story;
import com.hou.doctruyen.ui.common.Nav;
import com.hou.doctruyen.ui.common.StoryCardAdapter;
import com.hou.doctruyen.widget.CoverView;

import java.util.Locale;

/**
 * Màn "Thông tin truyện" (yêu cầu R2): bìa, tên, tác giả, thể loại, số chương, lượt đọc,
 * nút ĐỌC / ĐỌC TIẾP, nút yêu thích (thêm vào tủ sách), chia sẻ, giới thiệu, danh sách chương
 * và truyện liên quan.
 */
public class StoryDetailActivity extends AppCompatActivity {

    public static final String EXTRA_STORY_ID = "story_id";

    private long storyId;
    private DetailViewModel vm;
    private MenuItem favoriteItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_detail);

        storyId = getIntent().getLongExtra(EXTRA_STORY_ID, -1);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        setTitle(R.string.detail_title);

        CoverView cover = findViewById(R.id.cover);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvAuthor = findViewById(R.id.tvAuthor);
        TextView tvCategory = findViewById(R.id.tvCategory);
        TextView tvStats = findViewById(R.id.tvStats);
        TextView tvSummary = findViewById(R.id.tvSummary);
        TextView tvRelatedTitle = findViewById(R.id.tvRelatedTitle);
        MaterialButton btnRead = findViewById(R.id.btnRead);
        MaterialButton btnReadFromStart = findViewById(R.id.btnReadFromStart);

        // Danh sách chương
        RecyclerView rvChapters = findViewById(R.id.rvChapters);
        rvChapters.setLayoutManager(new LinearLayoutManager(this));
        ChapterAdapter chapterAdapter = new ChapterAdapter(ch -> Nav.openReader(this, storyId, ch.index, false));
        rvChapters.setAdapter(chapterAdapter);

        // Truyện liên quan (cùng thể loại)
        RecyclerView rvRelated = findViewById(R.id.rvRelated);
        rvRelated.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        StoryCardAdapter relatedAdapter = new StoryCardAdapter(false, s -> Nav.openDetail(this, s.id));
        rvRelated.setAdapter(relatedAdapter);

        vm = new ViewModelProvider(this).get(DetailViewModel.class);

        vm.getStory().observe(this, story -> {
            if (story == null) {
                Toast.makeText(this, R.string.story_not_found, Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
            cover.setStory(story);
            tvTitle.setText(story.title);
            tvAuthor.setText(getString(R.string.author_fmt, story.author));
            tvCategory.setText(getString(R.string.category_fmt, story.categoryName));
            tvStats.setText(statsText(story));
            tvSummary.setText(story.summary);
        });
        vm.getChapters().observe(this, chapterAdapter::submit);
        vm.getRelated().observe(this, list -> {
            relatedAdapter.submit(list);
            int vis = list == null || list.isEmpty() ? View.GONE : View.VISIBLE;
            tvRelatedTitle.setVisibility(vis);
            rvRelated.setVisibility(vis);
        });
        vm.getFavorite().observe(this, fav -> updateFavoriteIcon());
        vm.getProgress().observe(this, p -> {
            if (p == null) {
                btnRead.setText(R.string.read);
                btnRead.setOnClickListener(v -> Nav.openReader(this, storyId, 0, false));
                btnReadFromStart.setVisibility(View.GONE);
                chapterAdapter.setReadingIndex(-1);
            } else {
                btnRead.setText(getString(R.string.read_continue, p.chapterIndex + 1));
                btnRead.setOnClickListener(v -> Nav.openReader(this, storyId, p.chapterIndex, true));
                btnReadFromStart.setVisibility(View.VISIBLE);
                btnReadFromStart.setOnClickListener(v -> Nav.openReader(this, storyId, 0, false));
                chapterAdapter.setReadingIndex(p.chapterIndex);
            }
        });

        if (vm.getStory().getValue() == null) {
            vm.load(storyId);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Quay lại từ màn đọc: cập nhật lượt đọc, tiến độ, trạng thái yêu thích
        if (vm.getStory().getValue() != null) {
            vm.refreshState(storyId);
        }
    }

    private String statsText(Story s) {
        return getString(R.string.chapters_fmt, s.chapterCount) + " · "
                + getString(R.string.views_fmt, TextUtil.formatCount(s.viewCount)) + "\n"
                + String.format(Locale.US, getString(R.string.status_rating), s.status, s.rating);
    }

    // ------------------------------------------------------------------ Menu: yêu thích, chia sẻ

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_detail, menu);
        favoriteItem = menu.findItem(R.id.action_favorite);
        updateFavoriteIcon();
        return true;
    }

    private void updateFavoriteIcon() {
        if (favoriteItem == null) return;
        boolean fav = Boolean.TRUE.equals(vm.getFavorite().getValue());
        favoriteItem.setIcon(fav ? R.drawable.ic_favorite : R.drawable.ic_favorite_border);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_favorite) {
            vm.toggleFavorite(storyId);
            boolean fav = Boolean.TRUE.equals(vm.getFavorite().getValue());
            Toast.makeText(this, fav ? R.string.fav_added : R.string.fav_removed, Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_share) {
            shareStory();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void shareStory() {
        Story s = vm.getStory().getValue();
        if (s == null) return;
        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_SUBJECT, s.title);
        send.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_text, s.title, s.author, s.summary));
        startActivity(Intent.createChooser(send, getString(R.string.action_share)));
    }
}
