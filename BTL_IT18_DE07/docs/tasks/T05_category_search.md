# T5 — Danh mục, danh sách theo thể loại, tìm kiếm

## Đã làm
| File | Nội dung |
|------|----------|
| `ui/category/CategoryFragment` + `CategoryViewModel` + `CategoryAdapter`, `fragment_category.xml`, `item_category.xml` | Tab **Danh mục**: thẻ mỗi thể loại gồm ô màu có chữ cái đầu, tên, mô tả và chip "N truyện" |
| `ui/list/StoryListActivity` + `StoryListViewModel`, `activity_story_list.xml` | Danh sách truyện dạng dòng; 4 chế độ: `MODE_CATEGORY` (theo thể loại, có mô tả thể loại ở đầu, tiêu đề phụ "N truyện"), `MODE_NEWEST`, `MODE_POPULAR`, `MODE_FEATURED` (cho nút "Xem thêm…") |
| `ui/common/StoryRowAdapter`, `item_story_row.xml` | Dòng truyện: bìa nhỏ, tên, tác giả, "thể loại · số chương · lượt đọc", tóm tắt 3 dòng |
| `ui/search/SearchActivity` (kèm `SearchViewModel`), `activity_search.xml` | Ô nhập trên Toolbar; tìm khi gõ (trễ 250ms) hoặc khi nhấn phím Tìm; không phân biệt hoa thường/dấu; bỏ qua kết quả cũ nếu người dùng đã gõ tiếp; hiện "Không tìm thấy" khi rỗng |

## Luồng R1 — Hiển thị danh sách truyện theo thể loại
```
Tab Danh mục → chọn "Cổ tích Việt Nam"
  → StoryListActivity(MODE_CATEGORY, categoryId=1)
  → StoryListViewModel.load() → repo.getCategory(1) + repo.getStoriesByCategory(1)
  → 4 truyện: Cây tre trăm đốt, Sọ Dừa, Thạch Sanh, Tấm Cám
```

## Đáp ứng
- **R1 đầy đủ**: danh sách thể loại + danh sách truyện của từng thể loại.
- Thêm: tìm kiếm (icon kính lúp trong hình mẫu), "Xem thêm".
