# BÁO CÁO KẾT QUẢ KIỂM THỬ CÁ NHÂN

## 1. Thông tin chung

- Tên dự án: Smart Closet V5 Premium.
- Môn học: Lập trình trên điện thoại di động.
- Người thực hiện: Huỳnh Ngọc Huy.
- Vai trò: Phụ trách cơ sở dữ liệu và kiểm thử chức năng nâng cao.
- Ngày lập báo cáo: 14/12/2026.
- Nhánh làm việc: `feature/huy`.
- GitHub Issue: \#4.
- Phương pháp: Kiểm thử thủ công, rà soát mã nguồn và kiểm tra cơ sở dữ
  liệu.

## 2. Môi trường kiểm thử

- Công cụ phát triển: Android Studio.
- Ngôn ngữ lập trình: Kotlin; giao diện: XML.
- Cơ sở dữ liệu ứng dụng: Room Database (SQLite).
- Công cụ kiểm tra Room: Database Inspector.
- Công cụ kiểm tra SQL Server: SQL Server Management Studio 20.
- Cơ sở dữ liệu SQL Server: SMARTCLOSET.
- Thiết bị minh chứng: máy ảo Pixel 6.
- Quản lý mã nguồn: Git và GitHub.
- Phiên bản Android, AGP và hệ điều hành máy kiểm thử: chưa được xác
  nhận riêng cho Huy.

## 3. Mục tiêu kiểm thử

- Rà soát cấu trúc, khóa và quan hệ dữ liệu của Room và SQL Server.
- Kiểm tra lưu trữ, truy xuất, cập nhật, xóa và cách ly dữ liệu giữa tài
  khoản.
- Kiểm tra các chức năng giặt đồ, lịch mặc, du lịch, trợ lý thời trang,
  thời tiết, lịch sử mặc và thống kê.
- Đối chiếu ERD với cơ sở dữ liệu và kiểm tra khả năng chạy file SQL
  trên cơ sở dữ liệu thử nghiệm.

Quy ước: PASS — đạt; FAIL — không đạt; NOT TESTED — chưa kiểm thử; N/A —
không áp dụng. Kết quả dưới đây được ghi nhận theo xác nhận của người
kiểm thử.

## 4. Kiểm thử Room Database và tính toàn vẹn dữ liệu

| Mã   | Nội dung kiểm thử                  | Kết quả mong đợi                           | Kết quả |
|------|------------------------------------|--------------------------------------------|---------|
| HU01 | Cấu trúc Room Database             | Cấu trúc phù hợp với thiết kế              | PASS    |
| HU02 | Sáu bảng nghiệp vụ Room            | Có đầy đủ sáu bảng nghiệp vụ               | PASS    |
| HU03 | Rà soát Entity                     | Ánh xạ thực thể phù hợp với bảng           | PASS    |
| HU04 | Rà soát DAO                        | Các thao tác truy cập dữ liệu phù hợp      | PASS    |
| HU05 | Rà soát lớp Database               | Khai báo cơ sở dữ liệu và thực thể phù hợp | PASS    |
| HU06 | Khóa chính                         | Khóa chính xác định duy nhất bản ghi       | PASS    |
| HU07 | Khóa ngoại                         | Quan hệ tham chiếu được bảo đảm            | PASS    |
| HU08 | Lưu trữ dữ liệu                    | Dữ liệu được lưu thành công                | PASS    |
| HU09 | Truy xuất dữ liệu                  | Truy xuất đúng dữ liệu                     | PASS    |
| HU10 | Cập nhật dữ liệu                   | Thông tin thay đổi được lưu đúng           | PASS    |
| HU11 | Xóa dữ liệu                        | Dữ liệu được xóa theo nghiệp vụ            | PASS    |
| HU12 | Đóng và mở lại ứng dụng            | Dữ liệu đã lưu vẫn tồn tại                 | PASS    |
| HU13 | Độc lập dữ liệu giữa hai tài khoản | Không hiển thị nhầm dữ liệu tài khoản khác | PASS    |

Tổng số: 13. PASS: 13. FAIL: 0.

## 5. Kiểm thử quản lý giặt đồ

| Mã   | Nội dung kiểm thử     | Kết quả mong đợi                     | Kết quả |
|------|-----------------------|--------------------------------------|---------|
| HU14 | Mở màn hình giặt đồ   | Hiển thị màn hình quản lý giặt đồ    | PASS    |
| HU15 | Chuyển sang cần giặt  | Trạng thái cần giặt được cập nhật    | PASS    |
| HU16 | Chuyển sang đang giặt | Trạng thái đang giặt được cập nhật   | PASS    |
| HU17 | Chuyển sang đang phơi | Trạng thái đang phơi được cập nhật   | PASS    |
| HU18 | Chuyển về sẵn sàng    | Trạng thái sẵn sàng được cập nhật    | PASS    |
| HU19 | Lưu trạng thái giặt   | Trạng thái được lưu và hiển thị đúng | PASS    |

