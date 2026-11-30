# T7 — Màn đọc truyện (R3)

## Đã làm
| File | Nội dung |
|------|----------|
| `ui/reader/ReaderActivity` + `activity_reader.xml` | Toolbar (tên truyện + tên chương), nội dung chương trong `ScrollView` (giãn dòng 1.45, cho phép bôi chọn chữ), thanh dưới: **◀ Chương trước · Chương x/y · Chương sau ▶** |
| `ui/reader/ReaderViewModel` | Giữ chương hiện tại, mục lục, vị trí cuộn cần khôi phục; tăng lượt đọc khi mở; lưu tiến độ |
| `dialog_reader_settings.xml`, `menu_reader.xml` | Nút **Aa** trên Toolbar mở hộp thoại: thanh trượt cỡ chữ 14–30sp, chọn nền **Sáng / Giấy cũ / Tối** |
| `data/ReaderSettings` (T2) | Lưu cỡ chữ và nền vào SharedPreferences |

## Hành vi
- Mở từ nút **ĐỌC** → chương 1, đầu trang. Từ **ĐỌC TIẾP** → đúng chương và **đúng vị trí cuộn** đã lưu (`scroll_percent`).
- **Chương trước / Chương sau**: nút tự mờ ở chương đầu/cuối; khi chuyển chương, tiến độ được lưu ngay `(chương mới, 0%)`.
- Nhấn **Chương x/y** → hộp thoại **Mục lục**, chọn chương để nhảy tới.
- `onPause` (thoát, chuyển app, tắt màn hình) → lưu `(chương hiện tại, % đã cuộn)` vào bảng `reading_progress`. Nhờ đó truyện xuất hiện trong mục **Đang đọc** của Tủ sách.
- Đổi cỡ chữ: giữ nguyên vị trí tương đối đang đọc. Đổi nền: áp dụng ngay cho nền, chữ, thanh dưới.
- Mỗi lần mở màn đọc tăng `view_count` 1 lần, nên thứ tự "Truyện đọc nhiều" thay đổi theo thực tế.
- Manifest khai báo `configChanges` cho màn đọc để xoay màn hình không tải lại chương.

## Ghi chú kỹ thuật
- Vị trí cuộn lưu theo **tỉ lệ** (0..1) thay vì pixel, nên vẫn đúng khi đổi cỡ chữ hoặc xoay ngang.
- Khôi phục cuộn bằng `tvContent.post(...)` để chạy sau khi TextView đã đo xong chiều cao.

## Đáp ứng
**R3 đầy đủ**: giao diện đọc truyện, kèm các tiện ích đọc cơ bản.
