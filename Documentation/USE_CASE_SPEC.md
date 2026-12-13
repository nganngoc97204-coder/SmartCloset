# ĐẶC TẢ CA SỬ DỤNG – ỨNG DỤNG TỦ ĐỒ THÔNG MINH

## 1. Mục tiêu hệ thống
Ứng dụng hỗ trợ người dùng lưu trữ, phân loại và quản lý quần áo cá nhân; tìm kiếm món đồ; tạo bộ phối trang phục; lập lịch mặc; theo dõi lịch sử mặc và nhận gợi ý phong cách cơ bản.

## 2. Tác nhân
| Tác nhân | Vai trò |
|---|---|
| Khách | Đăng ký, đăng nhập hoặc đặt lại mật khẩu. |
| Người dùng đã đăng nhập | Quản lý tủ đồ, bộ phối, lịch mặc, lịch sử mặc và tiện ích. |
| Thư viện ảnh trên thiết bị | Cung cấp ảnh để gắn vào món đồ. |

## 3. Danh sách ca sử dụng
| Mã | Tên ca sử dụng | Tác nhân | Mô tả |
|---|---|---|---|
| UC01 | Đăng ký tài khoản | Khách | Tạo tài khoản bằng họ tên, email và mật khẩu. |
| UC02 | Đăng nhập | Khách | Xác thực thông tin tài khoản. |
| UC03 | Đặt lại mật khẩu | Khách | Cập nhật mật khẩu trên thiết bị trong bản minh họa. |
| UC04 | Xem trang chủ | Người dùng | Xem tổng quan số món đồ và bộ phối. |
| UC05 | Quản lý tủ quần áo | Người dùng | Xem và quản lý danh sách món đồ. |
| UC06 | Tìm kiếm và lọc món đồ | Người dùng | Tìm theo tên, màu sắc và danh mục. |
| UC07 | Thêm, sửa, xóa món đồ | Người dùng | Quản lý thông tin và ảnh món đồ. |
| UC08 | Chọn ảnh trang phục | Người dùng, thư viện ảnh | Chọn ảnh từ thiết bị. |
| UC09 | Đánh dấu yêu thích và tình trạng giặt | Người dùng | Cập nhật trạng thái món đồ. |
| UC10 | Tạo và quản lý bộ phối | Người dùng | Chọn món đồ và lưu thành bộ phối. |
| UC11 | Lập lịch mặc | Người dùng | Gán bộ phối vào ngày dự kiến. |
| UC12 | Xem lịch sử mặc | Người dùng | Xem các bộ phối đã mặc và số lần mặc. |
| UC13 | Nhận gợi ý phong cách | Người dùng | Nhận gợi ý theo dữ liệu tủ đồ bằng quy tắc cục bộ. |
| UC14 | Nhận gợi ý trang phục du lịch | Người dùng | Nhận gợi ý theo điểm đến và trang phục hiện có. |
| UC15 | Đăng xuất | Người dùng | Kết thúc phiên đăng nhập. |

## 4. Luồng nghiệp vụ chính
### Đăng ký và đăng nhập
Người dùng nhập họ tên, email, mật khẩu và xác nhận mật khẩu. Hệ thống kiểm tra dữ liệu, định dạng email, độ dài mật khẩu và email trùng; sau đó lưu mật khẩu đã mã hóa. Khi đăng nhập, hệ thống đối chiếu email và mật khẩu, tạo phiên và mở trang chủ.

### Quản lý tủ đồ
Người dùng xem danh sách, tìm kiếm hoặc lọc theo danh mục; có thể thêm, chỉnh sửa, xóa món đồ, chọn ảnh, đánh dấu yêu thích và cập nhật tình trạng giặt.

### Tạo bộ phối và lập lịch
Người dùng chọn tối thiểu hai món đồ đang sẵn sàng, đặt tên bộ phối và lưu. Sau đó có thể chọn ngày dự kiến mặc và ghi chú.

### Lịch sử mặc
Khi ghi nhận đã mặc, hệ thống tăng số lần mặc, cập nhật lần mặc gần nhất và tạo bản ghi lịch sử.

### Gợi ý phong cách và du lịch
Ứng dụng phân tích dữ liệu tủ đồ bằng các quy tắc có sẵn. Đây là gợi ý cục bộ, chưa kết nối mô hình trí tuệ nhân tạo hoặc dịch vụ dự báo thời tiết trực tiếp.
