/* ================================================================
   TU DO THONG MINH - CO SO DU LIEU SQL SERVER
   Toan bo ten bang, cot va ghi chu duoc trinh bay bang tieng Viet khong dau
   de tranh loi tuong thich khi thuc thi tren cac cong cu SQL pho bien.
   ================================================================ */
IF DB_ID(N'TuDoThongMinh') IS NULL CREATE DATABASE TuDoThongMinh;
GO
USE TuDoThongMinh;
GO
CREATE TABLE dbo.NguoiDung (
    Email NVARCHAR(320) NOT NULL PRIMARY KEY,
    HoTen NVARCHAR(120) NOT NULL,
    MatKhauDaMaHoa NVARCHAR(255) NOT NULL,
    ThoiGianTao BIGINT NOT NULL
);
CREATE TABLE dbo.MonDo (
    MaMonDo INT IDENTITY(1,1) PRIMARY KEY,
    EmailChuSoHuu NVARCHAR(320) NOT NULL,
    Ten NVARCHAR(150) NOT NULL,
    DanhMuc NVARCHAR(40) NOT NULL,
    MauSac NVARCHAR(60) NOT NULL,
    Mua NVARCHAR(60) NOT NULL,
    PhongCach NVARCHAR(80) NOT NULL,
    DuongDanAnh NVARCHAR(2048) NULL,
    DangGiat BIT NOT NULL DEFAULT(0),
TrangThaiGiat INT NOT NULL DEFAULT(0)
    CHECK (TrangThaiGiat BETWEEN 0 AND 3),
    YeuThich BIT NOT NULL DEFAULT(0),
    ThoiGianTao BIGINT NOT NULL,
	CONSTRAINT CK_MonDo_TrangThaiGiat CHECK (
    (DangGiat = 0 AND TrangThaiGiat = 0)
    OR
    (DangGiat = 1 AND TrangThaiGiat BETWEEN 1 AND 3)
),
    CONSTRAINT FK_MonDo_NguoiDung FOREIGN KEY (EmailChuSoHuu) REFERENCES dbo.NguoiDung(Email) ON DELETE CASCADE
);
CREATE TABLE dbo.BoPhoi (
    MaBoPhoi INT IDENTITY(1,1) PRIMARY KEY,
    EmailChuSoHuu NVARCHAR(320) NOT NULL,
    Ten NVARCHAR(120) NOT NULL,
    ThoiGianTao BIGINT NOT NULL,
    SoLanMac INT NOT NULL DEFAULT(0) CHECK (SoLanMac >= 0),
    LanMacGanNhat BIGINT NULL,
    CONSTRAINT FK_BoPhoi_NguoiDung FOREIGN KEY (EmailChuSoHuu) REFERENCES dbo.NguoiDung(Email) ON DELETE CASCADE
);
CREATE TABLE dbo.ChiTietBoPhoi (
    MaBoPhoi INT NOT NULL,
    MaMonDo INT NOT NULL,
    CONSTRAINT PK_ChiTietBoPhoi PRIMARY KEY (MaBoPhoi, MaMonDo),
    CONSTRAINT FK_ChiTiet_BoPhoi FOREIGN KEY (MaBoPhoi) REFERENCES dbo.BoPhoi(MaBoPhoi) ON DELETE CASCADE,
    CONSTRAINT FK_ChiTiet_MonDo FOREIGN KEY (MaMonDo) REFERENCES dbo.MonDo(MaMonDo) ON DELETE NO ACTION
);
CREATE TABLE dbo.LichMac (
    MaLich INT IDENTITY(1,1) PRIMARY KEY,
    EmailChuSoHuu NVARCHAR(320) NOT NULL,
    MaBoPhoi INT NOT NULL,
    NgayDuKien CHAR(10) NOT NULL,
    GhiChu NVARCHAR(500) NOT NULL DEFAULT(N''),
    CONSTRAINT FK_LichMac_NguoiDung FOREIGN KEY (EmailChuSoHuu) REFERENCES dbo.NguoiDung(Email) ON DELETE NO ACTION,
    CONSTRAINT FK_LichMac_BoPhoi FOREIGN KEY (MaBoPhoi) REFERENCES dbo.BoPhoi(MaBoPhoi) ON DELETE CASCADE
);
CREATE TABLE dbo.LichSuMac (
    MaLichSu INT IDENTITY(1,1) PRIMARY KEY,
    EmailChuSoHuu NVARCHAR(320) NOT NULL,
    MaBoPhoi INT NOT NULL,
    ThoiGianMac BIGINT NOT NULL,
    GhiChu NVARCHAR(500) NOT NULL DEFAULT(N''),
    CONSTRAINT FK_LichSu_NguoiDung FOREIGN KEY (EmailChuSoHuu) REFERENCES dbo.NguoiDung(Email) ON DELETE NO ACTION,
    CONSTRAINT FK_LichSu_BoPhoi FOREIGN KEY (MaBoPhoi) REFERENCES dbo.BoPhoi(MaBoPhoi) ON DELETE CASCADE
);
CREATE INDEX IX_MonDo_Email_DanhMuc ON dbo.MonDo(EmailChuSoHuu,DanhMuc);
CREATE INDEX IX_MonDo_Email_YeuThich ON dbo.MonDo(EmailChuSoHuu,YeuThich);
CREATE INDEX IX_BoPhoi_Email_ThoiGian ON dbo.BoPhoi(EmailChuSoHuu,ThoiGianTao DESC);
CREATE INDEX IX_LichMac_Email_Ngay ON dbo.LichMac(EmailChuSoHuu,NgayDuKien);
CREATE INDEX IX_LichSuMac_Email_ThoiGian ON dbo.LichSuMac(EmailChuSoHuu,ThoiGianMac DESC);
GO
/* Du lieu mau: tai khoan demo co mat khau SmartCloset123.
   Trong ung dung, mat khau duoc bam va luu cuc bo; khong luu mat khau ro. */
