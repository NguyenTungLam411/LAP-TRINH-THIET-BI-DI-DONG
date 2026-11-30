# T8 — Tủ sách (R4)

## Đã làm
| File | Nội dung |
|------|----------|
| `ui/bookshelf/BookshelfFragment` + `fragment_bookshelf.xml` | Thanh trên: số truyện + Spinner bộ lọc (giống "Tủ sách của bạn ▾" trong hình mẫu); lưới thẻ truyện; thông báo khi trống |
| `ui/bookshelf/BookshelfViewModel` | `FILTER_FAVORITES` (bảng `favorites`, mới thêm trước) / `FILTER_READING` (bảng `reading_progress`, đọc gần nhất trước); xoá và hoàn tác |

## Hành vi
- **Truyện yêu thích**: các truyện đã nhấn ♥ ở màn Thông tin truyện.
- **Đang đọc**: các truyện đã mở đọc, sắp theo lần đọc gần nhất.
- Nhấn thẻ → Thông tin truyện (từ đó Đọc tiếp).
- **Nhấn giữ** thẻ → hộp thoại xác nhận **Xoá khỏi tủ sách?** → xoá; Snackbar có nút **Hoàn tác** (khôi phục yêu thích, hoặc khôi phục đúng chương và vị trí đọc).
- Tự tải lại khi mở tab (`onHiddenChanged`) và khi quay lại app (`onResume`), nên thao tác ♥ ở màn chi tiết hiện ngay trong tủ.
- Dữ liệu lưu trong SQLite nên còn nguyên sau khi tắt app.

## Đáp ứng
**R4 đầy đủ**: giao diện tủ sách lưu trữ các truyện đã thích, có thêm mục "Đang đọc".
