package com.hou.doctruyen.ui.reader;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.slider.Slider;
import com.hou.doctruyen.R;
import com.hou.doctruyen.data.ReaderSettings;
import com.hou.doctruyen.data.model.Chapter;

import java.util.List;

/**
 * Màn "Đọc truyện" (yêu cầu R3): hiển thị nội dung chương, chuyển chương trước/sau,
 * mục lục, chỉnh cỡ chữ và màu nền, tự lưu và khôi phục vị trí đang đọc.
 */
public class ReaderActivity extends AppCompatActivity {

    public static final String EXTRA_STORY_ID = "story_id";
    public static final String EXTRA_CHAPTER = "chapter";
    public static final String EXTRA_RESTORE_SCROLL = "restore_scroll";

    private ReaderViewModel vm;
    private ReaderSettings settings;

    private LinearLayout root;
    private LinearLayout bottomBar;
    private ScrollView scroll;
    private TextView tvChapterTitle;
    private TextView tvContent;
    private MaterialButton btnPrev;
    private MaterialButton btnNext;
    private MaterialButton btnToc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reader);

        long storyId = getIntent().getLongExtra(EXTRA_STORY_ID, -1);
        int chapter = getIntent().getIntExtra(EXTRA_CHAPTER, 0);
        boolean restore = getIntent().getBooleanExtra(EXTRA_RESTORE_SCROLL, false);

        settings = new ReaderSettings(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        root = findViewById(R.id.readerRoot);
        bottomBar = findViewById(R.id.bottomBar);
        scroll = findViewById(R.id.scroll);
        tvChapterTitle = findViewById(R.id.tvChapterTitle);
        tvContent = findViewById(R.id.tvContent);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnToc = findViewById(R.id.btnToc);
        ProgressBar progress = findViewById(R.id.progress);

        applyFontSize(settings.getFontSize());
        applyTheme(settings.getTheme());

        btnPrev.setOnClickListener(v -> {
            if (!vm.goTo(vm.getCurrentIndex() - 1)) {
                Toast.makeText(this, R.string.first_chapter, Toast.LENGTH_SHORT).show();
            }
        });
        btnNext.setOnClickListener(v -> {
            if (!vm.goTo(vm.getCurrentIndex() + 1)) {
                Toast.makeText(this, R.string.last_chapter, Toast.LENGTH_SHORT).show();
            }
        });
        btnToc.setOnClickListener(v -> showToc());

        vm = new ViewModelProvider(this).get(ReaderViewModel.class);
        vm.getStory().observe(this, story -> {
            if (story != null) setTitle(story.title);
        });
        vm.getLoading().observe(this, l -> progress.setVisibility(Boolean.TRUE.equals(l) ? View.VISIBLE : View.GONE));
        vm.getChapter().observe(this, this::showChapter);
        vm.init(storyId, chapter, restore);
    }

    private void showChapter(Chapter c) {
        if (c == null) {
            Toast.makeText(this, R.string.story_not_found, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        tvChapterTitle.setText(c.title);
        tvContent.setText(c.content);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setSubtitle(c.title);
        }

        int total = vm.getChapterCount();
        btnToc.setText(getString(R.string.chapter_progress, c.index + 1, total));
        btnPrev.setEnabled(vm.hasPrev());
        btnNext.setEnabled(vm.hasNext());

        // Khôi phục vị trí cuộn sau khi nội dung đã được đo
        float percent = vm.consumePendingScroll();
        tvContent.post(() -> scrollToPercent(percent));
    }

    @Override
    protected void onPause() {
        super.onPause();
        vm.saveProgress(currentScrollPercent());
    }

    // ------------------------------------------------------------------ Cuộn

    private float currentScrollPercent() {
        View child = scroll.getChildAt(0);
        if (child == null) return 0f;
        int max = child.getHeight() - scroll.getHeight();
        if (max <= 0) return 0f;
        return Math.min(1f, Math.max(0f, scroll.getScrollY() / (float) max));
    }

    private void scrollToPercent(float percent) {
        View child = scroll.getChildAt(0);
        if (child == null) return;
        int max = Math.max(0, child.getHeight() - scroll.getHeight());
        scroll.scrollTo(0, Math.round(max * percent));
    }

    // ------------------------------------------------------------------ Mục lục

    private void showToc() {
        List<Chapter> toc = vm.getToc();
        if (toc.isEmpty()) return;
        String[] titles = new String[toc.size()];
        for (int i = 0; i < toc.size(); i++) {
            titles[i] = toc.get(i).title;
        }
        new AlertDialog.Builder(this)
                .setTitle(R.string.toc)
                .setSingleChoiceItems(titles, vm.getCurrentIndex(), (dialog, which) -> {
                    dialog.dismiss();
                    if (which != vm.getCurrentIndex()) vm.goTo(which);
                })
                .setNegativeButton(R.string.close, null)
                .show();
    }

    // ------------------------------------------------------------------ Cài đặt đọc

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_reader, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_settings) {
            showSettings();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showSettings() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_reader_settings, null);
        TextView tvFontLabel = view.findViewById(R.id.tvFontLabel);
        Slider slider = view.findViewById(R.id.sliderFont);
        RadioGroup rg = view.findViewById(R.id.rgTheme);

        int size = settings.getFontSize();
        slider.setValue(size);
        tvFontLabel.setText(getString(R.string.font_size_value, size));
        slider.addOnChangeListener((s, value, fromUser) -> {
            int v = Math.round(value);
            tvFontLabel.setText(getString(R.string.font_size_value, v));
            float percent = currentScrollPercent();
            settings.setFontSize(v);
            applyFontSize(v);
            tvContent.post(() -> scrollToPercent(percent));
        });

        switch (settings.getTheme()) {
            case ReaderSettings.THEME_SEPIA:
                rg.check(R.id.rbSepia);
                break;
            case ReaderSettings.THEME_DARK:
                rg.check(R.id.rbDark);
                break;
            default:
                rg.check(R.id.rbLight);
        }
        rg.setOnCheckedChangeListener((group, checkedId) -> {
            int theme = checkedId == R.id.rbSepia ? ReaderSettings.THEME_SEPIA
                    : checkedId == R.id.rbDark ? ReaderSettings.THEME_DARK
                    : ReaderSettings.THEME_LIGHT;
            settings.setTheme(theme);
            applyTheme(theme);
        });

        new AlertDialog.Builder(this)
                .setTitle(R.string.reader_settings)
                .setView(view)
                .setPositiveButton(R.string.close, null)
                .show();
    }

    private void applyFontSize(int sp) {
        tvContent.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        tvChapterTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp + 3);
    }

    private void applyTheme(int theme) {
        int bg;
        int text;
        int bar;
        switch (theme) {
            case ReaderSettings.THEME_SEPIA:
                bg = R.color.reader_sepia_bg;
                text = R.color.reader_sepia_text;
                bar = R.color.reader_sepia_bg;
                break;
            case ReaderSettings.THEME_DARK:
                bg = R.color.reader_dark_bg;
                text = R.color.reader_dark_text;
                bar = R.color.reader_dark_bg;
                break;
            default:
                bg = R.color.reader_light_bg;
                text = R.color.reader_light_text;
                bar = R.color.white;
        }
        root.setBackgroundColor(ContextCompat.getColor(this, bg));
        bottomBar.setBackgroundColor(ContextCompat.getColor(this, bar));
        int textColor = ContextCompat.getColor(this, text);
        tvContent.setTextColor(textColor);
        tvChapterTitle.setTextColor(textColor);
        btnToc.setTextColor(textColor);
    }
}
