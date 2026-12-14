# SMART CLOSET V5 PREMIUM

## Ứng dụng quản lý tủ đồ thông minh

![Platform](https://img.shields.io/badge/Platform-Android-brightgreen)
![Language](https://img.shields.io/badge/Language-Kotlin-purple)
![Database](https://img.shields.io/badge/Database-Room%20SQLite-blue)
![Version](https://img.shields.io/badge/Version-V5%20Premium-pink)
![Build](https://img.shields.io/badge/Build-Success-success)

---

## 1. Giới thiệu dự án

Smart Closet V5 Premium là ứng dụng quản lý tủ đồ thông minh trên nền tảng Android, được xây dựng nhằm hỗ trợ người dùng quản lý trang phục, tạo bộ phối, lập lịch mặc đồ và hình thành thói quen sử dụng trang phục hiệu quả.

Ứng dụng kết hợp giao diện hiện đại, nữ tính với các tiện ích quản lý tủ đồ, tư vấn phong cách, lập kế hoạch trang phục du lịch và theo dõi tần suất sử dụng quần áo.

- Học phần: Lập trình trên điện thoại di động.
- Trường: Trường Đại học Sư phạm Kỹ thuật – Đại học Đà Nẵng.
- Phiên bản: Smart Closet V5 Premium.
- Nền tảng: Android.

## 2. Thành viên nhóm

| STT | Thành viên |
|---|---|
| 1 | Nguyễn Vũ Hoàng Ngân |
| 2 | Thảo |
| 3 | Huy |

Nhóm sử dụng Git và GitHub để quản lý mã nguồn, phân chia nhiệm vụ, kiểm thử, đánh giá và hợp nhất công việc của các thành viên.

## 3. Mục tiêu dự án

- Số hóa tủ đồ cá nhân.
- Hỗ trợ quản lý và tìm kiếm trang phục.
- Hỗ trợ tạo và lưu trữ các bộ phối.
- Quản lý lịch mặc đồ và tình trạng giặt đồ.
- Hỗ trợ lựa chọn trang phục khi đi du lịch.
- Theo dõi lịch sử và tần suất sử dụng trang phục.
- Hỗ trợ người dùng xây dựng phong cách cá nhân.
- Vận dụng kiến thức lập trình Android và cơ sở dữ liệu vào thực tế.

## 4. Các chức năng chính

| STT | Chức năng | Mô tả |
|---|---|---|
| 1 | Quản lý tài khoản | Đăng ký, đăng nhập và quản lý thông tin cá nhân |
| 2 | Quản lý tủ đồ | Thêm, chỉnh sửa, xóa và phân loại trang phục |
| 3 | Quản lý bộ phối | Kết hợp nhiều món đồ thành một bộ trang phục |
| 4 | Quản lý lịch mặc | Lập kế hoạch sử dụng bộ phối theo ngày |
| 5 | Quản lý giặt đồ | Theo dõi và cập nhật tình trạng giặt của trang phục |
| 6 | Cảnh báo lịch mặc | Cảnh báo khi trang phục được chọn đang trong quá trình giặt |
| 7 | Trợ lý phong cách | Tư vấn phối màu, trang phục và phong cách theo quy tắc |
| 8 | Phối đồ du lịch | Gợi ý trang phục theo số ngày của chuyến đi |
| 9 | Thông tin thời tiết | Lấy thông tin nhiệt độ hiện tại thông qua Open-Meteo |
| 10 | Checklist hành lý | Tổng hợp danh sách trang phục cần chuẩn bị |
| 11 | Nhật ký mặc | Ghi nhận lịch sử sử dụng bộ phối |
| 12 | Thống kê sử dụng | Theo dõi số lần mặc của từng món đồ |
| 13 | Sắp xếp tủ đồ | Hỗ trợ quản lý và sắp xếp trang phục |
| 14 | Cài đặt | Quản lý các thiết lập của ứng dụng |

## 5. Công nghệ sử dụng

| Công nghệ | Vai trò |
|---|---|
| Kotlin | Ngôn ngữ lập trình chính |
| XML | Xây dựng giao diện Android |
| Android Studio | Môi trường phát triển ứng dụng |
| Android SDK | Bộ công cụ phát triển Android |
| Room Database | Quản lý dữ liệu cục bộ |
| SQLite | Hệ quản trị cơ sở dữ liệu trên thiết bị |
| KSP | Xử lý mã nguồn và annotation phục vụ Room |
| Gradle | Quản lý quá trình biên dịch và đóng gói |
| Open-Meteo API | Cung cấp thông tin thời tiết trực tuyến |
| SQL Server | Minh họa thiết kế và truy vấn cơ sở dữ liệu |
| Draw.io (diagrams.net) | Công cụ mô hình hóa hệ thống |
| Git | Quản lý phiên bản mã nguồn |
| GitHub | Quản lý dự án và cộng tác nhóm |

## 6. Kiến trúc tổng quan

Ứng dụng được tổ chức theo các nhóm thành phần chức năng:

- Giao diện người dùng: các màn hình Android và tài nguyên XML.
- Xử lý nghiệp vụ: quản lý tài khoản, tủ đồ, bộ phối, lịch mặc, giặt đồ và thống kê.
- Lưu trữ dữ liệu: Room Database và SQLite.
- Dịch vụ bên ngoài: Open-Meteo API phục vụ chức năng thời tiết.

Luồng hoạt động tổng quát:

```mermaid
flowchart TD
    A[Người dùng] --> B[Giao diện Android]
    B --> C[Xử lý nghiệp vụ Kotlin]
    C --> D[Room Database]
    D --> E[(SQLite)]
    C --> F[Open-Meteo API]
    F --> C
    C --> B
```

Ứng dụng lưu trữ dữ liệu nghiệp vụ cục bộ trên thiết bị. Kết nối Internet được sử dụng khi truy xuất thông tin thời tiết.

## 7. Cấu trúc thư mục dự án

```text
SmartCloset/
├── app/
│   └── src/main/
│       ├── java/
│       ├── res/
│       └── AndroidManifest.xml
├── Database/
│   ├── SmartCloset_Room_SQLite.sql
│   └── SmartCloset_SQLServer.sql
├── Documentation/
│   ├── Testing/
│   │   └── Integration/
│   │       ├── Screenshots/
│   │       └── KetQuaKiemThuTichHop.md
│   ├── Bao_Cao_Hoan_Thien_Tu_Do_Thong_Minh.docx
│   ├── ERD_DATA_DICTIONARY.md
│   ├── SQL_GUIDE.md
│   ├── TEST_CASES.md
│   └── USE_CASE_SPEC.md
├── StarUML/
├── gradle/
├── gradlew
├── gradlew.bat
├── README.md
└── README_SMARTCLOSET_V3.md
```

## 8. Thiết kế hệ thống và cơ sở dữ liệu

### 8.1. Sơ đồ Use Case

Sơ đồ mô tả các chức năng và sự tương tác giữa người dùng với hệ thống.

![Use Case - Tai khoan va tu do](DrawIO/SmartCloset_UseCase_TaiKhoan_TuDo.png)

![Use Case - Phoi do va du lich](DrawIO/SmartCloset_UseCase_PhoiDo_DuLich.png)

Tài liệu liên quan:

- [File Use Case Draw.io](DrawIO/SmartCloset_V5_Diagrams.drawio)
- [Đặc tả ca sử dụng](Documentation/USE_CASE_SPEC.md)

### 8.2. Sơ đồ ERD

Sơ đồ thực thể – liên kết mô tả cấu trúc dữ liệu và các mối quan hệ trong hệ thống.

![ERD](DrawIO/SmartCloset_ERD.png)

Các nhóm dữ liệu nghiệp vụ chính:

- Người dùng.
- Món đồ.
- Bộ phối.
- Chi tiết bộ phối.
- Lịch mặc.
- Lịch sử mặc.

Tài liệu liên quan:

- [File ERD Draw.io](DrawIO/SmartCloset_V5_Diagrams.drawio)
- [Từ điển dữ liệu](Documentation/ERD_DATA_DICTIONARY.md)

### 8.3. Tập lệnh SQL

| Tài liệu | Nội dung |
|---|---|
| [SQLite](Database/SmartCloset_Room_SQLite.sql) | Tập lệnh minh họa cơ sở dữ liệu SQLite |
| [SQL Server](Database/SmartCloset_SQLServer.sql) | Tập lệnh triển khai cơ sở dữ liệu trên SQL Server |
| [Hướng dẫn SQL](Documentation/SQL_GUIDE.md) | Hướng dẫn sử dụng tập lệnh SQL |

Lưu ý: Ứng dụng Android sử dụng Room Database và SQLite để lưu trữ dữ liệu. Tập lệnh SQL Server phục vụ mục đích học tập, minh họa thiết kế và truy vấn cơ sở dữ liệu, không phải máy chủ mà ứng dụng kết nối trực tiếp.

## 9. Hướng dẫn cài đặt và chạy ứng dụng

### 9.1. Yêu cầu môi trường

- Android Studio.
- Android SDK 37 (compileSdk và targetSdk); thiết bị Android API 24 trở lên.
- Gradle Wrapper 9.6.0; Android Gradle Plugin 9.3.0; cấu hình Gradle daemon yêu cầu Java 25. Java source/target compatibility 11. Room 2.8.4, KSP 2.3.4.
- Thiết bị Android hoặc Android Emulator.
- Kết nối Internet khi tải thư viện lần đầu hoặc sử dụng chức năng thời tiết.

### 9.2. Tải mã nguồn

```bash
git clone https://github.com/nganngoc97204-coder/SmartCloset.git
cd SmartCloset
```

### 9.3. Mở dự án

1. Khởi động Android Studio.
2. Chọn Open.
3. Chọn thư mục dự án vừa tải hoặc giải nén.
4. Chờ Gradle đồng bộ các thư viện.
5. Khởi động Android Emulator hoặc kết nối điện thoại Android.
6. Nhấn Run để cài đặt và chạy ứng dụng.

### 9.4. Biên dịch bằng Terminal

Trên Windows, mở Terminal tại thư mục gốc của dự án và thực hiện:

```powershell
.\gradlew.bat clean
.\gradlew.bat assembleDebug
```

Khi quá trình biên dịch thành công, Terminal hiển thị:

```text
BUILD SUCCESSFUL
```

File APK được tạo tại:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Để tạo AAB debug, chạy `.\gradlew.bat bundleDebug`; đầu ra `app/build/outputs/bundle/debug/app-debug.aab`. APK debug dùng cài thử; AAB debug không phải bản phát hành Play Store.

### 9.5. Tài khoản trải nghiệm

Người dùng có thể đăng ký tài khoản mới trực tiếp trên ứng dụng để trải nghiệm các chức năng.

## 10. Hình ảnh giao diện và minh chứng

### 10.1. Trang chủ

![Trang chủ](Documentation/Testing/Integration/Screenshots/kh%E1%BB%9Fi%20%C4%91%E1%BB%99ng%20l%E1%BA%A1i%20-%20trang%20ch%E1%BB%A7.png)

### 10.2. Trợ lý phong cách

![Trợ lý phong cách](Documentation/Testing/Integration/Screenshots/AI.png)

### 10.3. Phối đồ du lịch và hành lý

![Kế hoạch du lịch](Documentation/Testing/Integration/Screenshots/k%E1%BA%BF%20ho%E1%BA%A1ch%20v%C3%A0%20h%C3%A0nh%20l%C3%BD%20.png)

### 10.4. Nhật ký mặc và thống kê

![Thống kê](Documentation/Testing/Integration/Screenshots/l%E1%BB%8Bch%20s%E1%BB%AD%20m%E1%BA%B7c%20l%E1%BA%A7n%20hai.png)

### 10.5. Xử lý khi mất kết nối mạng

![Mất kết nối mạng](Documentation/Testing/Integration/Screenshots/Khi%20m%E1%BA%A5t%20k%E1%BA%BFt%20n%E1%BB%91i%20m%E1%BA%A1ng.png)

[Xem toàn bộ ảnh minh chứng](Documentation/Testing/Integration/Screenshots/)

## 11. Kiểm thử ứng dụng

### 11.1. Kiểm thử biên dịch

Kết quả kiểm thử ngày 14/12/2026:

| Nội dung | Kết quả |
|---|---|
| Gradle Clean | Thành công |
| Assemble Debug | Thành công |
| Tạo file APK | Thành công |
| Khởi chạy ứng dụng trên Emulator | Thành công |

![Build thành công](Documentation/Testing/Integration/Screenshots/01_Clean_Build_ThanhCong.png)

### 11.2. Kiểm thử tích hợp

Các nội dung kiểm thử bao gồm:

- Tài khoản và dữ liệu người dùng.
- Tủ đồ và tạo bộ phối.
- Tủ đồ và quản lý giặt đồ.
- Bộ phối, lịch mặc và cảnh báo.
- Trợ lý phong cách.
- Phối đồ du lịch và thời tiết.
- Xử lý khi mất kết nối mạng.
- Nhật ký mặc và thống kê tần suất sử dụng.
- Duy trì dữ liệu sau khi khởi động lại ứng dụng.

Kết quả kiểm thử và các hạn chế được trình bày chi tiết trong báo cáo kiểm thử tích hợp.

Tài liệu:

- [Kịch bản kiểm thử](Documentation/TEST_CASES.md)
- [Báo cáo kiểm thử tích hợp](Documentation/Testing/Integration/KetQuaKiemThuTichHop.md)
- [22 ảnh minh chứng](Documentation/Testing/Integration/Screenshots/)

## 12. Quy trình làm việc nhóm

Nhóm sử dụng GitHub để quản lý quá trình phát triển dự án.

### 12.1. Các nhánh làm việc

| Nhánh | Mục đích |
|---|---|
| main | Quản lý phiên bản chính |
| feature/ngan | Công việc của thành viên Ngân |
| feature/thao | Công việc của thành viên Thảo |
| feature/huy | Công việc của thành viên Huy |
| feature/integration-testing | Kiểm thử tích hợp và hoàn thiện tài liệu |

### 12.2. Quy trình phát triển

```mermaid
flowchart TD
    A[Phân công nhiệm vụ] --> B[Tạo GitHub Issue]
    B --> C[Phát triển trên nhánh riêng]
    C --> D[Kiểm thử chức năng]
    D --> E[Commit và Push]
    E --> F[Tạo Pull Request]
    F --> G[Review và Approve]
    G --> H[Merge vào main]
    H --> I[Kiểm thử tích hợp]
    I --> J[Hoàn thiện sản phẩm]
```

Nhóm thực hiện phân chia nhiệm vụ, quản lý thay đổi mã nguồn, kiểm tra công việc của từng thành viên và kiểm thử tích hợp trước khi hoàn thiện sản phẩm.

## 13. Hạn chế và hướng phát triển

### 13.1. Hạn chế hiện tại

- Trợ lý phong cách hoạt động chủ yếu dựa trên quy tắc và từ khóa, chưa tích hợp mô hình AI tạo sinh.
- Khả năng nhận diện câu hỏi tiếng Việt không dấu còn hạn chế.
- Chức năng thời tiết sử dụng thông tin nhiệt độ hiện tại, chưa phải dự báo chi tiết theo từng ngày.
- Chất lượng gợi ý bộ phối phụ thuộc vào số lượng và đặc điểm trang phục trong tủ đồ.
- Khi không có kết nối mạng, chức năng thời tiết chuyển sang gợi ý trung tính.
- Dữ liệu được lưu trữ cục bộ, chưa hỗ trợ đồng bộ đa thiết bị.
- Đặt lại mật khẩu cục bộ không xác minh danh tính; chưa phù hợp triển khai thực tế.
- Checklist hành lý lưu trong SharedPreferences theo tài khoản.

### 13.2. Hướng phát triển

- Tích hợp AI để nâng cao khả năng tư vấn phong cách.
- Cải thiện xử lý ngôn ngữ tự nhiên tiếng Việt.
- Tích hợp dự báo thời tiết theo từng ngày.
- Nâng cao thuật toán gợi ý và đa dạng hóa bộ phối.
- Bổ sung biểu đồ thống kê trực quan.
- Phát triển chức năng sao lưu và đồng bộ dữ liệu.
- Cải thiện trải nghiệm người dùng và tính nhất quán của giao diện.

## 14. Tài liệu dự án

| STT | Tài liệu |
|---|---|
| 1 | [Báo cáo hoàn thiện dự án](Documentation/Bao_Cao_Hoan_Thien_Tu_Do_Thong_Minh.docx) |
| 2 | [Đặc tả Use Case](Documentation/USE_CASE_SPEC.md) |
| 3 | [Từ điển dữ liệu ERD](Documentation/ERD_DATA_DICTIONARY.md) |
| 4 | [Hướng dẫn SQL](Documentation/SQL_GUIDE.md) |
| 5 | [Kịch bản kiểm thử](Documentation/TEST_CASES.md) |
| 6 | [Báo cáo kiểm thử tích hợp](Documentation/Testing/Integration/KetQuaKiemThuTichHop.md) |
| 7 | [Ảnh minh chứng kiểm thử](Documentation/Testing/Integration/Screenshots/) |
| 8 | [Draw.io - V5 Premium](DrawIO/) |
| 9 | [Thư mục cơ sở dữ liệu](Database/) |
| 10 | [README phiên bản trước](README_SMARTCLOSET_V3.md) |

## 15. Kết luận

Smart Closet V5 Premium là sản phẩm vận dụng kiến thức lập trình Android, thiết kế giao diện, cơ sở dữ liệu, quản lý mã nguồn và kiểm thử phần mềm vào bài toán quản lý tủ đồ cá nhân.

Dự án hướng đến việc hỗ trợ người dùng quản lý trang phục khoa học, tiết kiệm thời gian lựa chọn bộ phối và nâng cao trải nghiệm xây dựng phong cách cá nhân.

---

**SMART CLOSET V5 PREMIUM**

*Mặc đẹp, theo cách của bạn.*

Dự án học phần Lập trình trên điện thoại di động – 2026.


---

## Bao cao do an V5 Premium

| Tai lieu | Lien ket |
|---|---|
| Bao cao Word | DOCX (pending final review) |
| Bao cao PDF | PDF (pending final review) |
| So do thiet ke | [Draw.io](DrawIO/SmartCloset_V5_Diagrams.drawio) |
| Dac ta Use Case | [Use Case](Documentation/USE_CASE_SPEC.md) |
| Tu dien du lieu | [ERD](Documentation/ERD_DATA_DICTIONARY.md) |
| Kich ban kiem thu | [Test Cases](Documentation/TEST_CASES.md) |
| Huong dan SQL | [SQL Guide](Documentation/SQL_GUIDE.md) |

## Huong dan cai dat chi tiet

- [Huong dan cai dat](Documentation/HUONG_DAN_CAI_DAT.md)
