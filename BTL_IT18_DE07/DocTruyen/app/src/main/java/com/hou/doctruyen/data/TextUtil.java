package com.hou.doctruyen.data;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

/** Tiện ích xử lý chuỗi tiếng Việt. */
public final class TextUtil {

    private static final Pattern MARKS = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    private TextUtil() {
    }

    /**
     * Bỏ dấu tiếng Việt và chuyển về chữ thường, dùng cho tìm kiếm không phân biệt dấu.
     * Ví dụ: "Tấm Cám" -> "tam cam".
     */
    public static String normalize(String input) {
        if (input == null) return "";
        String s = input.replace('đ', 'd').replace('Đ', 'D');
        s = Normalizer.normalize(s, Normalizer.Form.NFD);
        s = MARKS.matcher(s).replaceAll("");
        return s.toLowerCase(Locale.ROOT).trim();
    }

    /** Định dạng số lượt đọc: 1234 -> "1,2K". */
    public static String formatCount(int n) {
        if (n >= 1_000_000) return String.format(Locale.US, "%.1fM", n / 1_000_000f).replace('.', ',');
        if (n >= 1_000) return String.format(Locale.US, "%.1fK", n / 1_000f).replace('.', ',');
        return String.valueOf(n);
    }
}
