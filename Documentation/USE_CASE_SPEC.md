# ĐẶC TẢ CA SỬ DỤNG – SMART CLOSET V5 PREMIUM

## 1. Giới thiệu hệ thống

Smart Closet V5 Premium là ứng dụng quản lý tủ đồ thông minh trên nền tảng Android, hỗ trợ người dùng quản lý trang phục cá nhân, tạo bộ phối, lập lịch mặc, quản lý tình trạng giặt, chuẩn bị trang phục du lịch và theo dõi tần suất sử dụng quần áo.

Ứng dụng sử dụng Kotlin, XML, Room Database và SQLite. Dịch vụ Open-Meteo được sử dụng để truy xuất thông tin thời tiết.

## 2. Mục tiêu hệ thống

- Số hóa tủ quần áo cá nhân.

- Quản lý và phân loại trang phục.

- Hỗ trợ tìm kiếm và lựa chọn trang phục.

- Tạo và lưu trữ các bộ phối.

- Quản lý lịch mặc và tình trạng giặt.

- Hỗ trợ chuẩn bị trang phục khi đi du lịch.

- Theo dõi lịch sử và tần suất sử dụng.

- Hỗ trợ xây dựng phong cách cá nhân.

## 3. Tác nhân

| Mã | Tác nhân | Vai trò |
|---|---|---|
| ACT01 | Khách | Đăng ký, đăng nhập và đặt lại mật khẩu |
| ACT02 | Người dùng đã đăng nhập | Sử dụng các chức năng quản lý tủ đồ và tiện ích |
| ACT03 | Thư viện ảnh trên thiết bị | Cung cấp hình ảnh trang phục |
| ACT04 | Open-Meteo API | Cung cấp thông tin thời tiết |

## 4. Sơ đồ Use Case

![Use Case - Tai khoan va tu do](../DrawIO/SmartCloset_UseCase_TaiKhoan_TuDo.png)

![Use Case - Phoi do va du lich](../DrawIO/SmartCloset_UseCase_PhoiDo_DuLich.png)

Tệp mô hình:

[SmartCloset_UseCase.mdj](../DrawIO/SmartCloset_V5_Diagrams.drawio)

## 5. Danh sách ca sử dụng

| Mã | Tên ca sử dụng | Tác nhân |
|---|---|---|
| UC01 | Đăng ký tài khoản | Khách |
| UC02 | Đăng nhập | Khách |
| UC03 | Đặt lại mật khẩu | Khách |
| UC04 | Xem trang chủ | Người dùng |
| UC05 | Quản lý tủ quần áo | Người dùng |
| UC06 | Tìm kiếm và lọc món đồ | Người dùng |
| UC07 | Thêm, sửa, xóa món đồ | Người dùng |
| UC08 | Chọn ảnh trang phục | Người dùng, Thư viện ảnh |
| UC09 | Đánh dấu yêu thích và tình trạng giặt | Người dùng |
| UC10 | Tạo và quản lý bộ phối | Người dùng |
| UC11 | Lập lịch mặc | Người dùng |
| UC12 | Xem lịch sử mặc | Người dùng |
| UC13 | Nhận gợi ý phong cách | Người dùng |
| UC14 | Nhận gợi ý trang phục du lịch | Người dùng |
| UC15 | Đăng xuất | Người dùng |
| UC16 | Quản lý giặt đồ | Người dùng |
| UC17 | Cảnh báo lịch mặc | Người dùng |
| UC18 | Truy xuất thông tin thời tiết | Người dùng, Open-Meteo |
| UC19 | Chuẩn bị checklist hành lý | Người dùng |
| UC20 | Xem thống kê sử dụng | Người dùng |
| UC21 | Gợi ý thanh lọc tủ đồ | Người dùng |
| UC22 | Quản lý tài khoản và cài đặt | Người dùng |

## 6. Đặc tả chi tiết

### UC01 – Đăng ký tài khoản

- Tác nhân: Khách.

- Tiền điều kiện: Chưa đăng nhập.

