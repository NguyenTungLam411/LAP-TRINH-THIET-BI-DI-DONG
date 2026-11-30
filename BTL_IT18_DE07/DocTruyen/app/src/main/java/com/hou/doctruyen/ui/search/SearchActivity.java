package com.hou.doctruyen.ui.search;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.hou.doctruyen.R;
import com.hou.doctruyen.data.AppExecutors;
import com.hou.doctruyen.data.StoryRepository;
import com.hou.doctruyen.data.model.Story;
import com.hou.doctruyen.ui.common.Nav;
import com.hou.doctruyen.ui.common.StoryRowAdapter;

import java.util.List;

/** Tìm truyện theo tên hoặc tác giả (không phân biệt dấu), kết quả cập nhật khi gõ. */
public class SearchActivity extends AppCompatActivity {

    /** Giữ kết quả khi xoay màn hình. */
    public static class SearchViewModel extends ViewModel {
        final MutableLiveData<List<Story>> results = new MutableLiveData<>();
        // Ghi ở luồng giao diện, đọc ở luồng nền
        volatile String lastQuery = "";

        void search(String q) {
            lastQuery = q;
            AppExecutors.io(() -> {
                List<Story> list = StoryRepository.get().search(q);
                // Bỏ kết quả cũ nếu người dùng đã gõ tiếp
                if (q.equals(lastQuery)) results.postValue(list);
            });
        }
    }

    private static final long DEBOUNCE_MS = 250;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable pending;
    private SearchViewModel vm;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        tvEmpty = findViewById(R.id.tvEmpty);
        RecyclerView rv = findViewById(R.id.rvResults);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        StoryRowAdapter adapter = new StoryRowAdapter(story -> Nav.openDetail(this, story.id));
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(SearchViewModel.class);
        vm.results.observe(this, list -> {
            adapter.submit(list);
            boolean empty = list == null || list.isEmpty();
            tvEmpty.setVisibility(empty && !vm.lastQuery.trim().isEmpty() ? View.VISIBLE : View.GONE);
        });

        EditText et = findViewById(R.id.etQuery);
        et.requestFocus();
        et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                scheduleSearch(s.toString());
            }
        });
        et.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                handler.removeCallbacksAndMessages(null);
                vm.search(v.getText().toString());
                return true;
            }
            return false;
        });
    }

    private void scheduleSearch(String q) {
        if (pending != null) handler.removeCallbacks(pending);
        pending = () -> vm.search(q);
        handler.postDelayed(pending, DEBOUNCE_MS);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
