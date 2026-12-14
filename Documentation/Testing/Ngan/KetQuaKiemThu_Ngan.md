\# BÁO CÁO KẾT QUẢ KIỂM THỬ CÁ NHÂN



\## 1. Thông tin chung



\- Tên dự án: Smart Closet V5 Premium.

\- Môn học: Lập trình trên điện thoại di động.

\- Người thực hiện: Nguyễn Vũ Hoàng Ngân.

\- Vai trò: Trưởng nhóm, phát triển và tích hợp ứng dụng.

\- Ngày kiểm thử: 14/12/2026.

\- Nhánh làm việc: feature/ngan.

\- GitHub Issue: #2.

\- Phương pháp kiểm thử: Kiểm thử thủ công.



\## 2. Môi trường kiểm thử



\- Hệ điều hành: Windows 11.

\- Công cụ phát triển: Android Studio.

\- Ngôn ngữ lập trình: Kotlin.

\- Giao diện: XML.

\- Cơ sở dữ liệu ứng dụng: Room Database.

\- Android Gradle Plugin (AGP): 9.3.0.

\- Thiết bị kiểm thử: Máy ảo Pixel 7.

\- Phiên bản Android: Android 14 (API 34).

\- Công cụ quản lý mã nguồn: Git và GitHub.



\## 3. Mục tiêu kiểm thử



\- Kiểm tra các chức năng quản lý tài khoản.

\- Kiểm tra khả năng xử lý dữ liệu nhập không hợp lệ.

\- Kiểm tra chức năng đăng nhập và đăng xuất.

\- Kiểm tra chức năng quên mật khẩu.

\- Kiểm tra khả năng điều hướng giữa các màn hình.

\- Rà soát mã nguồn Kotlin thuộc phạm vi phụ trách.

\- Đảm bảo ứng dụng hoạt động ổn định trong phạm vi kiểm thử trước khi báo cáo.



\## 4. Kết quả kiểm thử chức năng tài khoản



| Mã | Nội dung kiểm thử | Kết quả mong đợi | Kết quả |

|---|---|---|---|

| NG01 | Đăng ký thông tin hợp lệ | Tạo tài khoản thành công | PASS |

| NG02 | Đăng ký email đã tồn tại | Thông báo email đã tồn tại | PASS |

| NG03 | Đăng ký với trường bỏ trống | Yêu cầu nhập đầy đủ thông tin | PASS |

| NG04 | Đăng ký email sai định dạng | Thông báo email không hợp lệ | PASS |

| NG05 | Đăng nhập đúng tài khoản | Đăng nhập thành công | PASS |

| NG06 | Đăng nhập sai mật khẩu | Từ chối đăng nhập và thông báo lỗi | PASS |

| NG07 | Đăng nhập email không tồn tại | Từ chối đăng nhập | PASS |

| NG08 | Bỏ trống thông tin đăng nhập | Yêu cầu nhập đầy đủ thông tin | PASS |

| NG09 | Quên mật khẩu | Thực hiện được quy trình đặt lại mật khẩu | PASS |

| NG10 | Đăng nhập bằng mật khẩu mới | Đăng nhập thành công | PASS |

| NG11 | Xem thông tin tài khoản | Hiển thị thông tin tài khoản | PASS |

| NG12 | Kiểm tra cài đặt | Truy cập và sử dụng được màn hình cài đặt | PASS |

| NG13 | Đăng xuất | Kết thúc phiên đăng nhập | PASS |

| NG14 | Nhấn Back sau đăng xuất | Không truy cập lại màn hình yêu cầu đăng nhập bằng phiên cũ | PASS |

| NG15 | Đóng và mở lại ứng dụng | Ứng dụng khởi động và xử lý trạng thái phiên phù hợp | PASS |



Tổng số trường hợp: 15.



\- Thành công: 15.

\- Thất bại: 0.

\- Tỷ lệ đạt: 100%.



\## 5. Kết quả kiểm thử điều hướng