INSERT INTO dbo.NguoiDung(Email,HoTen,MatKhauDaMaHoa,ThoiGianTao)
VALUES(N'demo@smartcloset.app',N'Tài khoản trải nghiệm',N'pbkdf2-sha256$120000$AAECAwQFBgcICQoLDA0ODw==$5vzbt9wkmJM1JvBi9lslFWgnabwVu8o6FZz0jrtSGWw=',DATEDIFF_BIG(MILLISECOND,'1970-01-01',SYSUTCDATETIME()));
DECLARE @T BIGINT=DATEDIFF_BIG(MILLISECOND,'1970-01-01',SYSUTCDATETIME());
INSERT INTO dbo.MonDo(EmailChuSoHuu,Ten,DanhMuc,MauSac,Mua,PhongCach,DuongDanAnh,DangGiat,YeuThich,ThoiGianTao) VALUES
(N'demo@smartcloset.app',N'Áo sơ mi lụa',N'Áo',N'Trắng kem',N'Xuân / Hè',N'Thanh lịch',NULL,0,1,@T),
(N'demo@smartcloset.app',N'Áo cardigan hồng phấn',N'Áo',N'Hồng phấn',N'Thu / Đông',N'Nữ tính',NULL,0,0,@T),
(N'demo@smartcloset.app',N'Quần âu màu be',N'Quần / Váy',N'Màu be',N'Quanh năm',N'Công sở',NULL,0,0,@T),
(N'demo@smartcloset.app',N'Chân váy midi',N'Quần / Váy',N'Trắng ngà',N'Xuân / Hè',N'Nữ tính',NULL,0,0,@T),
(N'demo@smartcloset.app',N'Giày bệt',N'Giày',N'Màu nude',N'Quanh năm',N'Tối giản',NULL,0,1,@T),
(N'demo@smartcloset.app',N'Túi mini',N'Túi',N'Màu kem',N'Quanh năm',N'Thanh lịch',NULL,0,0,@T);
INSERT INTO dbo.BoPhoi(EmailChuSoHuu,Ten,ThoiGianTao,SoLanMac,LanMacGanNhat)
VALUES(N'demo@smartcloset.app',N'Phong cách công sở nhẹ nhàng',@T,0,NULL);
DECLARE @B INT=SCOPE_IDENTITY();
INSERT INTO dbo.ChiTietBoPhoi(MaBoPhoi,MaMonDo)
SELECT @B,MaMonDo FROM dbo.MonDo WHERE EmailChuSoHuu=N'demo@smartcloset.app' AND Ten IN (N'Áo sơ mi lụa',N'Quần âu màu be',N'Giày bệt');
GO
/* Truy van kiem tra du lieu */
SELECT * FROM dbo.NguoiDung;
SELECT DanhMuc,COUNT(*) AS SoLuong FROM dbo.MonDo GROUP BY DanhMuc;
SELECT * FROM dbo.BoPhoi WHERE EmailChuSoHuu=N'demo@smartcloset.app';
