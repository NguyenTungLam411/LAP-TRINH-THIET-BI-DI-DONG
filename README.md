# BTL Lập trình trên thiết bị di động — Đề 07: Ứng dụng đọc truyện Android

| Thư mục / file | Nội dung |
|----------------|----------|
| `DocTruyen/` | Project Android Studio (Java, SQLite, Material) |
| `docs/01_ARCHITECTURE.md` | Phân tích yêu cầu, kiến trúc, CSDL, sơ đồ chức năng |
| `docs/02_PLAN.md` | Kế hoạch 10 task |
| `docs/tasks/T01..T08_*.md` | Tài liệu từng task |
| `docs/03_HUONG_DAN_SU_DUNG.md` | Hướng dẫn sử dụng |
| `docs/04_BAO_CAO.md` | Bản nháp báo cáo theo cấu trúc đề yêu cầu |
| `docs/05_DANH_GIA.md` | Đánh giá mức độ đáp ứng đề bài |


README – MOBILE APPLICATION SETUP GUIDE


# BƯỚC 1: TẢI ANDROID STUDIO

Tải và cài đặt Android Studio từ trang chính thức:

https://developer.android.com/studio?hl=vi

Để biết hướng dẫn chi tiết, vui lòng tải tài liệu MOBILE RUN GUIDE.

# BƯỚC 2: DOWNLOAD JAVA JDK 21

Tải Java JDK 21 (Eclipse Temurin):

https://adoptium.net/temurin/releases/?version=21

Chọn phiên bản JDK 21 phù hợp với hệ điều hành Windows.
Download file .msi.
Chạy file MSI và hoàn tất quá trình cài đặt.


# BƯỚC 3: CÀI ĐẶT ANDROID STUDIO


Mở thư mục Downloads.
Chạy file Android Studio vừa tải.
Làm theo hướng dẫn cài đặt.
Chọn cài đặt Android SDK và các thành phần cần thiết.


# BƯỚC 4: SIGN IN

Mở Android Studio và đăng nhập bằng Google Account nếu được yêu cầu.

Hoàn tất quá trình thiết lập ban đầu.


# BƯỚC 5: DOWNLOAD SOURCE CODE

Clone hoặc download toàn bộ source code từ GitHub:

https://github.com/NguyenTungLam411/LAP-TRINH-THIET-BI-DI-DONG

Giải nén project và xác định thư mục DocTruyen.


# BƯỚC 6: BUILD PROJECT BẰNG COMMAND PROMPT

Mở Command Prompt (CMD) và chạy lần lượt:

# 6.1. Di chuyển đến thư mục project:

cmd
cd /d D:\BTL_IT18_DE07\DocTruyen


# 6.2. Tạo file local.properties để khai báo Android SDK:

cmd
echo sdk.dir=C:\Users\lamnt\AppData\Local\Android\Sdk>local.properties


Lưu ý: Thay lamnt bằng tên tài khoản Windows tương ứng trên máy tính của bạn.

# 6.3. Build ứng dụng Android:

cmd
gradlew.bat assembleDebug


Chờ Gradle hoàn tất quá trình build.

Nếu build thành công, file APK thường được tạo tại:

text
app\build\outputs\apk\debug\app-debug.apk

# BƯỚC 7: RESTART COMPUTER

Khởi động lại máy tính để hoàn tất việc cập nhật môi trường và các thành phần vừa cài đặt.


# BƯỚC 8: REBUILD AND RUN APPLICATION
Mở Android Studio.
Chọn Open và mở project DocTruyen.
Chờ Gradle Sync hoàn tất.
Chọn thiết bị Android Emulator hoặc kết nối điện thoại Android.
Nhấn Run ▶ để chạy ứng dụng.

END OF SETUP GUIDE

Project: LAP-TRINH-THIET-BI-DI-DONG
Application: DocTruyen
