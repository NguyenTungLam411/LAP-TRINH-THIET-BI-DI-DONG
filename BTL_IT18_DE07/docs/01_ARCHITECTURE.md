# 01 — Kiến trúc ứng dụng "Đọc Truyện" (Đề 07)

## 1. Phân tích yêu cầu đề bài

Đề 07: **Xây dựng ứng dụng đọc truyện trên Android**, thiết kế giao diện theo hình mẫu trong đề.

| Mã | Yêu cầu của đề | Diễn giải chức năng |
|----|----------------|---------------------|
| R1 | Hiển thị danh sách truyện theo thể loại | Tab **Danh mục** liệt kê các thể loại, chọn một thể loại để xem danh sách truyện của nó. Tab **Kho sách** hiển thị các nhóm: Truyện mới nhất, Đọc nhiều, Nổi bật (giống hình mẫu). |
| R2 | Giao diện thông tin tóm tắt của một truyện | Màn **Chi tiết truyện**: bìa, tên, tác giả, thể loại, số chương, lượt đọc, nút **ĐỌC** / **ĐỌC TIẾP**, nút trái tim (thêm vào tủ sách), phần **Giới thiệu**, danh sách chương, **Truyện liên quan**. |
| R3 | Giao diện đọc truyện | Màn **Đọc truyện**: nội dung chương, chuyển chương trước/sau, mục lục, chỉnh cỡ chữ, đổi nền (sáng / giấy cũ / tối), tự lưu vị trí đang đọc. |
| R4 | Giao diện tủ sách lưu trữ các truyện đã thích | Tab **Tủ sách**: lưới các truyện yêu thích, bộ lọc "Truyện yêu thích / Đang đọc", nhấn giữ để xoá khỏi tủ. |

Yêu cầu chung của môn (báo cáo): phân tích đề, giải pháp kỹ thuật (thư viện), thiết kế CSDL, sơ đồ phân cấp chức năng, thiết kế giao diện, lập trình, hướng dẫn sử dụng. Các mục này được viết trong thư mục `docs/`.

Chức năng bổ sung (ngoài đề, có trong hình mẫu): ô **tìm kiếm** trên thanh tiêu đề, **Xem thêm** ở từng nhóm truyện.

## 2. Quyết định kỹ thuật

| Hạng mục | Lựa chọn | Lý do |
|----------|----------|-------|
| Ngôn ngữ | **Java 17** | Ngôn ngữ được dạy phổ biến trong môn; Android Studio hỗ trợ đầy đủ. |
| Giao diện | **XML layout** + Material Components | Đúng phong cách hình mẫu (Toolbar xanh lá, BottomNavigationView, CardView). |
| Kiến trúc | **MVVM rút gọn**: Activity/Fragment → ViewModel (LiveData) → Repository → SQLite | Tách giao diện khỏi dữ liệu, dữ liệu không bị mất khi xoay màn hình, truy vấn chạy nền. |
| CSDL | **SQLite** qua `SQLiteOpenHelper` | Có sẵn trong Android, không cần thư viện ngoài, phù hợp nội dung môn học. |
| Nguồn dữ liệu | File `assets/stories.json`, nạp vào SQLite ở lần chạy đầu | App chạy **offline**, không phụ thuộc server. JSON đọc bằng `org.json` có sẵn. |
| Ảnh bìa | Vẽ bằng code (`CoverView`: nền gradient + tên truyện) | Không dùng ảnh có bản quyền, APK nhẹ, mỗi truyện có màu riêng. |
| Cài đặt đọc | `SharedPreferences` | Lưu cỡ chữ, màu nền. |
| SDK | minSdk 24, target/compileSdk 34 | Chạy được trên ~97% thiết bị Android. |

### Thư viện sử dụng

