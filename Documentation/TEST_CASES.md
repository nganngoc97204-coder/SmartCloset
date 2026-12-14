# KỊCH BẢN KIỂM THỬ ỨNG DỤNG

| Mã | Chức năng | Thao tác | Kết quả mong đợi |
|---|---|---|---|
| KT01 | Đăng ký | Nhập dữ liệu hợp lệ | Tạo tài khoản và mở trang chủ. |
| KT02 | Đăng ký | Bỏ trống họ tên | Hiện thông báo yêu cầu nhập họ tên. |
| KT03 | Đăng ký | Nhập email sai định dạng | Báo lỗi email. |
| KT04 | Đăng ký | Mật khẩu ngắn hơn 8 ký tự | Báo lỗi mật khẩu. |
| KT05 | Đăng ký | Email đã tồn tại | Không tạo tài khoản trùng. |
| KT06 | Đăng nhập | Nhập đúng thông tin | Mở trang chủ. |
| KT07 | Đăng nhập | Nhập sai mật khẩu | Hiện thông báo lỗi. |
| KT08 | Tủ đồ | Mở danh sách | Hiển thị món đồ của tài khoản. |
| KT09 | Tìm kiếm | Nhập tên món đồ | Danh sách được lọc phù hợp. |
| KT10 | Lọc | Chọn danh mục Áo | Chỉ hiển thị áo. |
| KT11 | Thêm món đồ | Nhập đủ thông tin và lưu | Món đồ xuất hiện trong tủ. |
| KT12 | Chỉnh sửa | Thay đổi thông tin món đồ | Dữ liệu được cập nhật. |
| KT13 | Xóa | Xác nhận xóa món đồ | Món đồ bị xóa. |
| KT14 | Ảnh | Chọn ảnh từ thư viện | Ảnh được gắn với món đồ. |
| KT15 | Yêu thích | Đánh dấu yêu thích | Trạng thái được lưu. |
| KT16 | Giặt là | Đánh dấu đang giặt | Món đồ không xuất hiện trong gợi ý phối. |
| KT17 | Tạo bộ phối | Chọn ít nhất hai món và lưu | Bộ phối được lưu. |
| KT18 | Lịch mặc | Chọn ngày và bộ phối | Kế hoạch được lưu. |
| KT19 | Lịch sử | Ghi nhận đã mặc | Số lần mặc và lịch sử được cập nhật. |
| KT20 | Trợ lý phong cách | Nhập câu hỏi phối đồ | Hiển thị gợi ý theo quy tắc cục bộ. |
| KT21 | Du lịch | Nhập điểm đến | Hiển thị gợi ý trang phục tham khảo. |
| KT22 | Đăng xuất | Chọn đăng xuất | Trở về màn hình đăng nhập. |
| KT23 | Trạng thái giặt | Lần lượt chọn bốn trạng thái và lưu | Hiển thị trạng thái đã chọn; đồ chưa sạch không được gợi ý. |
| KT24 | Hồi quy | Sửa tên món đang phơi | Giữ nguyên trạng thái đang phơi. |
| KT25 | Cảnh báo lịch | Chọn ngày đã có lịch hoặc bộ phối có đồ đang giặt | Hiện cảnh báo. |
| KT26 | Mất mạng | Tắt mạng rồi lập kế hoạch du lịch | Gợi ý trung tính và thông báo không lấy được thời tiết. |
| KT27 | Hành lý | Đánh dấu món, mở lại và tạo kế hoạch cùng điểm đến/số ngày | Khôi phục dấu tích. |
| KT28 | Thống kê | Ghi nhận cùng bộ phối hai lần | Tần suất món đồ tăng tương ứng. |
| KT29 | Lưu trữ | Khởi động lại ứng dụng | Dữ liệu đã lưu vẫn tồn tại. |
| KT30 | Đặt lại mật khẩu | Nhập email tồn tại và mật khẩu mới hợp lệ | Cập nhật cục bộ; không xác minh danh tính (hạn chế). |
| KT31 | Cách ly tài khoản | Đăng nhập tài khoản khác | Không hiển thị tủ đồ của tài khoản trước. |
| KT32 | Du lịch | Nhập số ngày ngoài 1–14 | Báo dữ liệu không hợp lệ. |

Các dòng trên là kịch bản và kết quả mong đợi, không mặc định đã PASS. Xem [báo cáo tích hợp](Testing/Integration/KetQuaKiemThuTichHop.md) để biết kết quả nhóm ghi nhận.