Tổng số: 6. PASS: 6. FAIL: 0.

## 6. Kiểm thử quản lý lịch mặc

| Mã   | Nội dung kiểm thử                        | Kết quả mong đợi                    | Kết quả |
|------|------------------------------------------|-------------------------------------|---------|
| HU20 | Tạo lịch mặc                             | Lưu lịch mặc thành công             | PASS    |
| HU21 | Xem lịch mặc                             | Hiển thị đúng lịch đã tạo           | PASS    |
| HU22 | Chỉnh sửa hoặc xóa lịch mặc (nếu hỗ trợ) | Thao tác được hỗ trợ thực hiện đúng | PASS    |
| HU23 | Cảnh báo trùng lịch (nếu có)             | Hiển thị cảnh báo phù hợp           | PASS    |
| HU24 | Cảnh báo món đồ đang giặt (nếu có)       | Hiển thị cảnh báo phù hợp           | PASS    |

Tổng số: 5. PASS: 5. FAIL: 0.

## 7. Kiểm thử phối đồ du lịch

| Mã   | Nội dung kiểm thử            | Kết quả mong đợi                          | Kết quả |
|------|------------------------------|-------------------------------------------|---------|
| HU25 | Mở chức năng phối đồ du lịch | Hiển thị màn hình chức năng               | PASS    |
| HU26 | Nhập thông tin chuyến đi     | Tiếp nhận thông tin hợp lệ                | PASS    |
| HU27 | Tạo gợi ý trang phục         | Hiển thị gợi ý phù hợp với thông tin nhập | PASS    |
| HU28 | Kế hoạch theo ngày (nếu có)  | Hiển thị kế hoạch theo ngày               | PASS    |
| HU29 | Danh sách hành lý (nếu có)   | Hiển thị danh sách hành lý                | PASS    |

Tổng số: 5. PASS: 5. FAIL: 0.

## 8. Kiểm thử trợ lý thời trang và thời tiết

| Mã   | Nội dung kiểm thử             | Kết quả mong đợi                                      | Kết quả |
|------|-------------------------------|-------------------------------------------------------|---------|
| HU30 | Trợ lý thời trang             | Hiển thị gợi ý phong cách                             | PASS    |
| HU31 | Truy xuất thông tin thời tiết | Hiển thị thông tin thời tiết khi truy xuất thành công | PASS    |

Tổng số: 2. PASS: 2. FAIL: 0.

## 9. Kiểm thử lịch sử mặc, thống kê và làm mới tủ đồ

| Mã   | Nội dung kiểm thử           | Kết quả mong đợi                          | Kết quả |
|------|-----------------------------|-------------------------------------------|---------|
| HU32 | Ghi nhận bộ phối đã mặc     | Lưu lượt mặc thành công                   | PASS    |
| HU33 | Lịch sử mặc                 | Hiển thị lượt mặc đã ghi nhận             | PASS    |
| HU34 | Tần suất mặc                | Số lần mặc tăng đúng sau khi ghi nhận     | PASS    |
| HU35 | Màn hình làm mới tủ quần áo | Hiển thị thông tin và gợi ý làm mới tủ đồ | PASS    |

Tổng số: 4. PASS: 4. FAIL: 0.

## 10. Kiểm thử SQL Server và ERD

| Mã   | Nội dung kiểm thử                      | Kết quả mong đợi                                     | Kết quả |
|------|----------------------------------------|------------------------------------------------------|---------|
| HU36 | Sáu bảng SQL Server                    | Có đầy đủ sáu bảng nghiệp vụ                         | PASS    |
| HU37 | Dữ liệu mẫu                            | Dữ liệu mẫu được lưu và truy vấn                     | PASS    |
| HU38 | Khóa chính SQL Server                  | Khóa chính phù hợp với thiết kế                      | PASS    |
| HU39 | Khóa ngoại SQL Server                  | Quan hệ tham chiếu phù hợp                           | PASS    |
| HU40 | Ràng buộc dữ liệu SQL Server           | Ràng buộc hoạt động theo thiết kế                    | PASS    |
| HU41 | Đối chiếu ERD                          | Các bảng và quan hệ phù hợp với mô hình              | PASS    |
| HU42 | Chạy file SQL trên database thử nghiệm | File SQL chạy thành công trong môi trường thử nghiệm | PASS    |

Tổng số: 7. PASS: 7. FAIL: 0.

## 11. Đối chiếu Room Database, SQL Server và ERD

