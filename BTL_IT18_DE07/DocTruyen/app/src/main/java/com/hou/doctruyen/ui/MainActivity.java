package com.hou.doctruyen.ui;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hou.doctruyen.R;
import com.hou.doctruyen.ui.bookshelf.BookshelfFragment;
import com.hou.doctruyen.ui.category.CategoryFragment;
import com.hou.doctruyen.ui.common.Nav;
import com.hou.doctruyen.ui.home.HomeFragment;

/**
 * Màn hình chính gồm Toolbar (có nút tìm kiếm) và thanh điều hướng dưới với 3 tab:
 * Kho sách, Tủ sách, Danh mục. Các fragment được giữ lại (show/hide) để không mất vị trí cuộn.
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG_HOME = "home";
    private static final String TAG_SHELF = "shelf";
    private static final String TAG_CATEGORY = "category";
    private static final String STATE_TAB = "tab";

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        bottomNav = findViewById(R.id.bottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            showTab(item.getItemId());
            return true;
        });

        int tab = savedInstanceState != null
                ? savedInstanceState.getInt(STATE_TAB, R.id.nav_library)
                : R.id.nav_library;
        bottomNav.setSelectedItemId(tab);
        // Gọi trực tiếp để chắc chắn tab được hiển thị; showTab dùng commitNow nên gọi lặp không thêm trùng
        showTab(tab);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_TAB, bottomNav.getSelectedItemId());
    }

    private void showTab(int itemId) {
        String tag;
        if (itemId == R.id.nav_bookshelf) {
            tag = TAG_SHELF;
        } else if (itemId == R.id.nav_category) {
            tag = TAG_CATEGORY;
        } else {
            tag = TAG_HOME;
        }

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction tx = fm.beginTransaction();
        for (String t : new String[]{TAG_HOME, TAG_SHELF, TAG_CATEGORY}) {
            Fragment f = fm.findFragmentByTag(t);
            if (f != null && !t.equals(tag)) tx.hide(f);
        }
        Fragment target = fm.findFragmentByTag(tag);
        if (target == null) {
            tx.add(R.id.fragmentContainer, createFragment(tag), tag);
        } else {
            tx.show(target);
        }
        // commitNow để lần gọi kế tiếp tìm thấy fragment ngay, tránh thêm trùng
        tx.commitNow();
    }

    private Fragment createFragment(String tag) {
        switch (tag) {
            case TAG_SHELF:
                return new BookshelfFragment();
            case TAG_CATEGORY:
                return new CategoryFragment();
            default:
                return new HomeFragment();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_search) {
            Nav.openSearch(this);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
