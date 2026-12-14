# BÁO CÁO KẾT QUẢ KIỂM THỬ TÍCH HỢP

## 1. Thông tin chung

- Tên dự án: Smart Closet V5 Premium
- Học phần: Lập trình trên điện thoại di động
- Ngày kiểm thử: 14/12/2026
- Người thực hiện kiểm thử tích hợp: Nguyễn Vũ Hoàng Ngân
- Thành viên nhóm: Ngân, Thảo, Huy
- Nhánh mã nguồn kiểm thử: main
- Nhánh lưu tài liệu: feature/integration-testing
- Commit nền kiểm thử: ce1c405; commit tích hợp: 7d34aba; commit main tại bản rà soát: 56ededa

## 2. Mục tiêu kiểm thử

- Kiểm tra ứng dụng sau khi hợp nhất công việc của các thành viên.
- Kiểm tra khả năng biên dịch và đóng gói ứng dụng.
- Kiểm tra sự liên kết giữa các chức năng.
- Kiểm tra tính nhất quán và khả năng lưu trữ dữ liệu.
- Kiểm tra khả năng xử lý các tình huống ngoại lệ.
- Thu thập minh chứng phục vụ báo cáo và bảo vệ đồ án.

## 3. Môi trường kiểm thử

| Thành phần | Thông tin |
|---|---|
| Hệ điều hành | Windows 11 |
| Công cụ phát triển | Android Studio |
| Ngôn ngữ lập trình | Kotlin |
| Giao diện | XML |
| Gradle | 9.6.0 |
| Android Gradle Plugin | 9.3.0 |
| Cơ sở dữ liệu ứng dụng | Room Database |
| Cơ sở dữ liệu phục vụ đồ án | SQL Server |
| Thiết bị kiểm thử | Android Emulator |
| Quản lý phiên bản | Git và GitHub |
| Dịch vụ thời tiết | Open-Meteo |

Room Database được sử dụng để lưu trữ dữ liệu trong ứng dụng Android. SQL Server được sử dụng để minh họa và kiểm tra mô hình cơ sở dữ liệu, không phải cơ sở dữ liệu kết nối trực tiếp với ứng dụng.

## 4. Điều kiện trước khi kiểm thử

- Công việc của ba thành viên đã được hợp nhất vào nhánh main.
- Pull Request #1, #5, #6 và #7 đã được phê duyệt và hợp nhất.
- Ba Issues phân công công việc đã được đóng.
- Mã nguồn trên máy kiểm thử đã đồng bộ với origin/main.
- Không có thay đổi mã nguồn chưa được commit trước khi kiểm thử.

## 5. Kiểm tra biên dịch và đóng gói

| Nội dung | Kết quả thực tế | Đánh giá |
|---|---|---|
| Kiểm tra phiên bản Gradle | Gradle 9.6.0 | PASS |
| Clean Project | BUILD SUCCESSFUL trong 3 giây | PASS |
| Assemble Debug | BUILD SUCCESSFUL trong 51 giây | PASS |
| Tạo APK | app-debug.apk | PASS |
| Dung lượng APK | 12.418.610 bytes | PASS |
| Kiểm tra Git Status | Working tree clean | PASS |

Đường dẫn APK:

`app/build/outputs/apk/debug/app-debug.apk`

Quá trình biên dịch thành công và không phát sinh lỗi làm gián đoạn quá trình đóng gói.

Các cảnh báo kỹ thuật được ghi nhận:

- Room chưa được cấu hình thư mục xuất schema.
- Constructor Locale đang sử dụng đã được đánh dấu deprecated.

Hai cảnh báo trên không ngăn cản quá trình biên dịch và tạo APK.

## 6. Kết quả kiểm thử tích hợp

| Nội dung kiểm thử | Kết quả thực tế | Đánh giá |
|---|---|---|
| IT01 và IT02 | Hoàn thành theo kịch bản kiểm thử | PASS |
| IT03 - Tủ đồ và tạo bộ phối | Hoạt động đúng theo kịch bản | PASS |
| IT04 - Tủ đồ và quản lý giặt đồ | Hoạt động đúng theo kịch bản | PASS |
| IT05 - Bộ phối, lịch mặc và cảnh báo | Hoạt động đúng theo kịch bản | PASS |
| Cập nhật trạng thái giặt đồ | Cập nhật được trạng thái phơi và đã sạch | PASS |
| Trợ lý phong cách | Phản hồi theo từ khóa và nội dung tủ đồ | PASS có giới hạn |
| Phối đồ du lịch | Hiển thị kế hoạch trang phục theo ngày | PASS |
| Kết nối Open-Meteo | Hiển thị được nhiệt độ hiện tại | PASS |
| Xử lý mất kết nối mạng | Thông báo không lấy được thời tiết và đưa ra gợi ý trung tính | PASS |
| Checklist hành lý | Hiển thị danh sách món đồ cần chuẩn bị | PASS |
| Lịch sử mặc | Ghi nhận thêm lần mặc bộ phối | PASS |
| Thống kê tần suất mặc | Số lần mặc tăng từ 1 lên 2 sau lần mặc tiếp theo | PASS |
| Khởi động lại ứng dụng | Kiểm tra khả năng duy trì dữ liệu trang chủ và nhật ký mặc | Đã kiểm thử |

