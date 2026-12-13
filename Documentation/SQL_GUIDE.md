# HƯỚNG DẪN CHẠY CƠ SỞ DỮ LIỆU

## SQL Server
1. Mở SQL Server Management Studio.
2. Kết nối máy chủ SQL Server.
3. Mở tệp `Database/SmartCloset_SQLServer.sql`.
4. Nhấn Thực thi (Execute).
5. Kiểm tra cơ sở dữ liệu `TuDoThongMinh` và sáu bảng tiếng Việt.

## SQLite
Mở tệp `Database/SmartCloset_Room_SQLite.sql` bằng DB Browser for SQLite hoặc công cụ SQLite tương thích, sau đó thực thi toàn bộ tập lệnh.

**Lưu ý:** Hai tập lệnh SQL là mô hình triển khai độc lập để thực hành và nộp bài. Ứng dụng Android lưu dữ liệu trực tiếp bằng Room/SQLite với tên bảng nội bộ được khai báo trong mã nguồn.