- Luồng chính:

  1. Mở màn hình đăng ký.
  2. Nhập họ tên, email, mật khẩu và xác nhận mật khẩu.
  3. Hệ thống kiểm tra dữ liệu.
  4. Hệ thống lưu thông tin tài khoản và giá trị băm mật khẩu.
  5. Thông báo kết quả đăng ký.

- Ngoại lệ: Email không hợp lệ, email đã tồn tại hoặc mật khẩu không đáp ứng yêu cầu.

- Hậu điều kiện: Tài khoản được tạo trong cơ sở dữ liệu cục bộ.

### UC02 – Đăng nhập

- Tác nhân: Khách.

- Tiền điều kiện: Đã có tài khoản.

- Luồng chính:

  1. Nhập email và mật khẩu.
  2. Hệ thống kiểm tra thông tin.
  3. Xác thực tài khoản.
  4. Tạo phiên đăng nhập.
  5. Hiển thị trang chủ.

- Ngoại lệ: Thông tin đăng nhập không chính xác.

- Hậu điều kiện: Người dùng truy cập được ứng dụng.

### UC03 – Đặt lại mật khẩu

- Tác nhân: Khách.

- Tiền điều kiện: Có tài khoản trên thiết bị.

- Luồng chính:

  1. Mở chức năng quên mật khẩu.
  2. Nhập thông tin tài khoản và mật khẩu mới theo giao diện.
  3. Hệ thống kiểm tra dữ liệu.
  4. Cập nhật mật khẩu nếu thông tin hợp lệ.

- Ngoại lệ: Tài khoản không tồn tại hoặc dữ liệu không hợp lệ.

- Hậu điều kiện: Mật khẩu được cập nhật.

- Ghi chú: Đây là chức năng đặt lại mật khẩu cục bộ ở mức đồ án, không khẳng định có xác thực OTP hoặc email.

### UC04 – Xem trang chủ

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở trang chủ.
  2. Hệ thống truy xuất dữ liệu người dùng.
  3. Hiển thị thông tin tổng quan tủ đồ và bộ phối.
  4. Người dùng lựa chọn chức năng cần sử dụng.

- Ngoại lệ: Tủ đồ chưa có dữ liệu.

- Hậu điều kiện: Hiển thị thông tin tổng quan.

### UC05 – Quản lý tủ quần áo

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở màn hình tủ đồ.
  2. Hệ thống hiển thị danh sách trang phục.
  3. Người dùng lựa chọn món đồ.
  4. Xem chi tiết hoặc thực hiện thao tác quản lý.

- Ngoại lệ: Tủ đồ trống.

- Hậu điều kiện: Người dùng xem hoặc quản lý được trang phục.

### UC06 – Tìm kiếm và lọc món đồ

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở danh sách trang phục.
  2. Nhập từ khóa hoặc chọn tiêu chí lọc.
  3. Hệ thống tìm kiếm dữ liệu phù hợp.
  4. Hiển thị kết quả.

- Ngoại lệ: Không tìm thấy món đồ phù hợp.

- Hậu điều kiện: Danh sách được hiển thị theo tiêu chí lựa chọn.

### UC07 – Thêm, sửa, xóa món đồ

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Chọn thao tác thêm, sửa hoặc xóa.
  2. Nhập hoặc cập nhật thông tin tương ứng.
  3. Hệ thống kiểm tra dữ liệu.
  4. Lưu thay đổi vào cơ sở dữ liệu.
  5. Cập nhật danh sách trang phục.

- Ngoại lệ: Thiếu thông tin bắt buộc hoặc người dùng hủy thao tác.

- Hậu điều kiện: Dữ liệu tủ đồ được cập nhật.

### UC08 – Chọn ảnh trang phục

- Tác nhân: Người dùng, Thư viện ảnh.

- Tiền điều kiện: Đang thêm hoặc chỉnh sửa món đồ.

- Luồng chính:

  1. Chọn chức năng thêm ảnh.
  2. Mở trình chọn ảnh của thiết bị.
  3. Người dùng lựa chọn hình ảnh.
  4. Hiển thị ảnh trang phục.
  5. Lưu thông tin ảnh cùng món đồ.

- Ngoại lệ: Người dùng hủy chọn ảnh hoặc ảnh không truy cập được.

