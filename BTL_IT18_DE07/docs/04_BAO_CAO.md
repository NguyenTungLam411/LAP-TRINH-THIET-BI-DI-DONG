# BÁO CÁO BÀI TẬP LỚN
## Môn: Lập trình trên thiết bị di động
## Đề 07: Xây dựng ứng dụng đọc truyện trên Android

> Nhóm: ……………… · Lớp: IT18 · Giảng viên hướng dẫn: ………………
> *(Điền thông tin nhóm. Ảnh chụp màn hình chèn vào các vị trí đánh dấu 📷 sau khi chạy ứng dụng.)*

---

## Chương 1. Phân tích yêu cầu đề tài

### 1.1 Yêu cầu của đề
Xây dựng ứng dụng đọc truyện trên Android, thiết kế giao diện theo hình mẫu, gồm:
1. Hiển thị danh sách truyện theo thể loại.
2. Giao diện thông tin tóm tắt của một truyện.
3. Giao diện đọc truyện.
4. Giao diện tủ sách lưu trữ các truyện đã thích.

### 1.2 Phân tích hình mẫu
Hình mẫu trong đề gồm 4 màn: **Kho sách** (các hàng truyện cuộn ngang "Sách mới nhất", "Sách đọc nhiều", "Sách nổi bật" kèm "Xem thêm…"), **Thông tin sách** (bìa, tên, tác giả, nút ĐỌC, icon tim, phần Giới thiệu, Sách liên quan), **Đọc sách** (Toolbar tên sách, nội dung chữ lớn), **Tủ sách** (lưới bìa, bộ lọc "Tủ sách của bạn"). Thanh điều hướng dưới có 3 mục: Kho sách, Tủ sách, Danh mục. Màu chủ đạo xanh lá. Toolbar có icon tìm kiếm.

### 1.3 Tác nhân và ca sử dụng
Tác nhân duy nhất là **người đọc**. Các ca sử dụng: xem kho truyện; xem thể loại và truyện theo thể loại; tìm kiếm truyện; xem thông tin truyện; đọc truyện (chuyển chương, mục lục, chỉnh cỡ chữ, màu nền); thêm/bỏ yêu thích; xem tủ sách (yêu thích, đang đọc); xoá khỏi tủ sách; chia sẻ truyện.

### 1.4 Yêu cầu phi chức năng
- Chạy offline, khởi động nhanh, không cần đăng nhập.
- Giao diện tiếng Việt, tìm kiếm không phân biệt dấu.
- Không mất tiến độ đọc khi thoát app hoặc xoay màn hình.
- Hỗ trợ Android 7.0 (API 24) trở lên.

---

## Chương 2. Giải pháp thực hiện

### 2.1 Giải pháp kỹ thuật và thư viện
| Thành phần | Giải pháp |
|------------|-----------|
| Ngôn ngữ, IDE | Java 17, Android Studio, Gradle 8.7, AGP 8.5.2 |
| Kiến trúc | MVVM: Activity/Fragment → ViewModel (LiveData) → Repository → SQLite |
| Giao diện | XML layout, Material Components (Toolbar, BottomNavigationView, MaterialCardView, MaterialButton, Slider, Snackbar) |
| Danh sách | RecyclerView với LinearLayoutManager (ngang/dọc) và GridLayoutManager |
| Lưu trữ | SQLite (`SQLiteOpenHelper`) cho truyện, chương, yêu thích, tiến độ; SharedPreferences cho cài đặt đọc |
| Dữ liệu mẫu | `assets/stories.json`, đọc bằng `org.json`, nạp vào SQLite ở lần chạy đầu |
| Bìa truyện | View tự vẽ `CoverView` (gradient + chữ), không dùng ảnh bản quyền |
| Đa luồng | `ExecutorService` cho truy vấn CSDL, `LiveData.postValue` trả kết quả về giao diện |
| Chia sẻ | `Intent.ACTION_SEND` |

| Thư viện (Gradle) | Phiên bản |
|-------------------|-----------|
| androidx.appcompat:appcompat | 1.7.0 |
| com.google.android.material:material | 1.12.0 |
| androidx.recyclerview:recyclerview | 1.3.2 |
| androidx.constraintlayout:constraintlayout | 2.1.4 |
| androidx.fragment:fragment | 1.8.2 |
| androidx.lifecycle:lifecycle-viewmodel, lifecycle-livedata | 2.8.4 |

### 2.2 Thiết kế cơ sở dữ liệu
CSDL `doctruyen.db` gồm 5 bảng:

