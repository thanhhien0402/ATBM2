

\# LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI



\## 1. Giới thiệu



Project thực hành các thuật toán mã hóa đối xứng hiện đại bằng Java, xây dựng giao diện Java Swing bằng NetBeans GUI Builder và kết nối SQL Server để quản lý tài khoản, lưu lịch sử mã hóa và giải mã.



\## 2. Công nghệ sử dụng



\- Java JDK 17.0.12

\- Apache NetBeans IDE 25

\- Apache Maven

\- Java Swing

\- SQL Server

\- SQL Server Management Studio (SSMS)

\- Microsoft JDBC Driver 12.8.1.jre11

\- BouncyCastle 1.78.1



\## 3. Các thuật toán đã triển khai



| Thuật toán | Chế độ | Khóa | Định dạng bản mã |

|---|---|---|---|

| DES | CBC/PKCS5Padding | 8 byte | Base64 |

| TripleDES | CBC/PKCS5Padding | 24 byte | Base64 |

| AES | GCM/NoPadding | 256 bit | Base64 |

| RC4 | Stream Cipher | 1–256 byte | HEX |

| Twofish | CBC/PKCS7Padding | 256 bit | Base64 |



\## 4. Các chức năng đã xây dựng



\### 4.1. DES



\- Mã hóa và giải mã bằng khóa 8 byte.

\- Sinh IV ngẫu nhiên 8 byte.

\- Kiểm tra độ dài khóa.

\- Kiểm thử giải mã bằng khóa đúng và khóa sai.

\- Lưu và đọc file bản mã.



\### 4.2. TripleDES (3DES)



\- Mã hóa và giải mã bằng khóa 24 byte.

\- Sinh IV ngẫu nhiên 8 byte.

\- Kiểm tra độ dài khóa.

\- Xây dựng chức năng lưu và đọc file bản mã.



\### 4.3. AES



\- Mã hóa và giải mã AES-256-GCM.

\- Dẫn xuất khóa bằng PBKDF2 với 120.000 vòng lặp.

\- Sinh salt và nonce ngẫu nhiên.

\- Đăng ký và đăng nhập tài khoản.

\- Kiểm tra trùng tên đăng nhập.

\- Lưu mật khẩu dưới dạng băm kết hợp salt.

\- Cấp Ticket 128 bit sau khi đăng nhập thành công.

\- Yêu cầu đăng nhập trước khi mã hóa và giải mã.

\- Phát hiện bản mã bị sửa đổi.

\- Xây dựng chức năng lưu và đọc file bản mã.

\- Ghi lịch sử REGISTER, LOGIN, ENCRYPT và DECRYPT vào SQL Server.



\### 4.4. RC4



\- Triển khai thuật toán KSA và PRGA.

\- Mã hóa và giải mã bằng phép XOR.

\- Hiển thị bản mã dưới dạng HEX.

\- Kiểm tra độ dài khóa từ 1 đến 256 byte.

\- Xây dựng chức năng lưu và đọc file bản mã.

\- Kiểm thử với bộ dữ liệu chuẩn:



&#x20; - Plaintext: Plaintext

&#x20; - Key: Key

&#x20; - Ciphertext: BBF316E8D940AF0AD3



\### 4.5. Twofish



\- Mã hóa và giải mã Twofish-CBC bằng BouncyCastle.

\- Tạo khóa 256 bit từ mật khẩu bằng SHA-256.

\- Sinh IV ngẫu nhiên 16 byte.

\- Hiển thị IV dưới dạng 32 ký tự HEX.

\- Kiểm thử giải mã bằng IV đúng và IV sai.

\- Lưu file chứa IV và bản mã, không lưu khóa.

\- Xây dựng chức năng mở file và khôi phục IV, bản mã.



\## 5. Cơ sở dữ liệu



Tên cơ sở dữ liệu: LAB2\_MaHoaHienDai



\### Bảng app\_users



Lưu thông tin tài khoản đăng ký, salt, giá trị băm mật khẩu và thời điểm tạo tài khoản.



\### Bảng crypto\_history