| Thư viện | Dùng để |
|----------|---------|
| `androidx.appcompat:appcompat` | AppCompatActivity, Toolbar, AlertDialog |
| `com.google.android.material:material` | BottomNavigationView, MaterialCardView, MaterialButton, Slider, theme |
| `androidx.recyclerview:recyclerview` | Danh sách ngang/dọc/lưới |
| `androidx.constraintlayout:constraintlayout` | Bố cục màn chi tiết |
| `androidx.lifecycle:lifecycle-viewmodel` / `lifecycle-livedata` | ViewModel + LiveData |
| `androidx.fragment:fragment` | 3 tab của màn chính |
| `android.database.sqlite` (có sẵn) | Lưu truyện, chương, yêu thích, tiến độ đọc |
| `org.json` (có sẵn) | Đọc dữ liệu mẫu từ assets |

## 3. Sơ đồ phân lớp

```
┌──────────────────────── UI (ui/*) ───────────────────────────┐
│ MainActivity ─┬─ HomeFragment       (Kho sách)                │
│               ├─ BookshelfFragment  (Tủ sách)                 │
│               └─ CategoryFragment   (Danh mục)                │
│ StoryListActivity  (truyện theo thể loại / Xem thêm)          │
│ SearchActivity     (tìm kiếm)                                 │
│ StoryDetailActivity(tóm tắt truyện)                           │
│ ReaderActivity     (đọc truyện)                               │
│ adapters: StoryCardAdapter, CategoryAdapter, ChapterAdapter   │
└───────────────┬───────────────────────────────────────────────┘
                │ observe LiveData
┌───────────────▼──────── ViewModel (ui/*ViewModel) ────────────┐
│ HomeViewModel, BookshelfViewModel, CategoryViewModel,         │
│ StoryListViewModel, DetailViewModel, ReaderViewModel          │
└───────────────┬───────────────────────────────────────────────┘
                │ gọi qua AppExecutors (luồng nền)
┌───────────────▼──────── Data (data/*) ────────────────────────┐
│ StoryRepository (singleton)                                   │
│   └─ AppDatabase (SQLiteOpenHelper) ── SeedLoader(stories.json)│
│ ReaderSettings (SharedPreferences)                            │
│ model: Category, Story, Chapter, ReadingProgress              │
└───────────────────────────────────────────────────────────────┘
```

Luồng dữ liệu: View gọi `viewModel.load()` → ViewModel chạy truy vấn của Repository trên `AppExecutors.io()` → `postValue()` vào `MutableLiveData` → View cập nhật adapter.

## 4. Thiết kế cơ sở dữ liệu (SQLite: `doctruyen.db`)

```
categories(id PK, name, description, icon_color)
      1 ──< n
stories(id PK, category_id FK, title, author, summary, status,
        cover_color_start, cover_color_end, view_count, rating,
        featured, created_at)
      1 ──< n
chapters(id PK, story_id FK, chapter_index, title, content)

favorites(story_id PK/FK, added_at)                 -- tủ sách
reading_progress(story_id PK/FK, chapter_index,
                 scroll_percent, updated_at)          -- đang đọc
```

| Bảng | Cột chính | Ghi chú |
|------|-----------|---------|
| `categories` | `name`, `description`, `icon_color` | 6 thể loại |
| `stories` | `view_count` (tăng mỗi lần mở đọc), `featured` (0/1), `created_at` (epoch ms) | "Mới nhất" sắp theo `created_at`, "Đọc nhiều" theo `view_count`, "Nổi bật" lọc `featured = 1` |
| `chapters` | `chapter_index` bắt đầu từ 0 | UNIQUE(story_id, chapter_index) |
| `favorites` | `added_at` | Có bản ghi = truyện nằm trong tủ sách |
| `reading_progress` | `chapter_index`, `scroll_percent` (0–1) | Ghi đè mỗi khi rời màn đọc / đổi chương |

Index: `stories(category_id)`, `chapters(story_id)`.

## 5. Sơ đồ phân cấp chức năng