| Room Database   | SQL Server    | Ý nghĩa          |
|-----------------|---------------|------------------|
| users           | NGUOIDUNG     | Người dùng       |
| clothing_items  | MONDO         | Món đồ           |
| outfits         | BOPHOI        | Bộ phối          |
| outfit_clothing | CHITIETBOPHOI | Chi tiết bộ phối |
| outfit_calendar | LICHMAC       | Lịch mặc         |
| wear_history    | LICHSUMAC     | Lịch sử mặc      |

Room Database là cơ sở dữ liệu lưu trữ trực tiếp của ứng dụng Android.
SQL Server là cơ sở dữ liệu phục vụ thiết kế, đối chiếu và minh họa đồ
án, không phải máy chủ mà ứng dụng kết nối trực tiếp. Ba bảng hệ thống
android_metadata, sqlite_sequence và room_master_table không được tính
vào sáu bảng nghiệp vụ.

Ảnh minh chứng SQL Server thể hiện tám khóa ngoại. Bảng LICHMAC có thêm
trường NgayMacVN; cần đối chiếu định nghĩa trường này trong script nếu
trình bày chi tiết trong báo cáo thiết kế. Việc tương ứng sáu bảng không
đồng nghĩa hai hệ quản trị có cấu trúc vật lý giống hệt nhau.

## 12. Lỗi phát hiện và xử lý

- Số trường hợp FAIL: 0.
- Không ghi nhận lỗi cần sửa trong phạm vi 42 trường hợp đã kiểm thử.
- Chỉnh sửa mã nguồn Kotlin, Room hoặc SQL trong đợt kiểm thử: Không.
- Không phát sinh yêu cầu sửa lỗi từ kết quả kiểm thử đã cung cấp.

## 13. Tài liệu và ảnh minh chứng

Thư mục lưu ảnh: `Documentation/Testing/Huy/Screenshots/`.

| Nhóm minh chứng                                                   | Mã kiểm thử liên quan |
|-------------------------------------------------------------------|-----------------------|
| Room Database, Entity, DAO, Database Inspector và lưu trữ dữ liệu | HU01–HU13             |
| Quản lý giặt đồ                                                   | HU14–HU19             |
| Quản lý lịch mặc                                                  | HU20–HU24             |
| Phối đồ du lịch và hành lý                                        | HU25–HU29             |
| Trợ lý thời trang và thời tiết                                    | HU30–HU31             |
| Lịch sử mặc, thống kê và làm mới tủ đồ                            | HU32–HU35             |
| SQL Server, dữ liệu mẫu, khóa, ràng buộc, ERD và chạy script      | HU36–HU42             |

Ba ảnh đã được cung cấp thể hiện danh sách bảng và dữ liệu mẫu SQL
Server, danh sách khóa ngoại và danh sách bảng Room trong Database
Inspector. Tên file ảnh thực tế và đường dẫn file SQL chưa được cung
cấp; cần đối chiếu với thư mục bàn giao trước khi tạo Pull Request.
Không sử dụng tên ảnh giả định làm liên kết.

## 14. Tổng hợp kết quả

| Nhóm kiểm thử                          | Tổng số |   PASS |  FAIL |
|----------------------------------------|--------:|-------:|------:|
| Room Database và tính toàn vẹn dữ liệu |      13 |     13 |     0 |
| Quản lý giặt đồ                        |       6 |      6 |     0 |
| Quản lý lịch mặc                       |       5 |      5 |     0 |
| Phối đồ du lịch                        |       5 |      5 |     0 |
| Trợ lý thời trang và thời tiết         |       2 |      2 |     0 |
| Lịch sử mặc, thống kê và làm mới tủ đồ |       4 |      4 |     0 |
| SQL Server và ERD                      |       7 |      7 |     0 |
| **Tổng cộng**                          |  **42** | **42** | **0** |

- NOT TESTED: 0.
- N/A: 0.
- Tỷ lệ đạt: 42/42 × 100% = 100%.

## 15. Kết luận

Theo kết quả kiểm thử được xác nhận, toàn bộ 42 trường hợp đều đạt yêu
cầu trong phạm vi kiểm tra. Không cần chỉnh sửa mã nguồn hoặc SQL trong
đợt kiểm thử này. Kết quả không phải là bảo đảm ứng dụng không còn lỗi
ngoài phạm vi đã kiểm thử.

Báo cáo và ảnh minh chứng cần được đưa lên nhánh feature/huy, tạo Pull
Request vào main và được thành viên khác rà soát trước khi hợp nhất.
Issue \#4 chỉ đóng khi toàn bộ nhiệm vụ được giao đã hoàn thành.

**Người thực hiện: Huỳnh Ngọc Huy.**
