# T6 — Màn thông tin tóm tắt truyện (R2)

## Đã làm
| File | Nội dung |
|------|----------|
| `ui/detail/StoryDetailActivity` + `activity_story_detail.xml` | Bố cục như hình mẫu "Giỏ sách" trong đề: bìa bên trái; tên, tác giả, thể loại, "N chương · lượt đọc", "trạng thái · ★ điểm" bên phải; nút xanh **ĐỌC**; tiêu đề **Giới thiệu**; **Danh sách chương**; **Truyện liên quan** (cuộn ngang) |
| `menu_detail.xml` | Icon **chia sẻ** và **trái tim** trên Toolbar (giống hình mẫu) |
| `ui/detail/DetailViewModel` | LiveData: story, chapters (chỉ tiêu đề), related, favorite, progress |
| `ui/detail/ChapterAdapter` + `item_chapter.xml` | Dòng chương; chương đang đọc in đậm màu xanh kèm nhãn "Đang đọc" |

## Hành vi
- Chưa đọc: nút **ĐỌC** mở chương 1.
- Đã đọc: nút đổi thành **ĐỌC TIẾP · Chương k** (mở đúng chương và vị trí cuộn đã lưu), hiện thêm nút **Đọc từ đầu**.
- Nhấn một chương trong danh sách → đọc chương đó từ đầu.
- Nhấn ♥: thêm/bỏ truyện khỏi **Tủ sách** (bảng `favorites`), đổi icon tim đặc/rỗng, báo Toast.
- Nhấn chia sẻ: `Intent.ACTION_SEND` gửi tên, tác giả, tóm tắt sang Zalo, Messenger, Gmail…
- `onResume` tải lại lượt đọc, tiến độ, trạng thái yêu thích khi quay về từ màn đọc.
- Truyện không tồn tại (id sai) → Toast và đóng màn.

## Đáp ứng
**R2 đầy đủ**: giao diện thông tin tóm tắt của một truyện.
