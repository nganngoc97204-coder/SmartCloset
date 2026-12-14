# HƯỚNG DẪN CÀI ĐẶT VÀ SỬ DỤNG
# SMART CLOSET V5 PREMIUM

## 1. Giới thiệu

Smart Closet V5 Premium là ứng dụng Android hỗ trợ quản lý
tủ quần áo, phối đồ, lập lịch mặc, chăm sóc trang phục,
thống kê sử dụng và chuẩn bị hành lý du lịch.

## 2. Thông tin dự án

- Học phần: Lập trình trên điện thoại di động.
- Nhóm: 05.
- Giảng viên: ThS. Đỗ Phú Huy.
- Thành viên:
  - Nguyễn Vũ Hoàng Ngân.
  - Lê Thị Minh Thảo.
  - Huỳnh Ngọc Huy.

## 3. Yêu cầu hệ thống

### Đối với người sử dụng

- Thiết bị Android 7.0 (API 24) trở lên.
- Có đủ dung lượng để cài đặt ứng dụng.
- Kết nối Internet khi sử dụng thông tin thời tiết.

### Đối với người phát triển

- Android Studio tương thích với AGP 9.3.0.
- Android SDK 37.
- Gradle Wrapper 9.6.0.
- JDK tương thích với cấu hình Gradle của dự án.
- Git nếu tải mã nguồn bằng lệnh clone.

## 4. Cài đặt bằng APK

1. Nhận file app-debug.apk từ nhóm phát triển.
2. Sao chép file APK vào thiết bị Android.
3. Mở file APK.
4. Cho phép cài đặt từ nguồn tương ứng nếu được yêu cầu.
5. Chọn Cài đặt.
6. Mở ứng dụng Smart Closet.

APK được cung cấp là bản debug phục vụ học tập và kiểm thử,
không phải bản release chính thức trên Google Play.

## 5. Chạy ứng dụng từ mã nguồn

### 5.1. Tải mã nguồn

Repository:

https://github.com/nganngoc97204-coder/SmartCloset

Lệnh tải:

    git clone https://github.com/nganngoc97204-coder/SmartCloset.git

Hoặc giải nén file mã nguồn do nhóm cung cấp.

### 5.2. Mở dự án

1. Khởi động Android Studio.
2. Chọn Open.
3. Chọn thư mục gốc chứa settings.gradle.kts.
4. Chờ Gradle Sync hoàn tất.
5. Cài đặt SDK hoặc công cụ còn thiếu nếu được yêu cầu.

### 5.3. Chạy ứng dụng

1. Mở Device Manager.
2. Tạo thiết bị Android ảo có API từ 24 trở lên
   hoặc kết nối điện thoại Android thật.
3. Chọn cấu hình chạy app.
4. Nhấn Run.
5. Chờ ứng dụng được cài đặt và khởi động.

## 6. Biên dịch và đóng gói

Mở Terminal tại thư mục gốc dự án.

Kiểm tra môi trường Gradle:

    .\gradlew.bat --version

Dọn dẹp và tạo APK:

    .\gradlew.bat clean assembleDebug

Tạo Android App Bundle:

    .\gradlew.bat bundleDebug

Kiểm tra mã nguồn bằng Android Lint:

    .\gradlew.bat lintDebug

Vị trí APK:

    app/build/outputs/apk/debug/app-debug.apk

Vị trí AAB:

    app/build/outputs/bundle/debug/app-debug.aab

AAB không phải tệp cài đặt trực tiếp trên điện thoại.

## 7. Cơ sở dữ liệu

Ứng dụng sử dụng Room Database và SQLite để lưu dữ liệu
cục bộ trên thiết bị Android.

Cơ sở dữ liệu được ứng dụng khởi tạo khi cần sử dụng.

Không cần cài đặt SQL Server để chạy ứng dụng.

Hai script minh họa cơ sở dữ liệu:

- Database/SmartCloset_Room_SQLite.sql
- Database/SmartCloset_SQLServer.sql

Hướng dẫn chi tiết:

- Documentation/SQL_GUIDE.md
- Documentation/ERD_DATA_DICTIONARY.md

## 8. Hướng dẫn sử dụng

### 8.1. Tài khoản

Đăng ký tài khoản mới, đăng nhập và truy cập trang chủ.

### 8.2. Quản lý tủ đồ

Thêm trang phục, chọn ảnh, nhập thông tin, tìm kiếm,
lọc danh mục, chỉnh sửa hoặc xóa món đồ.

### 8.3. Quản lý bộ phối

Chọn các món đồ phù hợp, đặt tên bộ phối và lưu lại.

### 8.4. Lịch mặc

Chọn ngày và bộ phối dự kiến sử dụng.
Theo dõi cảnh báo khi có xung đột lịch mặc hoặc
trang phục chưa sạch.

### 8.5. Chăm sóc quần áo

Quản lý bốn trạng thái:

- Đã sạch.
- Chờ giặt.
- Đang giặt.
- Đang phơi.

### 8.6. Nhật ký và thống kê

Ghi nhận bộ phối đã mặc và theo dõi tần suất sử dụng
trang phục.

### 8.7. Trợ lý phong cách

Nhập câu hỏi để nhận gợi ý phối đồ theo quy tắc.
Đây không phải hệ thống AI tạo sinh.

### 8.8. Phối đồ du lịch

Nhập điểm đến và số ngày từ 1 đến 14.
Ứng dụng hỗ trợ gợi ý trang phục và checklist hành lý.

Open-Meteo cung cấp thông tin nhiệt độ hiện tại,
không phải dự báo riêng cho từng ngày du lịch.

Khi mất mạng, ứng dụng sử dụng gợi ý trung tính.

### 8.9. Thanh lọc tủ đồ

Xem xét những trang phục ít được sử dụng để sắp xếp
và quản lý tủ đồ hiệu quả hơn.

### 8.10. Cài đặt và đăng xuất

Truy cập khu vực tài khoản để sử dụng các tiện ích
và đăng xuất khi cần thiết.

## 9. Xử lý lỗi thường gặp

### Gradle Sync thất bại

Kiểm tra kết nối Internet, Android SDK, JDK và
cấu hình Gradle của dự án.

### Không tìm thấy thiết bị chạy

Khởi động Emulator hoặc bật USB Debugging trên
điện thoại Android thật.

### Không cài đặt được APK

Kiểm tra phiên bản Android, dung lượng lưu trữ,
quyền cài đặt và chữ ký của ứng dụng đã cài trước đó.

Không gỡ ứng dụng hoặc xóa dữ liệu nếu chưa sao lưu
những thông tin cần giữ lại.

### Không lấy được thời tiết

Kiểm tra Internet và tên điểm đến.
Ứng dụng vẫn hỗ trợ gợi ý trung tính khi mất mạng.

## 10. Giới hạn hiện tại

- Dữ liệu được lưu cục bộ.
- Chưa hỗ trợ đồng bộ nhiều thiết bị.
- Đặt lại mật khẩu chưa xác minh danh tính qua email.
- Trợ lý phong cách hoạt động theo quy tắc.
- Thời tiết sử dụng nhiệt độ hiện tại.
- Chưa xác nhận toàn bộ kịch bản kiểm thử.

## 11. Tài liệu liên quan

- README.md
- Documentation/USE_CASE_SPEC.md
- Documentation/ERD_DATA_DICTIONARY.md
- Documentation/SQL_GUIDE.md
- Documentation/TEST_CASES.md
- Documentation/Testing/Integration/
- DrawIO/
- Database/

---
Smart Closet V5 Premium
Nhóm 05 - Tháng 12 năm 2026.