Lưu lịch sử thao tác, bao gồm:



\- Thuật toán sử dụng.

\- Loại thao tác.

\- Tên người dùng.

\- Độ dài dữ liệu đầu vào.

\- Độ dài dữ liệu đầu ra.

\- Thời gian thực hiện.



Thông tin kết nối SQL Server được nhập trực tiếp trên giao diện, không lưu mật khẩu kết nối trong mã nguồn Java.



\## 6. Cấu trúc project



&#x20;   LAB2\_MaHoaHienDai/

&#x20;   ├── data/

&#x20;   │   ├── des\_ciphertext.txt

&#x20;   │   └── twofish\_ciphertext.txt

&#x20;   ├── sql/

&#x20;   │   ├── 01\_Tao\_CSDL.sql

&#x20;   │   ├── 02\_Tao\_Tai\_Khoan\_SQL.sql

&#x20;   │   └── 03\_Kiem\_Tra\_Du\_Lieu.sql

&#x20;   ├── src/

&#x20;   │   └── main/

&#x20;   │       └── java/

&#x20;   │           └── week\_02/

&#x20;   │               ├── CipherUtil.java

&#x20;   │               ├── FileTextIO.java

&#x20;   │               ├── DbConfig.java

&#x20;   │               ├── HistoryDao.java

&#x20;   │               ├── UserDao.java

&#x20;   │               ├── DESCipher.java

&#x20;   │               ├── TripleDESCipher.java

&#x20;   │               ├── AESCipher.java

&#x20;   │               ├── RC4Cipher.java

&#x20;   │               ├── TwofishCipher.java

&#x20;   │               ├── frm\_KetNoiSQL.java

&#x20;   │               ├── frm\_KetNoiSQL.form

&#x20;   │               ├── frm\_LichSu.java

&#x20;   │               ├── frm\_LichSu.form

&#x20;   │               ├── frm\_DES.java

&#x20;   │               ├── frm\_DES.form

&#x20;   │               ├── frm\_TripleDES.java

&#x20;   │               ├── frm\_TripleDES.form

&#x20;   │               ├── frm\_AES.java

&#x20;   │               ├── frm\_AES.form

&#x20;   │               ├── frm\_RC4.java

&#x20;   │               ├── frm\_RC4.form

&#x20;   │               ├── frm\_Twofish.java

&#x20;   │               └── frm\_Twofish.form

&#x20;   ├── pom.xml

&#x20;   └── README.md



\## 7. Hướng dẫn chạy chương trình



1\. Mở project LAB2\_MaHoaHienDai bằng NetBeans.

2\. Tải các thư viện Maven được khai báo trong pom.xml.

3\. Tạo cơ sở dữ liệu và tài khoản SQL Server.

4\. Clean and Build project.

5\. Chọn JFrame Form tương ứng với thuật toán cần sử dụng.

6\. Nhấn Shift + F6 để chạy riêng từng Form.



Đối với AES, cần kết nối SQL Server, đăng ký và đăng nhập trước khi thực hiện mã hóa hoặc giải mã.



\## 8. Kết quả thực hiện



| Nội dung | Trạng thái |

|---|---|

| Chuẩn bị môi trường Java và Maven | Hoàn thành |

| Kết nối SQL Server | Hoàn thành |

| Quản lý lịch sử thao tác | Hoàn thành |

| DES | Hoàn thành |

| TripleDES | Đã triển khai |

| AES và đăng ký, đăng nhập | Hoàn thành |

| RC4 | Hoàn thành |

| Twofish | Đã triển khai |

| Kiểm tra dữ liệu AES trong SSMS | Hoàn thành |



Kết quả kiểm tra SQL Server ghi nhận tài khoản sinhvien01 và các thao tác REGISTER, LOGIN, ENCRYPT, DECRYPT thành công.



\## 9. Lưu ý



Project được xây dựng phục vụ mục đích học tập và thực hành môn bảo mật.



DES, TripleDES và RC4 là các thuật toán đã lỗi thời, không nên sử dụng để bảo vệ dữ liệu trong các ứng dụng thực tế.



