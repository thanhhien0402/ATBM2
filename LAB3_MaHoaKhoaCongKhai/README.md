

\# LAB 3 - MÃ HÓA KHÓA CÔNG KHAI



\## 1. Thông tin sinh viên



\- Họ và tên: Nguyễn Thị Thanh Hiền

\- MSSV: 1150080092

\- Học phần: An toàn và Bảo mật thông tin



\## 2. Công nghệ sử dụng



\- Java JDK 17

\- Apache NetBeans IDE

\- Maven

\- Java Swing

\- Microsoft SQL Server 2019

\- Microsoft JDBC Driver 12.8.1.jre11



\## 3. Nội dung thực hiện



\### Bài 3.1. Mật mã RSA - Console



\- Tạo cặp khóa RSA 2048 và 3072 bit.

\- Mã hóa và giải mã bằng RSA-OAEP với SHA-256.

\- Kiểm tra giới hạn độ dài bản rõ.

\- Kiểm tra kết quả khôi phục dữ liệu.



\### Bài 3.2. Mật mã RSA - Swing



\- Thiết kế giao diện frm\_RSA.

\- Tạo cặp khóa RSA.

\- Mã hóa và giải mã văn bản.

\- Kiểm tra trường hợp giải mã sai khóa.



\### Bài 3.3. Mật mã đường cong Elliptic (ECC)



\- Thiết kế giao diện frm\_ECC.

\- Tạo cặp khóa trên đường cong secp256r1.

\- Sử dụng ECDH, HKDF-SHA256 và AES-256-GCM.

\- Mã hóa và giải mã văn bản.

\- Lưu và nạp cặp khóa từ tệp.

\- Kiểm tra giải mã bằng khóa sai.



\### Bài 3.4. Hệ mã lai RSA + AES



\- Thiết kế giao diện frm\_RSA\_AES.

\- Sử dụng RSA-OAEP để mã hóa khóa AES.

\- Sử dụng AES-256-GCM để mã hóa dữ liệu.

\- Mã hóa và giải mã văn bản trên 1.000 ký tự.

\- Lưu và nạp cặp khóa từ tệp.

\- Kiểm tra tính toàn vẹn khi bản mã bị sửa đổi.



\### Kết nối SQL Server



\- Thiết kế giao diện frm\_KetNoiSQL.

\- Thiết kế giao diện frm\_LichSu.

\- Kiểm tra kết nối cơ sở dữ liệu.

\- Xây dựng chức năng ghi và đọc lịch sử thao tác.

\- Sử dụng PreparedStatement để phòng tránh SQL Injection.

\- Không lưu mật khẩu, khóa riêng hoặc nội dung bản rõ vào cơ sở dữ liệu.



\## 4. Cấu trúc thư mục



&#x20;   LAB3\_MaHoaKhoaCongKhai/

&#x20;   ├── src/main/java/week\_03/

&#x20;   │   ├── CryptoSupport.java

&#x20;   │   ├── FileTextIO.java

&#x20;   │   ├── DbConfig.java

&#x20;   │   ├── HistoryDao.java

&#x20;   │   ├── RSACipher.java

&#x20;   │   ├── RSADemo.java

&#x20;   │   ├── ECCCipher.java

&#x20;   │   ├── RSA\_AES\_Cipher.java

&#x20;   │   ├── frm\_RSA.java

&#x20;   │   ├── frm\_RSA.form

&#x20;   │   ├── frm\_ECC.java

&#x20;   │   ├── frm\_ECC.form

&#x20;   │   ├── frm\_RSA\_AES.java

&#x20;   │   ├── frm\_RSA\_AES.form

&#x20;   │   ├── frm\_KetNoiSQL.java

&#x20;   │   ├── frm\_KetNoiSQL.form

&#x20;   │   ├── frm\_LichSu.java

&#x20;   │   └── frm\_LichSu.form

&#x20;   ├── sql/

&#x20;   │   └── 01\_Tao\_CSDL.sql

&#x20;   ├── target/

&#x20;   ├── 1150080092\_NguyenThiThanhHien.docx

&#x20;   ├── .gitignore

&#x20;   ├── pom.xml

&#x20;   └── README.md



\## 5. Cấu hình cơ sở dữ liệu



\- Server: 127.0.0.1

\- Port: 1433

\- Database: LAB3\_MaHoaKhoaCongKhai

\- User: lab3\_user

\- Table: dbo.History



Tài khoản ứng dụng được cấp quyền SELECT và INSERT

trên bảng dbo.History.



Mật khẩu được nhập trực tiếp trên giao diện khi chạy

chương trình, không lưu trong mã nguồn.



\## 6. Hướng dẫn chạy chương trình



1\. Mở project bằng Apache NetBeans.

2\. Sử dụng JDK 17.

3\. Chạy script sql/01\_Tao\_CSDL.sql trong SQL Server.

4\. Tạo tài khoản lab3\_user và cấp quyền theo tài liệu LAB 3.

5\. Thực hiện Clean and Build project.

6\. Chọn file Java cần chạy và sử dụng Run File (Shift + F6).



Các chương trình có thể chạy:



\- RSADemo.java

\- frm\_RSA.java

\- frm\_ECC.java

\- frm\_RSA\_AES.java

\- frm\_KetNoiSQL.java



\## 7. Bảo mật thông tin



\- Không đưa mật khẩu lên GitHub.

\- Không đưa tệp chứa khóa riêng lên GitHub.

\- File 02\_Tao\_TaiKhoan\_LAB.sql được loại trừ bằng .gitignore.



\## 8. Tiến độ thực hiện



\- \[x] Chuẩn bị project Maven.

\- \[x] Xây dựng các lớp dùng chung.

\- \[x] Kết nối SQL Server.

\- \[x] RSA Console.

\- \[x] RSA Swing.

\- \[x] Mật mã ECC.

\- \[x] Hệ mã lai RSA + AES.

\- \[ ] Chữ ký số ECDSA.

\- \[ ] Menu chính.

\- \[ ] Kiểm thử tích hợp toàn bộ chương trình.



