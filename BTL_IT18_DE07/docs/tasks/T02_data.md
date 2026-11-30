# T2 — Tầng dữ liệu

## Đã làm
| Lớp | Vai trò |
|-----|---------|
| `data/model/Category, Story, Chapter, ReadingProgress` | Đối tượng dữ liệu (POJO) |
| `data/AppDatabase` | `SQLiteOpenHelper`: tạo 5 bảng `categories`, `stories`, `chapters`, `favorites`, `reading_progress` + 2 index; bật khoá ngoại; gọi `SeedLoader` ở `onCreate` |
| `data/SeedLoader` | Đọc `assets/stories.json` (thư viện `org.json` có sẵn), ghi thể loại, truyện, chương vào CSDL ở lần chạy đầu |
| `data/StoryRepository` | Singleton, mọi truy vấn của app (xem bảng dưới) |
| `data/TextUtil` | Bỏ dấu tiếng Việt cho tìm kiếm (`"Tấm Cám"` → `"tam cam"`), định dạng lượt đọc (`12500` → `12,5K`) |
| `data/AppExecutors` | Luồng nền đơn cho SQLite + Handler luồng chính |
| `data/ReaderSettings` | SharedPreferences: cỡ chữ (14–30sp), nền đọc (sáng/giấy cũ/tối) |

## API của `StoryRepository`
| Hàm | Câu truy vấn chính | Dùng ở |
|-----|--------------------|--------|
| `getCategories()` | categories + đếm số truyện | Danh mục |
| `getNewest/getPopular/getFeatured(limit)` | ORDER BY `created_at` / `view_count`; WHERE `featured=1` | Kho sách, Xem thêm |
| `getStoriesByCategory(id)` | WHERE `category_id=?` | Truyện theo thể loại (R1) |
| `search(q)` | `search_key LIKE %q%` (đã bỏ dấu, có ESCAPE) | Tìm kiếm |
| `getStory(id)`, `getRelated(...)` | | Chi tiết (R2) |
| `getChapterTitles(id)`, `getChapter(id, idx)` | | Mục lục, Đọc (R3) |
| `isFavorite/setFavorite/getFavorites` | bảng `favorites` | Tủ sách (R4) |
| `getProgress/saveProgress/removeProgress/getReadingStories` | bảng `reading_progress` | Đọc tiếp, Đang đọc |
| `incrementViewCount(id)` | `view_count + 1` | Mỗi lần mở đọc |

## Quyết định
- Dùng `SQLiteOpenHelper` thay vì Room để không cần annotation processor và bám nội dung môn học.
- Cột `search_key` lưu sẵn chuỗi không dấu của "tên + tác giả", nên gõ "tam cam" vẫn tìm được "Tấm Cám".
- Tất cả hàm Repository là đồng bộ; ViewModel gọi chúng qua `AppExecutors.io()` để không chặn giao diện.
