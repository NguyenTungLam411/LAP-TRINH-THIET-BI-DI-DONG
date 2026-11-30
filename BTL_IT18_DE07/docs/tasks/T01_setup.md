# T1 — Khởi tạo project

## Đã làm
- Tạo project Android Studio `DocTruyen/` dùng Gradle 8.7, Android Gradle Plugin 8.5.2, Java 17.
- `compileSdk`/`targetSdk` 34, `minSdk` 24, `applicationId` = `com.hou.doctruyen`.
- Khai báo thư viện: AppCompat, Material Components, RecyclerView, ConstraintLayout, Fragment, Lifecycle (ViewModel, LiveData).
- Theme `Theme.DocTruyen` (Material Components, màu xanh lá `#2E8B57` như hình mẫu), style Toolbar.
- `strings.xml` tiếng Việt cho toàn bộ giao diện; `colors.xml` gồm cả 3 bộ màu nền trang đọc (sáng, giấy cũ, tối).
- Icon vector (Material Icons): kho sách, tủ sách, danh mục, tìm kiếm, tim, chia sẻ, cỡ chữ, mục lục, mũi tên; icon ứng dụng hình quyển sách mở.
- `AndroidManifest.xml` khai báo 5 Activity: `MainActivity` (launcher), `StoryListActivity`, `SearchActivity`, `StoryDetailActivity`, `ReaderActivity`.
- `App.java` (Application) khởi tạo `StoryRepository`.

## File tạo mới
```
DocTruyen/settings.gradle, build.gradle, gradle.properties, .gitignore
DocTruyen/gradle/wrapper/gradle-wrapper.properties
DocTruyen/app/build.gradle, proguard-rules.pro
app/src/main/AndroidManifest.xml
app/src/main/java/com/hou/doctruyen/App.java
app/src/main/res/values/{colors,strings,themes,dimens}.xml
app/src/main/res/color/bottom_nav_item.xml
app/src/main/res/drawable/ic_*.xml, bg_section_chip.xml
```

## Lưu ý
Đã sinh `gradlew`, `gradlew.bat` và `gradle-wrapper.jar` (Gradle 8.7), có thể build bằng dòng lệnh.