## 7. Kiểm thử lịch sử mặc và thống kê

Dữ liệu kiểm thử gồm:

- Áo sơ mi trắng.
- Quần jean xanh.
- Giày sneaker trắng.
- Bộ phối đi học.

Kết quả:

| Món đồ | Sau lần mặc thứ nhất | Sau lần mặc thứ hai |
|---|---:|---:|
| Áo sơ mi trắng | 1 | 2 |
| Quần jean xanh | 1 | 2 |
| Giày sneaker trắng | 1 | 2 |

Nhật ký phong cách hiển thị hai bản ghi tương ứng với hai lần mặc bộ phối.

Kết luận: Chức năng lịch sử mặc và thống kê tần suất sử dụng hoạt động đúng trong tình huống kiểm thử.

## 8. Kiểm thử trợ lý phong cách

Trợ lý phong cách có khả năng:

- Tư vấn trang phục đi học và đi làm.
- Gợi ý cách phối màu trang phục.
- Đưa ra gợi ý dựa trên món đồ hiện có.
- Thống kê số món đồ sẵn sàng phối.

Hạn chế ghi nhận:

- Một số câu hỏi không dấu chưa được nhận diện chính xác.
- Một số câu hỏi ngoài nhóm từ khóa được hỗ trợ nhận phản hồi chung.
- Chưa trả lời trực tiếp câu hỏi về thời tiết hoặc trang phục khi trời mưa.

Trợ lý phong cách hiện hoạt động theo cơ chế tư vấn dựa trên quy tắc và từ khóa, không nên mô tả là mô hình AI tạo sinh có khả năng trả lời mọi câu hỏi.

## 9. Kiểm thử phối đồ du lịch và thời tiết

Kết quả ghi nhận:

- Hiển thị kế hoạch trang phục trong ba ngày.
- Hiển thị danh sách hành lý cần chuẩn bị.
- Lấy được nhiệt độ hiện tại từ Open-Meteo trong điều kiện kết nối phù hợp.
- Khi mất kết nối mạng, ứng dụng hiển thị thông báo và đưa ra gợi ý trung tính.

Hạn chế:

- Nhiệt độ hiển thị là nhiệt độ hiện tại, không phải dự báo riêng cho từng ngày.
- Khi tủ đồ có ít món, các bộ trang phục giữa những ngày có thể bị trùng lặp.
- Chất lượng gợi ý phụ thuộc vào số lượng và thông tin món đồ trong tủ.

## 10. Tổng hợp ảnh minh chứng

| STT | Nhóm nội dung kiểm thử | Số lượng ảnh |
|---|---|---:|
| 1 | Clean, Build, APK và Git Status | 2 |
| 2 | Trợ lý phong cách | 2 |
| 3 | Bộ phối khi cập nhật mặc | 1 |
| 4 | Lịch mặc và cảnh báo giặt đồ | 2 |
| 5 | Cập nhật trạng thái giặt đồ | 2 |
| 6 | Gợi ý phối đồ du lịch | 1 |
| 7 | Xử lý khi mất kết nối mạng | 1 |
| 8 | Kế hoạch du lịch và hành lý | 1 |
| 9 | Lịch sử mặc và thống kê | 2 |
| 10 | Duy trì dữ liệu sau khi khởi động lại | 2 |
| 11 | Kiểm thử hồi quy và biên dịch sau sửa lỗi | 2 |
| 12 | Kiểm thử cơ sở dữ liệu | 4 |
| | **Tổng cộng** | **22** |

Toàn bộ ảnh minh chứng được lưu tại:

`Documentation/Testing/Integration/Screenshots/`

## 11. Đánh giá và định hướng cải tiến

### Ưu điểm

- Ứng dụng biên dịch và đóng gói thành công.
- Các chức năng nghiệp vụ chính đã được kiểm thử tích hợp.
- Lịch sử mặc và thống kê có sự liên kết dữ liệu.
- Ứng dụng có cơ chế xử lý khi không lấy được thông tin thời tiết.
- Có tài liệu và hình ảnh minh chứng kiểm thử.
- Công việc nhóm được quản lý bằng Branch, Issue, Pull Request, Review và Merge.

