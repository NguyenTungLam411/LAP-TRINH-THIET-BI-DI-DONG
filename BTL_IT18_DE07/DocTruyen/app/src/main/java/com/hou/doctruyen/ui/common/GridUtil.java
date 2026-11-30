package com.hou.doctruyen.ui.common;

import android.content.Context;
import android.util.DisplayMetrics;

/** Tính số cột lưới theo chiều rộng màn hình (mỗi thẻ khoảng 120dp, tối thiểu 3 cột). */
public final class GridUtil {

    private GridUtil() {
    }

    public static int spanCount(Context ctx) {
        DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
        float widthDp = dm.widthPixels / dm.density;
        return Math.max(3, (int) (widthDp / 120));
    }
}