```
Ứng dụng Đọc Truyện
├── 1. Kho sách
│   ├── 1.1 Truyện mới nhất (cuộn ngang, Xem thêm)
│   ├── 1.2 Truyện đọc nhiều (cuộn ngang, Xem thêm)
│   ├── 1.3 Truyện nổi bật (lưới)
│   └── 1.4 Tìm kiếm truyện theo tên / tác giả
├── 2. Danh mục (R1)
│   ├── 2.1 Danh sách thể loại (kèm số truyện)
│   └── 2.2 Danh sách truyện theo thể loại
├── 3. Thông tin truyện (R2)
│   ├── 3.1 Bìa, tên, tác giả, thể loại, số chương, lượt đọc, trạng thái
│   ├── 3.2 Đọc từ đầu / Đọc tiếp
│   ├── 3.3 Thêm / bỏ yêu thích (tủ sách)
│   ├── 3.4 Giới thiệu, danh sách chương
│   └── 3.5 Truyện liên quan (cùng thể loại)
├── 4. Đọc truyện (R3)
│   ├── 4.1 Hiển thị nội dung chương
│   ├── 4.2 Chương trước / chương sau / mục lục
│   ├── 4.3 Cỡ chữ, màu nền (sáng / giấy / tối)
│   └── 4.4 Tự lưu và khôi phục vị trí đọc
└── 5. Tủ sách (R4)
    ├── 5.1 Truyện yêu thích
    ├── 5.2 Truyện đang đọc (lịch sử)
    └── 5.3 Xoá khỏi tủ sách
```

## 6. Điều hướng màn hình

```
MainActivity [BottomNav]
  ├─ Kho sách ──(Xem thêm)──> StoryListActivity(mode=NEWEST|POPULAR|FEATURED)
  ├─ Danh mục ──(chọn)─────> StoryListActivity(mode=CATEGORY, categoryId)
  ├─ Tủ sách
  └─ (icon tìm kiếm) ──────> SearchActivity
Mọi thẻ truyện ──> StoryDetailActivity(storyId) ──(ĐỌC/chương)──> ReaderActivity(storyId, chapterIndex)
```

## 7. Cấu trúc thư mục

```
BTL_IT18_DE07/
├── docs/                     # Tài liệu (kiến trúc, kế hoạch, từng task, đánh giá, HDSD)
└── DocTruyen/                # Project Android Studio
    ├── settings.gradle, build.gradle, gradle.properties, gradle/wrapper/
    └── app/
        ├── build.gradle
        └── src/main/
            ├── AndroidManifest.xml
            ├── assets/stories.json
            ├── java/com/hou/doctruyen/
            │   ├── App.java
            │   ├── data/ (AppDatabase, SeedLoader, StoryRepository, ReaderSettings, AppExecutors)
            │   ├── data/model/ (Category, Story, Chapter, ReadingProgress)
            │   ├── ui/ (MainActivity, home/, category/, bookshelf/, list/, search/, detail/, reader/)
            │   └── widget/CoverView.java
            └── res/ (layout, menu, drawable, values, color)
```

## 8. Thiết kế giao diện (bám hình mẫu trong đề)

- Màu chủ đạo xanh lá `#2E8B57`, nền trắng, thẻ truyện bo góc có bóng.
- **Kho sách**: Toolbar "Đọc truyện" + icon tìm kiếm; các khối tiêu đề "Truyện mới nhất — Xem thêm…", danh sách thẻ cuộn ngang (bìa 2:3 + tên 2 dòng).
- **Chi tiết**: Toolbar có nút back và icon trái tim; bìa bên trái, tên/tác giả/thể loại bên phải, nút xanh **ĐỌC**; tiêu đề "Giới thiệu", "Danh sách chương", "Truyện liên quan".
- **Đọc**: Toolbar tên truyện + tên chương; nội dung chữ lớn trong ScrollView; thanh dưới: ◀ Chương trước | Mục lục | Chương sau ▶; menu Aa (cỡ chữ, nền).
- **Tủ sách**: Spinner "Truyện yêu thích / Đang đọc", lưới 3 cột thẻ truyện.
- **Danh mục**: danh sách thể loại dạng thẻ màu, có số truyện.