- Hậu điều kiện: Ảnh được liên kết với món đồ khi lưu thành công.

### UC09 – Đánh dấu yêu thích và tình trạng giặt

- Tác nhân: Người dùng.

- Tiền điều kiện: Món đồ đã tồn tại.

- Luồng chính:

  1. Chọn món đồ.
  2. Thay đổi trạng thái yêu thích hoặc tình trạng giặt.
  3. Hệ thống cập nhật dữ liệu.
  4. Hiển thị trạng thái mới.

- Ngoại lệ: Món đồ không còn tồn tại.

- Hậu điều kiện: Trạng thái món đồ được cập nhật.

### UC10 – Tạo và quản lý bộ phối

- Tác nhân: Người dùng.

- Tiền điều kiện: Có trang phục trong tủ đồ.

- Luồng chính:

  1. Mở chức năng tạo bộ phối.
  2. Lựa chọn các món đồ phù hợp.
  3. Xem bộ phối.
  4. Nhập tên bộ phối.
  5. Lưu bộ phối.
  6. Hiển thị trong danh sách bộ phối.

- Luồng thay thế: Xem hoặc xóa bộ phối đã lưu.

- Ngoại lệ: Chưa chọn đủ món đồ theo yêu cầu của chức năng.

- Hậu điều kiện: Bộ phối được lưu hoặc cập nhật theo thao tác.

### UC11 – Lập lịch mặc

- Tác nhân: Người dùng.

- Tiền điều kiện: Có bộ phối đã lưu.

- Luồng chính:

  1. Mở màn hình lịch mặc.
  2. Chọn ngày dự kiến mặc.
  3. Chọn bộ phối.
  4. Nhập ghi chú nếu cần.
  5. Kiểm tra tình trạng trang phục.
  6. Lưu lịch mặc.

- Ngoại lệ: Bộ phối chứa trang phục đang trong quá trình giặt; hệ thống hiển thị cảnh báo.

- Hậu điều kiện: Lịch mặc được ghi nhận nếu thao tác lưu thành công.

### UC12 – Xem lịch sử mặc

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Ghi nhận bộ phối đã mặc.
  2. Hệ thống cập nhật số lần mặc và thời điểm mặc gần nhất.
  3. Tạo bản ghi lịch sử mặc.
  4. Người dùng mở màn hình nhật ký mặc.
  5. Hệ thống hiển thị lịch sử.

- Ngoại lệ: Chưa có lịch sử mặc.

- Hậu điều kiện: Người dùng theo dõi được quá trình sử dụng bộ phối.

### UC13 – Nhận gợi ý phong cách

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở trợ lý phong cách.
  2. Nhập câu hỏi hoặc nhu cầu tư vấn.
  3. Hệ thống xử lý từ khóa và quy tắc phối đồ.
  4. Hiển thị nội dung gợi ý.

- Ngoại lệ: Câu hỏi không phù hợp với tập quy tắc hoặc dữ liệu tủ đồ chưa đầy đủ.

- Hậu điều kiện: Người dùng nhận được gợi ý tham khảo.

- Ghi chú: Trợ lý hoạt động dựa trên quy tắc và từ khóa, chưa tích hợp mô hình AI tạo sinh.

### UC14 – Nhận gợi ý trang phục du lịch

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở chức năng phối đồ du lịch.
  2. Nhập thông tin chuyến đi và số ngày.
  3. Hệ thống truy xuất thông tin thời tiết khi có kết nối.
  4. Phân tích dữ liệu trang phục hiện có.
  5. Gợi ý trang phục theo các ngày của chuyến đi.
  6. Hiển thị kế hoạch và danh sách hành lý.

- Ngoại lệ: Không có kết nối mạng hoặc thiếu trang phục phù hợp.

- Hậu điều kiện: Hiển thị kế hoạch trang phục tham khảo.

- Ghi chú: Thời tiết sử dụng thông tin hiện tại, chưa phải dự báo chi tiết từng ngày.

### UC15 – Đăng xuất

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Chọn chức năng đăng xuất.
  2. Hệ thống kết thúc phiên đăng nhập.
  3. Chuyển về màn hình đăng nhập.

