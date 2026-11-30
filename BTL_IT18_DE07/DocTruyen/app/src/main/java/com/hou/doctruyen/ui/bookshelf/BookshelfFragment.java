package com.hou.doctruyen.ui.bookshelf;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;
import com.hou.doctruyen.R;
import com.hou.doctruyen.data.model.Story;
import com.hou.doctruyen.ui.common.GridUtil;
import com.hou.doctruyen.ui.common.Nav;
import com.hou.doctruyen.ui.common.StoryCardAdapter;

/**
 * Tab "Tủ sách" (yêu cầu R4): lưới truyện yêu thích; bộ lọc chuyển sang "Đang đọc".
 * Nhấn để mở truyện, nhấn giữ để xoá khỏi tủ (có hoàn tác).
 */
public class BookshelfFragment extends Fragment {

    private BookshelfViewModel vm;
    private TextView tvEmpty;
    private TextView tvCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_bookshelf, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        vm = new ViewModelProvider(this).get(BookshelfViewModel.class);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        tvCount = view.findViewById(R.id.tvShelfCount);

        RecyclerView rv = view.findViewById(R.id.rvShelf);
        rv.setLayoutManager(new GridLayoutManager(requireContext(), GridUtil.spanCount(requireContext())));
        StoryCardAdapter adapter = new StoryCardAdapter(true, new StoryCardAdapter.Listener() {
            @Override
            public void onStoryClick(Story story) {
                Nav.openDetail(requireContext(), story.id);
            }

            @Override
            public boolean onStoryLongClick(Story story) {
                confirmRemove(story);
                return true;
            }
        });
        rv.setAdapter(adapter);

        Spinner spinner = view.findViewById(R.id.spFilter);
        ArrayAdapter<CharSequence> filterAdapter = ArrayAdapter.createFromResource(requireContext(),
                R.array.bookshelf_filters, android.R.layout.simple_spinner_item);
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(filterAdapter);
        spinner.setSelection(vm.getFilter(), false);
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int position, long id) {
                if (position != vm.getFilter()) vm.setFilter(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        vm.getStories().observe(getViewLifecycleOwner(), list -> {
            adapter.submit(list);
            int n = list == null ? 0 : list.size();
            tvCount.setText(getString(R.string.story_count, n));
            boolean empty = n == 0;
            tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            tvEmpty.setText(vm.getFilter() == BookshelfViewModel.FILTER_READING
                    ? R.string.bookshelf_empty_reading : R.string.bookshelf_empty_fav);
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        // Tải lại mỗi khi quay về (có thể vừa thêm/bỏ yêu thích ở màn chi tiết)
        vm.load();
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden && vm != null) vm.load();
    }

    private void confirmRemove(Story story) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.bookshelf_remove_title)
                .setMessage(getString(R.string.bookshelf_remove_msg, story.title))
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.remove, (d, w) -> {
                    int filter = vm.getFilter();
                    vm.remove(story);
                    View root = getView();
                    if (root != null) {
                        // 5 giây để người dùng kịp nhấn Hoàn tác
                        Snackbar.make(root, R.string.removed, 5000)
                                .setAction(R.string.undo, v -> vm.undoRemove(story, filter))
                                .show();
                    }
                })
                .show();
    }
}
