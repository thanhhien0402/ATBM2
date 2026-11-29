
# LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI

## 1. Giới thiệu

Project thực hành các thuật toán mã hóa đối xứng hiện đại bằng Java, sử dụng Java Swing để xây dựng giao diện và SQL Server để quản lý tài khoản, lưu lịch sử mã hóa và giải mã.

## 2. Công nghệ sử dụng

- Java JDK 17
- Apache NetBeans IDE 25
- Apache Maven
- Java Swing
- Microsoft SQL Server
- SQL Server Management Studio (SSMS)
- Microsoft JDBC Driver 12.8.1.jre11
- BouncyCastle 1.78.1

## 3. Nội dung thực hiện

### Bài 2.1. DES

- Mã hóa và giải mã DES-CBC.
- Sử dụng khóa 8 byte và IV ngẫu nhiên.
- Kiểm tra độ dài khóa.
- Lưu và mở file bản mã.

### Bài 2.2. TripleDES (3DES)

- Mã hóa và giải mã TripleDES-CBC.
- Sử dụng khóa 24 byte và IV ngẫu nhiên.
- Kiểm tra độ dài khóa.
- Lưu và mở file bản mã.

### Bài 2.3. AES

- Mã hóa và giải mã AES-256-GCM.
- Dẫn xuất khóa bằng PBKDF2.
- Sinh salt và nonce ngẫu nhiên.
- Đăng ký và đăng nhập tài khoản.
- Kiểm tra trùng tên đăng nhập.
- Cấp Ticket sau khi đăng nhập thành công.
- Kiểm soát quyền sử dụng chức năng mã hóa và giải mã.
- Phát hiện bản mã bị thay đổi.
- Lưu và mở file bản mã.
- Ghi lịch sử thao tác vào SQL Server.

### Bài 2.4. RC4

- Triển khai thuật toán KSA và PRGA.
- Mã hóa và giải mã bằng phép XOR.
- Hiển thị bản mã dưới dạng HEX.
- Lưu và mở file bản mã.
- Kiểm thử với bộ dữ liệu chuẩn:
  - Plaintext: Plaintext
  - Key: Key
  - Ciphertext: BBF316E8D940AF0AD3

### Bài 2.5. Twofish

- Mã hóa và giải mã Twofish-CBC bằng BouncyCastle.
- Dẫn xuất khóa 256 bit bằng SHA-256.
- Sinh IV ngẫu nhiên 16 byte.
- Kiểm thử giải mã với IV đúng và IV sai.
- Lưu file chứa IV và bản mã, không lưu khóa.
- Xây dựng chức năng mở file bản mã.

## 4. Các thuật toán sử dụng

| Thuật toán | Chế độ | Độ dài khóa | Bản mã |
|---|---|---|---|
| DES | CBC | 8 byte | Base64 |
| TripleDES | CBC | 24 byte | Base64 |
| AES | GCM | 256 bit | Base64 |
| RC4 | Stream Cipher | 1–256 byte | HEX |
| Twofish | CBC | 256 bit | Base64 |

## 5. Cơ sở dữ liệu

Cơ sở dữ liệu: `LAB2_MaHoaHienDai`

| Bảng | Chức năng |
|---|---|
| app_users | Quản lý tài khoản, salt và giá trị băm mật khẩu |
| crypto_history | Lưu lịch sử các thao tác của chương trình |

Các chức năng đã xây dựng:

- Kết nối và kiểm tra kết nối SQL Server.
- Đăng ký, đăng nhập tài khoản.
- Lưu lịch sử đăng ký, đăng nhập, mã hóa và giải mã.
- Hiển thị và làm mới danh sách lịch sử thao tác.


## 6. Kết quả thực hiện

| Nội dung | Trạng thái |
|---|---|
| Kết nối SQL Server | Hoàn thành |
| Quản lý tài khoản | Hoàn thành |
| Quản lý lịch sử thao tác | Hoàn thành |
| DES | Hoàn thành |
| TripleDES | Đã triển khai |
| AES | Hoàn thành |
| RC4 | Hoàn thành |
| Twofish | Đã triển khai |