```
categories (id PK, name, description, icon_color)
stories    (id PK, category_id FK→categories, title, author, summary, status,
            cover_color_start, cover_color_end, view_count, rating, featured,
            created_at, search_key)
chapters   (id PK, story_id FK→stories, chapter_index, title, content)  UNIQUE(story_id, chapter_index)
favorites  (story_id PK/FK→stories, added_at)
reading_progress (story_id PK/FK→stories, chapter_index, scroll_percent, updated_at)
```

Quan hệ: một thể loại có nhiều truyện; một truyện có nhiều chương; một truyện có tối đa một bản ghi yêu thích và một bản ghi tiến độ. Khoá ngoại dùng `ON DELETE CASCADE`. Cột `search_key` lưu tên và tác giả đã bỏ dấu để tìm kiếm không dấu.

📷 *Chèn sơ đồ ERD (có thể vẽ lại từ mô tả trên bằng draw.io).*

### 2.3 Sơ đồ phân cấp chức năng
```
Ứng dụng Đọc Truyện
├── 1. Kho sách: 1.1 Truyện mới nhất · 1.2 Đọc nhiều · 1.3 Nổi bật · 1.4 Tìm kiếm
├── 2. Danh mục: 2.1 Danh sách thể loại · 2.2 Truyện theo thể loại
├── 3. Thông tin truyện: 3.1 Thông tin · 3.2 Đọc/Đọc tiếp · 3.3 Yêu thích · 3.4 Giới thiệu, chương · 3.5 Liên quan · 3.6 Chia sẻ
├── 4. Đọc truyện: 4.1 Nội dung · 4.2 Chuyển chương, mục lục · 4.3 Cỡ chữ, màu nền · 4.4 Lưu vị trí
└── 5. Tủ sách: 5.1 Yêu thích · 5.2 Đang đọc · 5.3 Xoá / hoàn tác
```

### 2.4 Thiết kế giao diện (prototype)
```
┌ Kho sách ──────────────┐ ┌ Thông tin truyện ─ ⇪ ♡ ┐ ┌ Tấm Cám ─────────── Aa ┐ ┌ Đọc Truyện ──────── 🔍 ┐
│ Truyện mới nhất  Xem…  │ │ ┌────┐ Tấm Cám          │ │ Chương 1: Giỏ tép...   │ │ 2 truyện  Yêu thích ▾  │
│ [▭][▭][▭][▭] →         │ │ │bìa │ Tác giả: ...     │ │                        │ │ [▭] [▭] [▭]            │
│ Truyện đọc nhiều Xem…  │ │ │    │ Thể loại: ...    │ │ Ngày xưa, có hai chị   │ │ Thạch  Rùa              │
│ [▭][▭][▭][▭] →         │ │ └────┘ 3 chương·15,4K   │ │ em cùng cha khác mẹ... │ │ Sanh   và Thỏ           │
│ Truyện nổi bật   Xem…  │ │        [    ĐỌC     ]   │ │                        │ │                        │
│ [▭] [▭] [▭]            │ │ Giới thiệu ...          │ │                        │ │                        │
│                        │ │ Danh sách chương ...    │ │                        │ │                        │
├────────────────────────┤ │ Truyện liên quan [▭][▭] │ ├────────────────────────┤ ├────────────────────────┤
│ Kho sách Tủ sách D.mục │ └─────────────────────────┘ │◀ Ch.trước 1/3 Ch.sau ▶│ │ Kho sách Tủ sách D.mục │
└────────────────────────┘                             └────────────────────────┘ └────────────────────────┘
```
Ảnh chụp trên máy ảo Pixel 6, Android 14:

| Kho sách | Danh mục | Truyện theo thể loại | Tìm kiếm không dấu |
|---|---|---|---|
| ![](screenshots/01_kho_sach.png) | ![](screenshots/02_danh_muc.png) | ![](screenshots/03_truyen_theo_the_loai.png) | ![](screenshots/04_tim_kiem.png) |

| Thông tin truyện | Đọc truyện | Cài đặt đọc (nền Tối) | Nền Giấy cũ |
|---|---|---|---|
| ![](screenshots/05_thong_tin_truyen.png) | ![](screenshots/06_doc_truyen.png) | ![](screenshots/07_cai_dat_doc.png) | ![](screenshots/08_doc_nen_giay.png) |

| Đọc tiếp | Mục lục | Tủ sách: Yêu thích | Tủ sách: Đang đọc |
|---|---|---|---|
| ![](screenshots/09_doc_tiep.png) | ![](screenshots/11_muc_luc.png) | ![](screenshots/12_tu_sach_yeu_thich.png) | ![](screenshots/13_tu_sach_dang_doc.png) |

---

## Chương 3. Thực hiện lập trình

