# T3 — Nội dung truyện mẫu

## Đã làm
- `DocTruyen/tools/stories_source.js`: nguồn nội dung, dễ sửa (viết bằng template JS cho tiện xuống dòng).
- `DocTruyen/tools/build_stories.js`: kiểm tra dữ liệu (trùng id, sai thể loại, thiếu chương, sai mã màu) rồi sinh `app/src/main/assets/stories.json`.
- Kết quả: **6 thể loại, 16 truyện, 31 chương, khoảng 4.900 từ.**

| Thể loại | Truyện |
|----------|--------|
| Cổ tích Việt Nam | Tấm Cám (3 chương), Sọ Dừa, Cây tre trăm đốt, Thạch Sanh (3 chương) |
| Truyền thuyết | Sơn Tinh Thủy Tinh, Thánh Gióng, Sự tích Hồ Gươm |
| Ngụ ngôn | Ếch ngồi đáy giếng, Thầy bói xem voi, Rùa và Thỏ |
| Truyện cười | Lợn cưới áo mới, Tam đại con gà |
| Truyện ngắn | Chuyến xe buýt cuối ngày, Cây bàng sân trường (nhóm sáng tác) |
| Khoa học viễn tưởng | Trạm gác trên Sao Hỏa (3 chương), Người máy biết khóc (nhóm sáng tác) |

Truyện dân gian được kể lại bằng lời văn của nhóm; truyện ngắn và viễn tưởng do nhóm tự viết, nên không vướng bản quyền.

## Định dạng `stories.json`
```json
{
  "categories": [{ "id": 1, "name": "Cổ tích Việt Nam", "color": "#2E8B57", "description": "..." }],
  "stories": [{
    "id": 1, "categoryId": 1, "title": "Tấm Cám", "author": "Dân gian Việt Nam",
    "coverStart": "#F6D365", "coverEnd": "#FDA085",
    "views": 15420, "rating": 4.9, "featured": true, "daysAgo": 30,
    "summary": "...",
    "chapters": [{ "title": "Chương 1: ...", "content": "đoạn 1\n\nđoạn 2" }]
  }]
}
```
`daysAgo` được đổi thành `created_at = now - daysAgo` khi nạp, để mục "Truyện mới nhất" có thứ tự rõ ràng.

## Kiểm tra
Đã dựng lại đúng schema của `AppDatabase` trên SQLite (Node `node:sqlite`), nạp `stories.json` và chạy các câu SQL của `StoryRepository`:

```
newest   Chuyến xe buýt cuối ngày | Rùa và Thỏ | Sự tích Hồ Gươm | Trạm gác trên Sao Hỏa | Cây bàng sân trường
popular  Tấm Cám | Thạch Sanh | Thánh Gióng | Sơn Tinh, Thủy Tinh | Sọ Dừa
featured Tấm Cám | Thạch Sanh | Sơn Tinh, Thủy Tinh | Trạm gác trên Sao Hỏa | Cây tre trăm đốt | Rùa và Thỏ
cat1     Cây tre trăm đốt | Sọ Dừa | Thạch Sanh | Tấm Cám
search("tấm cám") -> Tấm Cám        search("NHÓM") -> 4 truyện của nhóm
favs / reading / số truyện theo thể loại: đúng
```
Lần test này phát hiện mệnh đề `ESCAPE '\'` bị lỗi, đã đổi sang `ESCAPE '!'` trong `StoryRepository.search()`.

Thêm/sửa truyện: sửa `stories_source.js` → `node tools/build_stories.js` → gỡ app (hoặc xoá dữ liệu) để CSDL nạp lại.
