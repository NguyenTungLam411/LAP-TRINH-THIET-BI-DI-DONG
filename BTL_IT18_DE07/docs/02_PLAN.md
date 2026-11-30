# 02 — Kế hoạch thực hiện

Mỗi task xong sẽ có một file tài liệu trong `docs/tasks/` ghi lại việc đã làm, file đã tạo và cách kiểm tra.

| Task | Nội dung | Đáp ứng | Tài liệu | Trạng thái |
|------|----------|---------|----------|-----------|
| T1 | Khởi tạo project Gradle, cấu hình SDK, theme, màu, chuỗi, manifest | Nền tảng | `tasks/T01_setup.md` | ✅ |
| T2 | Tầng dữ liệu: model, SQLite (`AppDatabase`), `SeedLoader`, `StoryRepository`, `AppExecutors`, `ReaderSettings` | CSDL | `tasks/T02_data.md` | ✅ |
| T3 | Nội dung truyện mẫu `assets/stories.json` (6 thể loại, 12 truyện, nhiều chương) | Dữ liệu | `tasks/T03_content.md` | ✅ |
| T4 | Widget bìa `CoverView`, adapter thẻ truyện, `MainActivity` + BottomNav, tab **Kho sách** | R1 | `tasks/T04_home.md` | ✅ |
| T5 | Tab **Danh mục**, `StoryListActivity` (theo thể loại / Xem thêm), `SearchActivity` | R1 | `tasks/T05_category_search.md` | ✅ |
| T6 | `StoryDetailActivity`: tóm tắt, yêu thích, đọc/đọc tiếp, chương, truyện liên quan | R2 | `tasks/T06_detail.md` | ✅ |
| T7 | `ReaderActivity`: nội dung, chuyển chương, mục lục, cỡ chữ, màu nền, lưu tiến độ | R3 | `tasks/T07_reader.md` | ✅ |
| T8 | Tab **Tủ sách**: yêu thích / đang đọc, xoá khỏi tủ | R4 | `tasks/T08_bookshelf.md` | ✅ |
| T9 | Hướng dẫn sử dụng + khung báo cáo | Báo cáo | `03_HUONG_DAN_SU_DUNG.md`, `04_BAO_CAO.md` | ✅ |
| T10 | Đánh giá mức độ đáp ứng đề bài | Tổng kết | `05_DANH_GIA.md` | ✅ |

Thứ tự phụ thuộc: T1 → T2 → T3 → (T4, T5, T6, T7, T8 dùng chung adapter/repository) → T9 → T10.

## Cập nhật sau khi hoàn thành
- Tất cả 10 task đã xong; tài liệu từng task nằm trong `docs/tasks/`.
- Phát sinh ngoài kế hoạch: thêm `StoryRowAdapter` (dòng truyện có tóm tắt) cho danh sách theo thể loại và tìm kiếm; thêm chức năng chia sẻ và hoàn tác xoá.
- Đã cài Android SDK (`D:/Android/Sdk`), build APK, chạy máy ảo, sửa 3 lỗi phát hiện khi chạy, chụp 15 ảnh màn hình. Xem `05_DANH_GIA.md`.