| Mã | Màn hình kiểm thử | Kết quả mong đợi | Kết quả |

|---|---|---|---|

| DH01 | Tủ đồ | Điều hướng đến màn hình tủ đồ | PASS |

| DH02 | Bộ phối | Điều hướng đến màn hình bộ phối | PASS |

| DH03 | Lịch mặc | Điều hướng đến màn hình lịch mặc | PASS |

| DH04 | Quản lý giặt đồ | Điều hướng đến màn hình quản lý giặt đồ | PASS |

| DH05 | Kế hoạch du lịch | Điều hướng đến màn hình kế hoạch du lịch | PASS |

| DH06 | Trợ lý thời trang | Điều hướng đến màn hình trợ lý thời trang | PASS |

| DH07 | Lịch sử mặc | Điều hướng đến màn hình lịch sử mặc | PASS |

| DH08 | Thống kê sử dụng | Điều hướng đến màn hình thống kê | PASS |

| DH09 | Thanh lọc tủ đồ | Điều hướng đến màn hình thanh lọc tủ đồ | PASS |

| DH10 | Tài khoản và cài đặt | Điều hướng đến màn hình tài khoản và cài đặt | PASS |



Tổng số trường hợp: 10.



\- Thành công: 10.

\- Thất bại: 0.

\- Tỷ lệ đạt: 100%.



\## 6. Kết quả rà soát mã nguồn Kotlin



\- Đã rà soát mã nguồn thuộc phạm vi nhiệm vụ cá nhân.

\- Đã kiểm tra hoạt động của các chức năng tài khoản.

\- Đã kiểm tra khả năng điều hướng giữa các màn hình.

\- Không phát hiện lỗi trong 25 trường hợp kiểm thử đã thực hiện.

\- Không chỉnh sửa mã nguồn Kotlin trong đợt kiểm thử này.

\- Giữ nguyên giao diện và cơ sở dữ liệu của ứng dụng.

\- Bổ sung tài liệu ghi nhận kết quả kiểm thử.



\## 7. Tổng hợp kết quả



| Nhóm kiểm thử | Tổng số | PASS | FAIL | Tỷ lệ đạt |

|---|---:|---:|---:|---:|

| Chức năng tài khoản | 15 | 15 | 0 | 100% |

| Điều hướng | 10 | 10 | 0 | 100% |

| Tổng cộng | 25 | 25 | 0 | 100% |



\## 8. Minh chứng kiểm thử



Ảnh minh chứng được lưu tại thư mục:



Documentation/Testing/Ngan/Screenshots/



Các ảnh minh chứng được bổ sung sau khi chụp

và đối chiếu với kết quả kiểm thử thực tế.



\## 9. Phạm vi và hạn chế



\- Kết quả được ghi nhận bằng phương pháp kiểm thử thủ công.

\- Kiểm thử được thực hiện trên máy ảo Pixel 7.

\- Kết quả PASS chỉ áp dụng cho các trường hợp đã kiểm thử.

\- Kiểm thử điều hướng không thay thế kiểm thử nghiệp vụ chi tiết.

\- Chưa đánh giá toàn diện hiệu năng và bảo mật của ứng dụng.

\- Cần tiếp tục kiểm thử tích hợp sau khi hợp nhất công việc của các thành viên.



\## 10. Kết luận



Ứng dụng Smart Closet V5 Premium đã vượt qua

25/25 trường hợp kiểm thử thuộc phạm vi nhiệm vụ

của Nguyễn Vũ Hoàng Ngân, đạt tỷ lệ 100%.



Không phát hiện lỗi trong các trường hợp đã thực hiện.

Không cần thay đổi mã nguồn Kotlin trong đợt kiểm thử này.



Kết quả kiểm thử đủ điều kiện chuyển sang giai đoạn

lưu minh chứng, kiểm duyệt tài liệu và tích hợp dự án.



Người thực hiện: Nguyễn Vũ Hoàng Ngân.



Ngày thực hiện: 14/12/2026.

