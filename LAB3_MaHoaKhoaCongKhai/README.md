
# LAB 3 – MÃ HÓA KHÓA CÔNG KHAI

## 1. Thông tin sinh viên

- Họ và tên: Nguyễn Thị Thanh Hiền
- MSSV: 1150080092

## 2. Giới thiệu

Xây dựng ứng dụng mã hóa khóa công khai bằng Java, kết hợp giao diện Java Swing và cơ sở dữ liệu SQL Server để thực hiện mã hóa, giải mã, quản lý khóa và lưu lịch sử thao tác.

## 3. Công nghệ sử dụng

- Ngôn ngữ: Java 17
- IDE: Apache NetBeans
- Giao diện: Java Swing
- Quản lý dự án: Maven
- Cơ sở dữ liệu: Microsoft SQL Server
- Kết nối cơ sở dữ liệu: JDBC

## 4. Nội dung thực hiện

| STT | Nội dung | Chức năng |
|---|---|---|
| 1 | RSA Console | Tạo khóa RSA 2048/3072 bit, mã hóa và giải mã trên Console |
| 2 | RSA Swing | Tạo khóa, mã hóa và giải mã RSA trên giao diện |
| 3 | ECC | Tạo khóa, mã hóa, giải mã, lưu và nạp khóa |
| 4 | RSA + AES | Mã hóa và giải mã văn bản dài bằng hệ mã lai |
| 5 | Kết nối SQL Server | Thiết lập và kiểm tra kết nối cơ sở dữ liệu |
| 6 | Lịch sử thao tác | Lưu và tra cứu lịch sử mã hóa, giải mã |

## 5. Hướng dẫn chạy chương trình

1. Clone repository về máy.
2. Mở project LAB3_MaHoaKhoaCongKhai bằng NetBeans.
3. Cấu hình JDK 17 và Maven.
4. Chạy script sql/01_Tao_CSDL.sql trong SQL Server.
5. Tạo tài khoản kết nối và cấp quyền truy cập theo tài liệu LAB 3.
6. Thực hiện Clean and Build.
7. Chạy từng chương trình bằng Run File (Shift + F6).

| File | Chức năng |
|---|---|
| RSADemo.java | Kiểm thử RSA trên Console |
| frm_RSA.java | Giao diện mã hóa RSA |
| frm_ECC.java | Giao diện mã hóa ECC |
| frm_RSA_AES.java | Giao diện mã hóa lai RSA + AES |
| frm_KetNoiSQL.java | Kết nối SQL Server |
| frm_LichSu.java | Giao diện lịch sử thao tác |

## 8. Kết quả kiểm thử

- Mã hóa và giải mã RSA thành công.
- Mã hóa và giải mã ECC thành công.
- Lưu và nạp cặp khóa từ tệp.
- Mã hóa và giải mã văn bản dài bằng RSA + AES.
- Phát hiện trường hợp giải mã bằng khóa sai.
- Phát hiện bản mã bị sửa đổi bằng AES-GCM.
- Kiểm tra kết nối SQL Server.