### 3.1 Cấu trúc project
```
com.hou.doctruyen
├── App                          (khởi tạo Repository)
├── data/                        AppDatabase, SeedLoader, StoryRepository, AppExecutors, ReaderSettings, TextUtil
├── data/model/                  Category, Story, Chapter, ReadingProgress
├── widget/CoverView             (vẽ bìa)
└── ui/
    ├── MainActivity             (Toolbar + BottomNavigationView)
    ├── home/                    HomeFragment, HomeViewModel          → Kho sách
    ├── category/                CategoryFragment, CategoryViewModel, CategoryAdapter → Danh mục
    ├── list/                    StoryListActivity, StoryListViewModel → Truyện theo thể loại, Xem thêm
    ├── search/                  SearchActivity                        → Tìm kiếm
    ├── detail/                  StoryDetailActivity, DetailViewModel, ChapterAdapter → Thông tin truyện
    ├── reader/                  ReaderActivity, ReaderViewModel       → Đọc truyện
    ├── bookshelf/               BookshelfFragment, BookshelfViewModel → Tủ sách
    └── common/                  StoryCardAdapter, StoryRowAdapter, Nav, GridUtil
```

### 3.2 Các điểm cài đặt chính
- **Nạp dữ liệu lần đầu**: `AppDatabase.onCreate()` tạo bảng rồi gọi `SeedLoader.seed()` đọc `stories.json`.
- **Truy vấn không chặn giao diện**: ViewModel gọi Repository trong `AppExecutors.io()`, đẩy kết quả bằng `postValue()`; Activity/Fragment `observe()` để cập nhật adapter.
- **Danh sách theo thể loại**: `SELECT ... FROM stories s JOIN categories c ... WHERE s.category_id = ?`.
- **Tìm kiếm không dấu**: `TextUtil.normalize()` (Normalizer NFD, bỏ dấu, đ→d) cho cả dữ liệu và từ khoá; `LIKE ? ESCAPE '!'`; trễ 250ms khi gõ.
- **Yêu thích**: `INSERT ... ON CONFLICT REPLACE` / `DELETE` trên bảng `favorites`; icon tim đổi theo LiveData.
- **Đọc tiếp đúng chỗ**: lưu `scroll_percent` (tỉ lệ 0..1) khi `onPause` và khi chuyển chương; khôi phục bằng `post()` sau khi TextView đo xong.
- **Cài đặt đọc**: SharedPreferences; áp dụng ngay khi kéo thanh trượt hoặc chọn nền.
- **Tủ sách**: Spinner chọn Yêu thích / Đang đọc; nhấn giữ để xoá, Snackbar hoàn tác.

### 3.3 Kiểm thử
| # | Kịch bản | Kết quả mong đợi |
|---|----------|------------------|
| 1 | Mở app lần đầu | Kho sách hiện 3 nhóm truyện |
| 2 | Danh mục → Cổ tích Việt Nam | 4 truyện: Cây tre trăm đốt, Sọ Dừa, Thạch Sanh, Tấm Cám |
| 3 | Tìm `tam cam` | Ra "Tấm Cám" |
| 4 | Thông tin truyện → ♡ → tab Tủ sách | Truyện xuất hiện trong Yêu thích |
| 5 | Đọc chương 2, cuộn giữa trang, thoát, mở lại → ĐỌC TIẾP | Mở chương 2 ở giữa trang |
| 6 | Đổi cỡ chữ 26, nền Tối, thoát và đọc truyện khác | Giữ cỡ chữ 26, nền Tối |
| 7 | Tủ sách → nhấn giữ → Xoá → Hoàn tác | Truyện bị xoá rồi xuất hiện lại |
| 8 | Xoay ngang màn đọc | Không mất chương, không tải lại |

Cả 8 kịch bản đã chạy đạt trên máy ảo Pixel 6 / Android 14; build không lỗi, Android Lint 0 lỗi. Trong lúc test đã phát hiện và sửa 3 lỗi (nút chuyển chương xuống dòng, tiến độ chưa lưu khi app bị tắt đột ngột, thời gian hoàn tác quá ngắn). Chi tiết xem `docs/05_DANH_GIA.md`.

---

## Chương 4. Hướng dẫn sử dụng
Xem chi tiết tại `docs/03_HUONG_DAN_SU_DUNG.md` (cài đặt, Kho sách, Danh mục, Tìm kiếm, Thông tin truyện, Đọc truyện, Tủ sách).

## Kết luận
Ứng dụng đáp ứng đủ 4 yêu cầu của đề 07 và bám bố cục hình mẫu. Hướng phát triển: lấy truyện từ máy chủ (Retrofit + REST API hoặc Firebase), tải ảnh bìa thật (Glide), đăng nhập và đồng bộ tủ sách giữa các thiết bị, đọc truyện bằng giọng nói (TextToSpeech), bình luận và đánh giá truyện.
