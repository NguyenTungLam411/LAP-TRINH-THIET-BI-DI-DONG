# 05 — Đánh giá mức độ đáp ứng đề bài

## 1. Yêu cầu chức năng của Đề 07

| Yêu cầu | Mức độ | Thực hiện ở | Ghi chú |
|---------|--------|-------------|---------|
| R1. Hiển thị danh sách truyện theo thể loại | ✅ Đủ | Tab Danh mục → `StoryListActivity(MODE_CATEGORY)`; Kho sách có thêm 3 nhóm Mới nhất / Đọc nhiều / Nổi bật | 6 thể loại, 16 truyện |
| R2. Giao diện thông tin tóm tắt của một truyện | ✅ Đủ | `StoryDetailActivity` | Bìa, tên, tác giả, thể loại, số chương, lượt đọc, trạng thái, điểm, giới thiệu, danh sách chương, truyện liên quan, ĐỌC/ĐỌC TIẾP, ♥, chia sẻ |
| R3. Giao diện đọc truyện | ✅ Đủ | `ReaderActivity` | Chuyển chương, mục lục, cỡ chữ, 3 màu nền, tự lưu và khôi phục vị trí |
| R4. Giao diện tủ sách lưu các truyện đã thích | ✅ Đủ | Tab Tủ sách | Yêu thích + Đang đọc, xoá có hoàn tác, lưu bền vững trong SQLite |
| Thiết kế giao diện như hình mẫu | ✅ Bám sát | Toàn app | Toolbar xanh, bottom nav 3 tab đúng tên, hàng truyện cuộn ngang + "Xem thêm…", nút ĐỌC xanh, icon tim, bộ lọc tủ sách. Khác biệt: bìa vẽ bằng code thay vì ảnh thật |

## 2. Yêu cầu chung về sản phẩm nộp

| Hạng mục bắt buộc | Trạng thái | Vị trí |
|-------------------|-----------|--------|
| Báo cáo: Phân tích yêu cầu đề tài | ✅ Bản nháp | `04_BAO_CAO.md` Chương 1 |
| Báo cáo: Giải pháp kỹ thuật, thư viện | ✅ Bản nháp | Chương 2.1 |
| Báo cáo: Thiết kế CSDL | ✅ Bản nháp | Chương 2.2 (còn thiếu hình ERD vẽ) |
| Báo cáo: Sơ đồ phân cấp chức năng | ✅ Bản nháp | Chương 2.3 |
| Báo cáo: Thiết kế giao diện (prototype) | ✅ | Chương 2.4: wireframe + 15 ảnh chụp thật trong `docs/screenshots/` |
| Báo cáo: Thực hiện lập trình | ✅ Bản nháp | Chương 3 |
| Báo cáo: Hướng dẫn sử dụng từng chức năng | ✅ | `03_HUONG_DAN_SU_DUNG.md` |
| Project bài tập | ✅ Mã nguồn đầy đủ | `DocTruyen/` |

## 3. Đã kiểm tra những gì
| Kiểm tra | Kết quả |
|----------|---------|
| Build `gradlew clean assembleDebug` (Android SDK 34, AGP 8.5.2) | ✅ Thành công, APK 5,7 MB |
| Android Lint | ✅ 0 lỗi; 17 cảnh báo nhỏ (gợi ý nâng phiên bản thư viện, `notifyDataSetChanged`, overdraw) |
| Chạy trên máy ảo Pixel 6, Android 14 (API 34) | ✅ Không crash (crash log trống suốt quá trình test) |
| Schema SQLite + toàn bộ câu SQL của Repository, chạy trên dữ liệu mẫu | ✅ Đúng; phát hiện và sửa lỗi `ESCAPE` |
| Dữ liệu `stories.json` (id trùng, thể loại, màu, chương rỗng) | ✅ Hợp lệ |

### Kịch bản đã chạy trên máy ảo
| # | Kịch bản | Kết quả | Ảnh |
|---|----------|---------|-----|
| 1 | Mở app → Kho sách 3 nhóm truyện | ✅ | `01_kho_sach.png` |
| 2 | Danh mục → Cổ tích Việt Nam → 4 truyện | ✅ | `02`, `03` |
| 3 | Tìm `son tinh` (không dấu) → Sơn Tinh, Thủy Tinh | ✅ | `04_tim_kiem.png` |
| 4 | Thông tin truyện, bấm ♥ → tim đặc | ✅ | `05`, `09` |
| 5 | ĐỌC → chương 1; Chương sau → chương 2; Mục lục | ✅ | `06`, `11` |
| 6 | Cài đặt đọc: nền Tối, Giấy cũ | ✅ | `07`, `08` |
| 7 | Cuộn giữa chương 2 → thoát → nút thành "ĐỌC TIẾP · CHƯƠNG 2", chương 2 có nhãn "Đang đọc" | ✅ | `09_doc_tiep.png` |
| 8 | ĐỌC TIẾP → mở đúng vị trí cuộn cũ | ✅ (ảnh 10 trùng ảnh 08) | `10` |
| 9 | Tủ sách: Yêu thích (2 truyện), Đang đọc (1 truyện) | ✅ | `12`, `13` |
| 10 | Nhấn giữ → Xoá (2→1) → Hoàn tác (1→2) | ✅ | `14`, `15` |
| 11 | Tắt và bật lại máy ảo → tủ sách vẫn còn | ✅ | |

### Lỗi phát hiện khi chạy thật và đã sửa
1. Nút "CHƯƠNG TRƯỚC" bị xuống 2 dòng do nút Material tự viết hoa → thêm style `Widget.DocTruyen.ChapterNavButton` (không viết hoa, 1 dòng).
2. Nếu app bị hệ thống tắt khi đang ở màn đọc, truyện không vào mục "Đang đọc" (tiến độ chỉ được lưu ở `onPause`) → lưu tiến độ ngay khi mở màn đọc.
3. Snackbar "Hoàn tác" chỉ hiện 2,75 giây, hơi ngắn → tăng lên 5 giây.
4. Xoá 5 tài nguyên không dùng mà Lint báo.

## 4. Còn lại / rủi ro
1. **Báo cáo đang là Markdown**, cần chuyển sang Word theo mẫu của trường, điền thông tin nhóm, chèn ảnh và hình ERD.
2. **Chưa thử trên điện thoại thật** và trên Android 7–9 (minSdk 24). Mã không dùng API mới hơn mức cho phép (Lint không báo `NewApi`).
3. **Dữ liệu cục bộ**: đề không yêu cầu lấy truyện online nên app dùng dữ liệu nhúng. Nếu giảng viên muốn có nguồn online, hướng mở rộng là Retrofit/Firebase.
4. `local.properties` trỏ tới `D:\Android\Sdk` trên máy này; máy khác Android Studio sẽ tự tạo lại file này.

## 5. Kết luận
Cả 4 yêu cầu chức năng của Đề 07 đều đã được cài đặt, **build thành công và chạy đúng trên máy ảo**, kèm các tính năng thêm: tìm kiếm không dấu, Xem thêm, Đọc tiếp đúng vị trí, cài đặt đọc, mục Đang đọc, chia sẻ, hoàn tác xoá. Tài liệu đã đủ các mục báo cáo mà đề yêu cầu, có ảnh chụp thật. Việc còn lại trước khi nộp: **chuyển báo cáo sang Word và điền thông tin nhóm.**
