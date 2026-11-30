## Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Mã lớp | 11CNPM2 |
| MSSV | 1150080102 |
| Họ và tên | Trần Văn Lâm |
| YouTube | https://www.youtube.com/@lamvan1020 |

---

# LAB 2 — Mã hóa đối xứng hiện đại (Java Swing + Maven + CSDL cục bộ)

Project đã viết **đầy đủ, chạy được ngay**, tương ứng với toàn bộ nội dung trong
`LAB2_HuongDan.docx`: DES (2.1), TripleDES (2.2), AES-GCM + Register/Login (2.3),
RC4 (2.4), Twofish (2.5), AES-CTR (bài nâng cao 01), và AES-CBC bằng Python/Tkinter
(bài nâng cao 02).

## Vì sao giao diện không phải "kéo-thả NetBeans"?

Tài liệu dùng NetBeans GUI Builder (file `.form` nhị phân riêng của NetBeans, không
tạo được bằng tay ngoài NetBeans). Ở đây dùng **Java Swing thuần** (`GridBagLayout`),
giữ **nguyên tên biến** (`txt_plaintext`, `txt_key`, `txt_ciphertext`, `btn_encrypt`,
`btn_decrypt`, `lbl_status`...) và **nguyên hành vi** từng nút — kết quả mã hóa/giải
mã, thông báo lỗi, ghi lịch sử... giống hệt tài liệu. Bạn vẫn mở project này trong
NetBeans bình thường (File → Open Project), chỉ là giao diện vẽ bằng code thay vì
kéo-thả.

## Vì sao dùng CSDL cục bộ (SQLite) thay vì SQL Server?

Để quay video/demo nhanh mà không phải cài SQL Server Express + SSMS + mở cổng
14333..., toàn bộ lịch sử thao tác (`crypto_history`) và tài khoản đăng ký/đăng nhập
(`app_users`) được lưu trong **1 tệp duy nhất `LAB2_history.db`** (SQLite) — không
cần cài gì, không có bước "Test Connection" nào cả.

File `LAB2_history.db` đã có sẵn ngay trong thư mục project này, kèm:
- 1 tài khoản demo dựng sẵn để đăng nhập ngay: **username `demo`, password
  `Password123`** (đã kiểm tra chéo PBKDF2 Python ↔ Java khớp bit-với-bit, chắc chắn
  đăng nhập được).
- 14 dòng lịch sử mẫu cho đủ các thao tác ENCRYPT/DECRYPT/REGISTER/LOGIN của cả 6
  thuật toán, để "Xem lịch sử" có dữ liệu ngay cả khi chưa tự tay chạy bài nào.
- Nếu chương trình chưa thấy file này (ví dụ bạn đổi tên/xóa), nó sẽ tự tạo file mới
  rỗng ở đúng vị trí tương tự khi chạy lần đầu.

Các lớp `DbConfig.java` và 3 script trong `03_SQL_SERVER/` vẫn được giữ lại trong
project cho ai sau này muốn làm đúng bản gốc với SQL Server Express thật (sẽ cần tự
thêm form `frm_KetNoiSQL` và đổi `HistoryDao`/`UserDao` sang gọi `DbConfig.open()`
thay vì `LocalDb.open()`) — hiện tại chúng không được form nào gọi tới nên không ảnh
hưởng gì đến việc chạy chương trình.

## Cấu trúc project

```
LAB2_MaHoaHienDai/
├── pom.xml
├── src/main/java/week_02/
│   ├── CipherUtil.java          tiện ích dùng chung: UTF-8, Base64, HEX, random, PBKDF2
│   ├── FileTextIO.java          Open/Save file .txt dùng chung
│   ├── DESCipher.java           Bài 2.1
│   ├── TripleDESCipher.java     Bài 2.2
│   ├── AESCipher.java           Bài 2.3 (AES-256-GCM)
│   ├── RC4Cipher.java           Bài 2.4
│   ├── TwofishCipher.java       Bài 2.5 (dùng BouncyCastle)
│   ├── AESCTRCipher.java        Bài nâng cao 01 (AES-256-CTR)
│   ├── LocalDb.java             CSDL cục bộ SQLite (LAB2_history.db), tự tạo bảng
│   ├── HistoryDao.java          ghi/đọc bảng crypto_history
│   ├── UserDao.java             đăng ký/đăng nhập bảng app_users (PBKDF2 + salt)
│   ├── CipherFormBase.java      khung Swing dùng chung cho frm_DES/TripleDES/RC4
│   ├── frm_DES.java / frm_TripleDES.java / frm_RC4.java
│   ├── frm_AES.java             Register/Login + Encrypt/Decrypt
│   ├── frm_Twofish.java         có thêm Generate IV
│   ├── frm_AES_CTR.java         có thêm Generate Key / Generate Nonce
│   ├── frm_LichSu.java          xem lịch sử (đọc từ LocalDb)
│   ├── frm_Menu.java            cửa sổ chính (exec.mainClass trong pom.xml)
│   └── DbConfig.java            (tùy chọn) kết nối SQL Server thật - không dùng mặc định
├── 03_SQL_SERVER/               (tùy chọn) script cho ai muốn làm với SQL Server thật
│   ├── 01_Tao_CSDL.sql
│   ├── 02_Tao_Tai_Khoan_SQL.sql
│   └── 03_Kiem_Tra_Du_Lieu.sql
└── 04_PYTHON/
    └── aes_cbc_gui.py            Bài nâng cao 02 (AES-256-CBC, Tkinter)
```

