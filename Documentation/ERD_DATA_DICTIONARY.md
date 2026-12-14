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
Các tên bảng và cột tiếng Việt không dấu trong sơ đồ và hai tệp SQL là tên trình bày của mô hình quan hệ. Ứng dụng Android hiện vẫn dùng tên bảng/cột nội bộ tiếng Anh trong Room để giữ tương thích với mã nguồn Kotlin; mô hình nghiệp vụ tương ứng, nhưng kiểu dữ liệu, chỉ mục và một số quy tắc xóa khác nhau. Tên vật lý SQL chính xác được ghi dưới đây.


## Từ điển thuộc tính

PK: khóa chính; FK: khóa ngoại; NULL: cho phép thiếu giá trị. Các cột còn lại không NULL. Thời điểm là Unix epoch mili giây.

### NguoiDung — `users`

| Cột SQL | Thuộc tính Room | SQL Server | SQLite/Room | Ý nghĩa |
|---|---|---|---|---|
| Email | email | NVARCHAR(320) | TEXT | PK; định danh |
| HoTen | fullName | NVARCHAR(120) | TEXT | Họ tên |
| MatKhauDaMaHoa | passwordHash | NVARCHAR(255) | TEXT | Giá trị băm mật khẩu |
| ThoiGianTao | createdAt | BIGINT | INTEGER | Thời điểm tạo |

### MonDo — `clothing_items`

| Cột SQL | Thuộc tính Room | SQL Server | SQLite/Room | Ý nghĩa |
|---|---|---|---|---|
| MaMonDo | id | INT | INTEGER | PK tự tăng |
| EmailChuSoHuu | ownerEmail | NVARCHAR(320) | TEXT | FK NguoiDung |
| Ten | name | NVARCHAR(150) | TEXT | Tên món đồ |
| DanhMuc | category | NVARCHAR(40) | TEXT | Danh mục |
| MauSac | color | NVARCHAR(60) | TEXT | Màu sắc |
| Mua | season | NVARCHAR(60) | TEXT | Mùa |
| PhongCach | style | NVARCHAR(80) | TEXT | Phong cách |
| DuongDanAnh | imageUri | NVARCHAR(2048) | TEXT | NULL; URI ảnh |
| DangGiat | isInLaundry | BIT | INTEGER | Mặc định 0 |
| TrangThaiGiat | laundryStage | INT | INTEGER | Mặc định 0 |
| YeuThich | isFavorite | BIT | INTEGER | Mặc định 0 |
| ThoiGianTao | createdAt | BIGINT | INTEGER | Thời điểm tạo |

### BoPhoi — `outfits`

| Cột SQL | Thuộc tính Room | SQL Server | SQLite/Room | Ý nghĩa |
|---|---|---|---|---|
| MaBoPhoi | id | INT | INTEGER | PK tự tăng |
| EmailChuSoHuu | ownerEmail | NVARCHAR(320) | TEXT | FK NguoiDung |
| Ten | name | NVARCHAR(120) | TEXT | Tên bộ phối |
| ThoiGianTao | createdAt | BIGINT | INTEGER | Thời điểm tạo |
| SoLanMac | wearCount | INT | INTEGER | Mặc định 0 |
| LanMacGanNhat | lastWornAt | BIGINT | INTEGER | NULL |

### ChiTietBoPhoi — `outfit_clothing`

| Cột SQL | Thuộc tính Room | SQL Server | SQLite/Room | Ý nghĩa |
|---|---|---|---|---|
| MaBoPhoi | outfitId | INT | INTEGER | PK ghép; FK BoPhoi |
| MaMonDo | clothingId | INT | INTEGER | PK ghép; FK MonDo |

### LichMac — `outfit_calendar`

| Cột SQL | Thuộc tính Room | SQL Server | SQLite/Room | Ý nghĩa |
|---|---|---|---|---|
| MaLich | id | INT | INTEGER | PK tự tăng |
| EmailChuSoHuu | ownerEmail | NVARCHAR(320) | TEXT | FK NguoiDung |
| MaBoPhoi | outfitId | INT | INTEGER | FK BoPhoi |
| NgayDuKien | plannedDate | CHAR(10) | TEXT | yyyy-MM-dd |
| GhiChu | note | NVARCHAR(500) | TEXT | Mặc định chuỗi rỗng |

### LichSuMac — `wear_history`

| Cột SQL | Thuộc tính Room | SQL Server | SQLite/Room | Ý nghĩa |
|---|---|---|---|---|
| MaLichSu | id | INT | INTEGER | PK tự tăng |
| EmailChuSoHuu | ownerEmail | NVARCHAR(320) | TEXT | FK NguoiDung |
| MaBoPhoi | outfitId | INT | INTEGER | FK BoPhoi |
| ThoiGianMac | wornAt | BIGINT | INTEGER | Thời điểm mặc |
| GhiChu | note | NVARCHAR(500) | TEXT | Mặc định chuỗi rỗng |

## Ràng buộc và khác biệt triển khai

| Trạng thái | laundryStage | isInLaundry |
|---|---:|---:|
| Đã sạch | 0 | 0 |
| Chờ giặt | 1 | 1 |
| Đang giặt | 2 | 1 |
| Đang phơi | 3 | 1 |

Hai script SQL có CHECK kiểm tra trạng thái giặt và số lần mặc không âm. Room cập nhật hai trường giặt đồng thời qua DAO; không khẳng định có CHECK tương đương trong Room. Các giá trị mặc định Kotlin không nhất thiết là DEFAULT của SQL.

Room và script SQLite sử dụng CASCADE cho các khóa ngoại đã khai báo. SQL Server dùng NO ACTION cho ChiTietBoPhoi → MonDo, LichMac → NguoiDung và LichSuMac → NguoiDung để tránh nhiều đường xóa dây chuyền. Khi xóa món đồ có liên kết trên SQL Server cần xử lý chi tiết bộ phối trước.

Room phiên bản 3, tên cơ sở dữ liệu `smart_closet_database`. Migration 2 → 3 thêm laundryStage mặc định 0 và chuyển món đang giặt sang trạng thái 1. Không có migration 1 → 3 được khai báo trong file hiện tại.

Điểm đến, số ngày và dấu tích hành lý lưu bằng SharedPreferences theo tài khoản, không thuộc sáu bảng. Phiên đăng nhập cũng sử dụng SharedPreferences.

Nguồn đối chiếu: UserEntity.kt, ClothingItem.kt, OutfitEntity.kt, SmartClosetDatabase.kt, SmartClosetDao.kt và hai script trong Database/.
