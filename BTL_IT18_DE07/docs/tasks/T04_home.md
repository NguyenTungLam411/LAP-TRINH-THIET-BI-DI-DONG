# T4 — Màn hình chính và tab Kho sách

## Đã làm
| File | Nội dung |
|------|----------|
| `widget/CoverView.java` | View tự vẽ bìa truyện: gradient 2 màu của truyện, gáy sách, 2 đường kẻ, tên truyện (StaticLayout, tối đa 4 dòng, căn giữa), tác giả; luôn giữ tỉ lệ 2:3 |
| `ui/common/StoryCardAdapter.java` | Adapter thẻ truyện dùng chung; chế độ `grid=false` (thẻ rộng 112dp cho danh sách ngang) hoặc `grid=true` (lấp ô lưới); hỗ trợ nhấn và nhấn giữ |
| `ui/common/Nav.java` | Hàm mở màn: chi tiết, đọc, danh sách theo chế độ / thể loại, tìm kiếm |
| `ui/common/GridUtil.java` | Số cột lưới theo bề rộng màn hình (tối thiểu 3) |
| `ui/MainActivity.java` + `activity_main.xml` | Toolbar xanh có icon tìm kiếm, `FrameLayout` chứa fragment, `BottomNavigationView` 3 tab. Fragment được add một lần rồi show/hide (giữ vị trí cuộn), lưu tab đang chọn khi xoay màn hình |
| `ui/home/HomeViewModel.java` | LiveData cho 3 nhóm: mới nhất (10), đọc nhiều (10), nổi bật (tất cả) |
| `ui/home/HomeFragment.java` + `fragment_home.xml`, `item_section.xml` | 3 khối "tiêu đề + Xem thêm…": 2 khối cuộn ngang, khối Nổi bật dạng lưới, giống hình mẫu trong đề |

## Hành vi
- Nhấn thẻ truyện → `StoryDetailActivity`.
- Nhấn "Xem thêm…" → `StoryListActivity` với `MODE_NEWEST / MODE_POPULAR / MODE_FEATURED`.
- `onResume` tải lại dữ liệu để mục "Đọc nhiều" phản ánh lượt đọc mới.

## Đáp ứng
Một phần R1 (danh sách truyện), bám bố cục màn "Kho sách" trong đề.

## Ghi chú khi viết code
`setSelectedItemId` của BottomNavigationView có thể gọi listener, nên `showTab` dùng `commitNow()` và kiểm tra fragment theo tag; gọi lặp không thêm fragment trùng.