- Hậu điều kiện: Phiên đăng nhập kết thúc; dữ liệu tủ đồ vẫn được lưu trên thiết bị.

### UC16 – Quản lý giặt đồ

- Tác nhân: Người dùng.

- Tiền điều kiện: Có trang phục trong tủ đồ.

- Luồng chính:

  1. Mở màn hình quản lý giặt đồ.
  2. Xem danh sách trang phục theo tình trạng giặt.
  3. Chọn món đồ cần cập nhật.
  4. Thay đổi trạng thái giặt.
  5. Hệ thống lưu trạng thái mới.
  6. Cập nhật thông tin sẵn sàng sử dụng của trang phục.

- Ngoại lệ: Món đồ không còn tồn tại.

- Hậu điều kiện: Trạng thái giặt được cập nhật trong cơ sở dữ liệu.

### UC17 – Cảnh báo lịch mặc

- Tác nhân: Người dùng.

- Tiền điều kiện: Đang lựa chọn bộ phối cho lịch mặc.

- Luồng chính:

  1. Người dùng chọn bộ phối.
  2. Hệ thống kiểm tra tình trạng các món đồ thuộc bộ phối.
  3. Phát hiện trang phục đang trong quá trình giặt nếu có.
  4. Hiển thị cảnh báo cho người dùng.

- Luồng thay thế: Không phát hiện xung đột, tiếp tục thao tác lập lịch.

- Hậu điều kiện: Người dùng được thông báo về tình trạng trang phục trước khi sử dụng.

### UC18 – Truy xuất thông tin thời tiết

- Tác nhân: Người dùng, Open-Meteo API.

- Tiền điều kiện: Có thông tin địa điểm và kết nối Internet.

- Luồng chính:

  1. Người dùng sử dụng chức năng phối đồ du lịch.
  2. Hệ thống gửi yêu cầu truy xuất thời tiết.
  3. Open-Meteo trả về dữ liệu.
  4. Hệ thống xử lý thông tin nhiệt độ hiện tại.
  5. Sử dụng thông tin thời tiết để hỗ trợ gợi ý trang phục.

- Ngoại lệ: Mất kết nối mạng hoặc không truy xuất được dữ liệu.

- Hậu điều kiện: Có thông tin thời tiết hoặc sử dụng gợi ý trung tính khi không lấy được dữ liệu.

### UC19 – Chuẩn bị checklist hành lý

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã tạo gợi ý trang phục cho chuyến đi.

- Luồng chính:

  1. Hệ thống tổng hợp trang phục từ kế hoạch du lịch.
  2. Hiển thị danh sách hành lý cần chuẩn bị.
  3. Người dùng theo dõi và kiểm tra các món đồ.

- Ngoại lệ: Chưa có kế hoạch hoặc chưa có trang phục phù hợp.

- Hậu điều kiện: Người dùng có danh sách hành lý tham khảo; dấu tích, điểm đến và số ngày được lưu trong SharedPreferences theo tài khoản.

### UC20 – Xem thống kê sử dụng

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở chức năng thống kê sử dụng.
  2. Hệ thống truy xuất dữ liệu lịch sử mặc.
  3. Tổng hợp tần suất sử dụng trang phục.
  4. Hiển thị thông tin thống kê.

- Ngoại lệ: Chưa có đủ dữ liệu lịch sử.

- Hậu điều kiện: Người dùng theo dõi được mức độ sử dụng trang phục.

### UC21 – Gợi ý thanh lọc tủ đồ

- Tác nhân: Người dùng.

- Tiền điều kiện: Có dữ liệu trang phục.

- Luồng chính:

  1. Mở chức năng sắp xếp hoặc thanh lọc tủ đồ.
  2. Hệ thống phân tích dữ liệu sử dụng.
  3. Hiển thị gợi ý các món đồ cần xem xét.
  4. Người dùng quyết định cách xử lý.

- Ngoại lệ: Chưa có đủ dữ liệu để đưa ra gợi ý phù hợp.

- Hậu điều kiện: Người dùng có thông tin tham khảo để sắp xếp tủ đồ.

