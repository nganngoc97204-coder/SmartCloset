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

## Kiểm thử và lưu ý

- SQL Server: script tạo bảng không có điều kiện IF NOT EXISTS; chỉ chạy toàn bộ trên cơ sở dữ liệu mới. Nếu đã có `TuDoThongMinh`, không xóa dữ liệu đang sử dụng; đổi cả tên trong CREATE DATABASE và USE sang tên kiểm thử mới trong bản sao script.
- SQLite: mở cơ sở dữ liệu trống, chạy script, kiểm tra `PRAGMA integrity_check;` và `PRAGMA foreign_key_check;`.
- Kết quả nhóm ghi nhận: SQLite 8/8, SQL Server 8/8 ca trạng thái giặt; tổng 16/16. Đây không phải số ca kiểm thử toàn ứng dụng.
- SQL Server dùng NO ACTION cho ba khóa ngoại: ChiTietBoPhoi → MonDo, LichMac → NguoiDung, LichSuMac → NguoiDung.
- Dữ liệu mẫu SQL không tự xuất hiện trong ứng dụng Android. Đăng ký tài khoản trực tiếp trong ứng dụng để trải nghiệm.

Xem [từ điển dữ liệu](ERD_DATA_DICTIONARY.md) và [kết quả kiểm thử](Testing/Integration/KetQuaKiemThuTichHop.md).