### Định hướng cải tiến

- Cải thiện khả năng nhận diện tiếng Việt không dấu.
- Mở rộng phạm vi tư vấn của trợ lý phong cách.
- Bổ sung dự báo thời tiết theo từng ngày du lịch.
- Tăng tính đa dạng của các bộ phối được đề xuất.
- Cải thiện cách trình bày thống kê.
- Xử lý các cảnh báo kỹ thuật trong quá trình biên dịch.

## 12. Kết luận

Smart Closet V5 Premium đã được kiểm thử tích hợp sau khi hợp nhất công việc của ba thành viên.

Ứng dụng biên dịch thành công, tạo được APK và đáp ứng các kịch bản nghiệp vụ chính đã kiểm thử.

Các hạn chế của trợ lý phong cách, dữ liệu thời tiết và cảnh báo kỹ thuật được ghi nhận để phục vụ việc cải tiến trong tương lai.

Kết quả kiểm thử là cơ sở để tiếp tục hoàn thiện tài liệu, chuẩn hóa kho mã nguồn và chuẩn bị bàn giao sản phẩm đồ án.

## 13. Phát hiện, khắc phục lỗi và kiểm thử hồi quy

### 13.1. Thông tin lỗi

- Mã lỗi: BUG-01.
- Chức năng: Quản lý tủ đồ và chăm sóc quần áo.
- Mô tả: Khi chỉnh sửa thông tin món đồ, thuộc tính trạng thái giặt có thể bị đặt lại về giá trị mặc định.
- Nguyên nhân: Khi khởi tạo đối tượng ClothingItem trong AddEditItemActivity.kt, chương trình chưa giữ lại giá trị laundryStage của món đồ cũ.

### 13.2. Biện pháp khắc phục

Bổ sung dòng mã nguồn sau vào quá trình khởi tạo đối tượng ClothingItem:

`laundryStage = old?.laundryStage ?: 0,`

Thay đổi này giúp giữ nguyên trạng thái giặt của món đồ khi chỉnh sửa thông tin, đồng thời sử dụng trạng thái mặc định đối với món đồ mới.

### 13.3. Kết quả kiểm thử hồi quy

| Nội dung | Kết quả |
|---|---|
| Mã kiểm thử | IT-REG-01 |
| Ngày kiểm thử | 14/12/2026 |
| Trạng thái trước khi chỉnh sửa | Đang phơi |
| Thao tác | Chỉnh sửa tên món đồ và lưu thông tin |
| Kết quả mong đợi | Giữ nguyên trạng thái Đang phơi |
| Kết quả thực tế | Giữ nguyên trạng thái Đang phơi |
| Biên dịch sau sửa lỗi | BUILD SUCCESSFUL |
| Đánh giá | PASS |

### 13.4. Hình ảnh minh chứng

![Kiểm thử hồi quy trạng thái giặt](Screenshots/KiemThuHoiQuy_TrangThaiGiat.png)

![Biên dịch thành công sau sửa lỗi](Screenshots/BuildSauSuaLoi.png)

### 13.5. Kết luận

Lỗi mất trạng thái giặt đồ khi chỉnh sửa thông tin món đồ đã được khắc phục trong trường hợp kiểm thử IT-REG-01. Ứng dụng biên dịch thành công sau khi sửa đổi mã nguồn.

## 14. Kiểm thử cơ sở dữ liệu

- SQLite: nhóm ghi nhận tạo đủ 6 bảng, integrity_check: ok, foreign_key_check không có vi phạm; 4/4 trạng thái hợp lệ và 4/4 trường hợp không hợp lệ đạt.
- SQL Server: nhóm ghi nhận tạo đủ 6 bảng, 1 tài khoản, 6 món đồ, 1 bộ phối mẫu; 4/4 trạng thái hợp lệ và 4/4 trường hợp không hợp lệ đạt.

| Nền tảng | Tổng | PASS | FAIL |
|---|---:|---:|---:|
| SQLite | 8 | 8 | 0 |
| SQL Server | 8 | 8 | 0 |
| Tổng | 16 | 16 | 0 |

Tỷ lệ đạt 100% chỉ áp dụng cho 16 ca kiểm thử trạng thái giặt được nhóm ghi nhận. Hai script độc lập với Room trên Android.

![SQLite](Screenshots/DB_01_SQLite_Test.png)
![Tạo SQL Server](Screenshots/DB_02_SQLServer_Create.png)
![Schema SQL Server](Screenshots/DB_03_SQLServer_Schema.png)
![Kiểm thử SQL Server](Screenshots/DB_04_SQLServer_Test.png)
