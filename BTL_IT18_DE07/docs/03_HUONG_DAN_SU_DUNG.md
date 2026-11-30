# 03 — Hướng dẫn sử dụng ứng dụng "Đọc Truyện"

## 1. Cài đặt và chạy
1. Cài **Android Studio** (bản Koala 2024.1 trở lên), có Android SDK 34.
2. **File → Open** → chọn thư mục `DocTruyen`. Android Studio tự tải Gradle 8.7 và các thư viện (cần mạng ở lần đầu).
3. Tạo máy ảo (Device Manager → Pixel, Android 10 trở lên) hoặc cắm điện thoại đã bật USB debugging.
4. Nhấn **Run ▶**. Lần mở đầu tiên, ứng dụng nạp 16 truyện mẫu vào CSDL (dưới 1 giây).

Ứng dụng chạy hoàn toàn offline, không cần quyền đặc biệt.

## 2. Màn hình chính
Thanh dưới có 3 tab: **Kho sách**, **Tủ sách**, **Danh mục**. Icon 🔍 ở góc phải trên để tìm kiếm.

### 2.1 Kho sách
- **Truyện mới nhất**, **Truyện đọc nhiều**: vuốt ngang để xem thêm truyện.
- **Truyện nổi bật**: hiển thị dạng lưới.
- Nhấn **Xem thêm …** bên phải tiêu đề để mở danh sách đầy đủ (có tác giả, số chương, lượt đọc, tóm tắt).
- Nhấn vào bìa một truyện để xem **Thông tin truyện**.

### 2.2 Danh mục (xem truyện theo thể loại)
1. Chọn tab **Danh mục**: danh sách 6 thể loại, mỗi thể loại ghi số truyện.
2. Nhấn một thể loại (ví dụ *Cổ tích Việt Nam*) → danh sách truyện của thể loại đó, phía trên có mô tả thể loại.
3. Nhấn một truyện để xem thông tin.

### 2.3 Tìm kiếm
1. Nhấn 🔍 trên thanh tiêu đề.
2. Gõ tên truyện hoặc tác giả. Có thể gõ **không dấu** (ví dụ `tam cam`, `son tinh`). Kết quả hiện ngay khi gõ.
3. Nhấn ← để quay lại.

## 3. Thông tin truyện
- Hiển thị bìa, tên, tác giả, thể loại, số chương, lượt đọc, trạng thái, điểm đánh giá, phần **Giới thiệu**, **Danh sách chương**, **Truyện liên quan**.
- **ĐỌC**: đọc từ chương 1.
- Nếu đã đọc dở, nút đổi thành **ĐỌC TIẾP · Chương k**: mở đúng chỗ đang đọc. Nút **Đọc từ đầu** để đọc lại.
- Nhấn một chương trong **Danh sách chương** để đọc chương đó. Chương đang đọc có nhãn *Đang đọc*.
- Icon **♡** trên thanh tiêu đề: thêm truyện vào **Tủ sách** (icon thành ♥). Nhấn lần nữa để bỏ.
- Icon **chia sẻ**: gửi tên và tóm tắt truyện qua Zalo, Messenger, Gmail, SMS…

## 4. Đọc truyện
- Vuốt lên/xuống để đọc.
- Thanh dưới: **Chương trước**, **Chương x/y** (nhấn để mở **Mục lục**), **Chương sau**.
- Nhấn **Aa** trên thanh tiêu đề để mở **Cài đặt đọc**:
  - kéo thanh trượt để chỉnh **cỡ chữ** (14–30);
  - chọn **màu nền**: Sáng, Giấy cũ, Tối (đọc ban đêm).
  Cài đặt được ghi nhớ cho các lần đọc sau.
- Khi thoát màn đọc, ứng dụng **tự lưu** chương và vị trí đang đọc.

## 5. Tủ sách
- Mặc định hiển thị **Truyện yêu thích** (các truyện đã nhấn ♥).
- Chọn bộ lọc phía trên bên phải để chuyển sang **Đang đọc** (truyện đã mở đọc, gần nhất trước).
- Nhấn vào truyện để mở thông tin và đọc tiếp.
- **Nhấn giữ** một truyện → **Xoá** để xoá khỏi danh sách. Nếu lỡ tay, nhấn **Hoàn tác** trên thanh thông báo phía dưới.

## 6. Câu hỏi thường gặp
| Tình huống | Cách xử lý |
|------------|-----------|
| Muốn đưa ứng dụng về trạng thái ban đầu | Cài đặt hệ thống → Ứng dụng → Đọc Truyện → Bộ nhớ → Xoá dữ liệu |
| Thêm truyện mới (cho người phát triển) | Sửa `DocTruyen/tools/stories_source.js` → chạy `node tools/build_stories.js` → xoá dữ liệu app rồi chạy lại |
| Chữ quá nhỏ/lớn | Màn đọc → **Aa** → kéo thanh cỡ chữ |
