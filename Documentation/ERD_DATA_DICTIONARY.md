# TỪ ĐIỂN DỮ LIỆU – TỦ ĐỒ THÔNG MINH

| Bảng | Ý nghĩa |
|---|---|
| NGUOI_DUNG | Lưu tài khoản và thông tin xác thực. |
| MON_DO | Lưu quần áo, giày dép, túi và phụ kiện của người dùng. |
| BO_PHOI | Lưu các bộ trang phục đã tạo. |
| CHI_TIET_BO_PHOI | Bảng trung gian liên kết bộ phối với các món đồ. |
| LICH_MAC | Lưu kế hoạch mặc theo ngày. |
| LICH_SU_MAC | Lưu những lần người dùng đã mặc bộ phối. |

## Quan hệ
- Một người dùng có nhiều món đồ và nhiều bộ phối.
- Một bộ phối gồm nhiều món đồ; một món đồ có thể xuất hiện trong nhiều bộ phối. Quan hệ nhiều-nhiều được triển khai qua CHI_TIET_BO_PHOI.
- Một người dùng có nhiều lịch mặc và nhiều bản ghi lịch sử mặc.
- Một bộ phối có thể được lên lịch nhiều lần và xuất hiện trong nhiều bản ghi lịch sử.

## Quy ước
Các tên bảng và cột tiếng Việt không dấu trong sơ đồ và hai tệp SQL là tên trình bày của mô hình quan hệ. Ứng dụng Android hiện vẫn dùng tên bảng/cột nội bộ tiếng Anh trong Room để giữ tương thích với mã nguồn Kotlin; cấu trúc và quan hệ dữ liệu tương ứng nhau.
