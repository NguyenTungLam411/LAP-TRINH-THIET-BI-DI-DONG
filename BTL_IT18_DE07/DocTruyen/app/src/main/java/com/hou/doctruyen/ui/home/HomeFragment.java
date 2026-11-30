package com.hou.doctruyen.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hou.doctruyen.R;
import com.hou.doctruyen.ui.common.GridUtil;
import com.hou.doctruyen.ui.common.Nav;
import com.hou.doctruyen.ui.common.StoryCardAdapter;
import com.hou.doctruyen.ui.list.StoryListActivity;

/** Tab "Kho sách": Truyện mới nhất, Truyện đọc nhiều (cuộn ngang) và Truyện nổi bật (lưới). */
public class HomeFragment extends Fragment {

    private HomeViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(this).get(HomeViewModel.class);

        StoryCardAdapter.Listener open = story -> Nav.openDetail(requireContext(), story.id);

        StoryCardAdapter newestAdapter = setupSection(view.findViewById(R.id.sectionNewest),
                R.string.section_newest, StoryListActivity.MODE_NEWEST, false, open);
        StoryCardAdapter popularAdapter = setupSection(view.findViewById(R.id.sectionPopular),
                R.string.section_popular, StoryListActivity.MODE_POPULAR, false, open);
        StoryCardAdapter featuredAdapter = setupSection(view.findViewById(R.id.sectionFeatured),
                R.string.section_featured, StoryListActivity.MODE_FEATURED, true, open);

        viewModel.getNewest().observe(getViewLifecycleOwner(), newestAdapter::submit);
        viewModel.getPopular().observe(getViewLifecycleOwner(), popularAdapter::submit);
        viewModel.getFeatured().observe(getViewLifecycleOwner(), featuredAdapter::submit);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Tải lại để cập nhật thứ tự "Đọc nhiều" sau khi người dùng đọc truyện
        viewModel.load();
    }

    private StoryCardAdapter setupSection(View section, @StringRes int title, int listMode, boolean grid,
                                          StoryCardAdapter.Listener listener) {
        TextView tvTitle = section.findViewById(R.id.tvSectionTitle);
        TextView tvMore = section.findViewById(R.id.tvSeeMore);
        RecyclerView rv = section.findViewById(R.id.rvSection);

        tvTitle.setText(title);
        tvMore.setOnClickListener(v -> Nav.openList(requireContext(), listMode));

        StoryCardAdapter adapter = new StoryCardAdapter(grid, listener);
        if (grid) {
            rv.setLayoutManager(new GridLayoutManager(requireContext(), GridUtil.spanCount(requireContext())));
        } else {
            rv.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        }
        rv.setAdapter(adapter);
        return adapter;
    }
}