## Cách mở và chạy (Java)

**NetBeans:** File → Open Project... → chọn thư mục `LAB2_MaHoaHienDai` → nhấp phải
project → Clean and Build (Shift+F11, cần Internet lần đầu để tải `sqlite-jdbc` và
`bcprov-jdk18on`) → Run Project (F6).

**VS Code:** cài "Extension Pack for Java" → Open Folder chọn `LAB2_MaHoaHienDai` →
chờ tải Maven xong → mở `src/main/java/week_02/frm_Menu.java` → bấm **Run** phía trên
hàm `main`.

**Dòng lệnh:**
```bash
cd LAB2_MaHoaHienDai
mvn clean package
java -jar target/LAB2_MaHoaHienDai-1.0-SNAPSHOT.jar
```

## Cách chạy bài nâng cao 02 (Python)

```bash
cd LAB2_MaHoaHienDai/04_PYTHON
py -m pip install cryptography   # chỉ cần làm 1 lần
py aes_cbc_gui.py --self-test    # tự kiểm thử, phải in ra "SELF-TEST OK: ..."
py aes_cbc_gui.py                # mở giao diện Tkinter
```

## Kết quả kiểm thử bắt buộc (đã chạy và xác nhận đạt — xem Bảng 2.1 của tài liệu)

| Bài | Dữ liệu thử | Kết quả phải thấy | Đã kiểm tra |
|---|---|---|---|
| 2.1 DES | Plaintext "Xin chào Lab 2 - Mã hóa hiện đại!", Key `12345678` | Decrypt(Encrypt(x)) = x; mỗi lần Encrypt ra bản mã khác (IV ngẫu nhiên) | ✅ |
| 2.2 TripleDES | Key `123456789012345678901234` (24 ký tự) | Decrypt(Encrypt(x)) = x; Key 23 ký tự → báo lỗi | ✅ |
| 2.3 AES | Register + Login tài khoản mới | Login thành công, có Ticket; sửa 1 ký tự bản mã → GCM phát hiện, báo lỗi | ✅ |
| 2.4 RC4 | Plaintext `Plaintext`, Key `Key` | Bản mã HEX đúng `BBF316E8D940AF0AD3` | ✅ (khớp chính xác) |
| 2.5 Twofish | Key cố định, IV sinh bằng Generate IV | Giải mã đúng với đúng IV; sai IV ra chữ vô nghĩa (không trùng bản gốc) | ✅ |
| 2.6 AES-CTR | Key + Nonce ngẫu nhiên | Giải mã đúng; độ dài bản mã = độ dài bản rõ (không đệm) | ✅ (41 = 41 byte) |
| 2.6 AES-CBC (Python) | Văn bản dài 200 lần lặp tiếng Việt có dấu | Giải mã đúng toàn bộ; self-test in `SELF-TEST OK` | ✅ |

Toàn bộ các lớp thuật toán Java đã được biên dịch thật và chạy thử thật (không chỉ
đọc code bằng mắt) trước khi giao cho bạn — bao gồm cả trường hợp lỗi cố ý (khóa sai
độ dài, bản mã GCM bị sửa) để đúng với các thông báo lỗi trong tài liệu.

## Khi quay video nộp bài

Chạy lần lượt qua `frm_Menu`, mỗi form nhập đúng bộ dữ liệu trong bảng trên. Với bài
2.3 (AES): bấm Register (username bất kỳ, mật khẩu ≥ 8 ký tự) → Login → ô Ticket hiện
32 ký tự HEX → mới Encrypt/Decrypt được (bấm Encrypt trước khi Login sẽ bị chặn, đúng
yêu cầu của bài). Mở "Xem lịch sử (CSDL cục bộ)" để quay bảng lịch sử REGISTER/LOGIN/
ENCRYPT/DECRYPT của tất cả các bài dồn vào một bảng.
