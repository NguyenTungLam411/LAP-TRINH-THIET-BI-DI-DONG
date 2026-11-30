package com.hou.doctruyen.ui.category;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.hou.doctruyen.R;
import com.hou.doctruyen.ui.common.Nav;

/** Tab "Danh mục": liệt kê các thể loại; chọn một thể loại để xem danh sách truyện (yêu cầu R1). */
public class CategoryFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_category, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView rv = view.findViewById(R.id.rvCategories);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        CategoryAdapter adapter = new CategoryAdapter(c -> Nav.openCategory(requireContext(), c.id));
        rv.setAdapter(adapter);

        CategoryViewModel vm = new ViewModelProvider(this).get(CategoryViewModel.class);
        vm.getCategories().observe(getViewLifecycleOwner(), adapter::submit);
        if (savedInstanceState == null || vm.getCategories().getValue() == null) {
            vm.load();
        }
    }
}