### UC22 – Quản lý tài khoản và cài đặt

- Tác nhân: Người dùng.

- Tiền điều kiện: Đã đăng nhập.

- Luồng chính:

  1. Mở màn hình cài đặt.
  2. Xem thông tin tài khoản và các tùy chọn hiện có.
  3. Lựa chọn chức năng cần sử dụng.
  4. Hệ thống xử lý thao tác tương ứng.

- Hậu điều kiện: Thông tin hoặc thiết lập được cập nhật nếu chức năng hỗ trợ thay đổi.

## 7. Mối liên hệ nghiệp vụ

| Ca sử dụng | Ca sử dụng liên quan | Ý nghĩa |
|---|---|---|
| UC05 | UC06, UC07, UC08, UC09 | Các thao tác quản lý tủ đồ |
| UC10 | UC05, UC16 | Sử dụng trang phục và tình trạng giặt |
| UC11 | UC10, UC17 | Lập lịch và kiểm tra xung đột |
| UC14 | UC18, UC19 | Thời tiết và chuẩn bị hành lý |
| UC20 | UC12 | Thống kê dựa trên lịch sử mặc |
| UC21 | UC20 | Tham khảo dữ liệu sử dụng để thanh lọc |
| UC22 | UC15 | Quản lý phiên đăng nhập |

Bảng trên mô tả mối liên hệ nghiệp vụ, không mặc định tất cả các quan hệ đều là include hoặc extend trong UML.

## 8. Quy tắc nghiệp vụ

| Mã | Nội dung |
|---|---|
| BR01 | Email là thông tin định danh tài khoản |
| BR02 | Mật khẩu được lưu dưới dạng giá trị băm |
| BR03 | Dữ liệu nghiệp vụ được tổ chức theo tài khoản người dùng |
| BR04 | Bộ phối được hình thành từ các món đồ trong tủ |
| BR05 | Tình trạng giặt ảnh hưởng đến khả năng sử dụng trang phục |
| BR06 | Lịch mặc liên kết với bộ phối và ngày dự kiến |
| BR07 | Ghi nhận đã mặc là cơ sở cập nhật lịch sử và tần suất sử dụng |
| BR08 | Gợi ý phong cách dựa trên quy tắc và dữ liệu hiện có |
| BR09 | Truy xuất thời tiết trực tuyến cần kết nối Internet |
| BR10 | Khi không lấy được thời tiết, sử dụng gợi ý trung tính |
| BR11 | Dữ liệu nghiệp vụ được lưu cục bộ bằng Room và SQLite |

## 9. Phạm vi và giới hạn

- Chưa tích hợp mô hình AI tạo sinh.

- Chưa hỗ trợ đồng bộ dữ liệu giữa nhiều thiết bị.

- Chưa sử dụng dự báo thời tiết chi tiết cho từng ngày.

- Chất lượng gợi ý phụ thuộc vào dữ liệu trang phục hiện có.

- Đặt lại mật khẩu là chức năng cục bộ, không xác minh danh tính; người biết email có thể đặt lại mật khẩu trên thiết bị chứa tài khoản.

- SQL Server phục vụ mục đích học tập và minh họa, không phải cơ sở dữ liệu mà ứng dụng Android kết nối trực tiếp.

## 10. Tài liệu liên quan

- [README dự án](../README.md)

- [Use Case - Tai khoan va tu do](../DrawIO/SmartCloset_UseCase_TaiKhoan_TuDo.png)
- [Use Case - Phoi do va du lich](../DrawIO/SmartCloset_UseCase_PhoiDo_DuLich.png)

- [Mo hinh Draw.io](../DrawIO/SmartCloset_V5_Diagrams.drawio)

- [Từ điển dữ liệu](ERD_DATA_DICTIONARY.md)

- [Kịch bản kiểm thử](TEST_CASES.md)

- [Kết quả kiểm thử tích hợp](Testing/Integration/KetQuaKiemThuTichHop.md)

---

**SMART CLOSET V5 PREMIUM**

*Mặc đẹp, theo cách của bạn.*

Dự án học phần Lập trình trên điện thoại di động – 2026.
