## Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Mã lớp | 11CNPM2 |
| MSSV | 1150080102 |
| Họ và tên | Trần Văn Lâm |
| YouTube | https://www.youtube.com/@lamvan1020 |

---

# LAB 3 — Mã hóa khóa công khai (Java Swing + Maven + CSDL cục bộ)

Project đã viết **đầy đủ, chạy được ngay**, tương ứng với toàn bộ nội dung trong
`LAB3_HuongDan.pdf`: RSA console (3.1), RSA Swing (3.2), ECC/ECIES (3.3), hệ mã lai
RSA+AES (3.4), chữ ký số ECDSA (3.5).

## Vì sao giao diện không phải "kéo-thả NetBeans"?

Tài liệu dùng NetBeans GUI Builder (file `.form` nhị phân riêng của NetBeans, không
tạo được bằng tay ngoài NetBeans). Ở đây dùng **Java Swing thuần** (`GridBagLayout`),
giữ **nguyên tên biến** (`txt_plaintext`, `txt_public`, `btn_generate`, `lbl_status`,
`lbl_result`...) và **nguyên hành vi** từng nút — kết quả mã hóa/giải mã/ký/xác minh,
thông báo lỗi, ghi lịch sử... giống hệt tài liệu. Vẫn mở được bằng NetBeans (File →
Open Project), chỉ là giao diện vẽ bằng code thay vì kéo-thả.

## Vì sao dùng CSDL cục bộ (SQLite) thay vì SQL Server?

Để quay video/demo nhanh mà không phải cài SQL Server Express + SSMS + mở cổng
14333..., toàn bộ lịch sử thao tác được lưu trong **1 tệp duy nhất
`LAB3_history.db`** (SQLite) — không cần cài gì, không có bước "Test Connection".

File `LAB3_history.db` đã có sẵn ngay trong thư mục project này, kèm 8 dòng lịch sử
mẫu cho đủ RSA/ECC/RSA-AES/ECDSA (giống dữ liệu minh họa ở Hình 3.4 của tài liệu), để
"Xem lịch sử" có dữ liệu ngay cả khi chưa tự tay chạy bài nào.

Các lớp `DbConfig.java`, `frm_KetNoiSQL.java` và 3 script trong `03_SQL_SERVER/` vẫn
được giữ lại cho ai sau này muốn làm đúng bản gốc với SQL Server Express thật (cần tự
thêm nút vào `frm_Menu` gọi `frm_KetNoiSQL` và đổi `HistoryDao` sang gọi
`DbConfig.open()` thay vì `LocalDb.open()`) — hiện tại chúng không được gọi tới nên
không ảnh hưởng gì đến việc chạy chương trình.

## Cấu trúc project

```
LAB3_MaHoaKhoaCongKhai/
├── pom.xml
├── LAB3_history.db              CSDL cục bộ mẫu (có sẵn lịch sử)
├── src/main/java/week_03/
│   ├── CryptoSupport.java       tiện ích dùng chung: Base64, AES-GCM, HKDF, tệp khóa
│   ├── FileTextIO.java          Open/Save file .txt dùng chung
│   ├── RSACipher.java           Bài 3.1/3.2 (RSA-OAEP-SHA256)
│   ├── RSADemo.java             Bài 3.1 (console, chạy bằng Run File)
│   ├── ECCCipher.java           Bài 3.3 (ECIES: ECDH + HKDF + AES-GCM, secp256r1)
│   ├── RSA_AES_Cipher.java      Bài 3.4 (hệ mã lai, văn bản dài)
│   ├── ECCSignature.java        Bài 3.5 (ECDSA, SHA256withECDSA)
│   ├── LocalDb.java             CSDL cục bộ SQLite (LAB3_history.db), tự tạo bảng
│   ├── HistoryDao.java          ghi/đọc bảng history
│   ├── frm_RSA.java / frm_ECC.java / frm_RSA_AES.java / frm_ECC_Signature.java
│   ├── frm_LichSu.java          xem lịch sử (đọc từ LocalDb)
│   ├── frm_Menu.java            cửa sổ chính (exec.mainClass trong pom.xml)
│   ├── DbConfig.java            (tùy chọn) kết nối SQL Server thật - không dùng mặc định
│   └── frm_KetNoiSQL.java       (tùy chọn) form kết nối SQL Server - không gọi từ frm_Menu
└── 03_SQL_SERVER/               (tùy chọn) script cho ai muốn làm với SQL Server thật
    ├── 01_Tao_CSDL.sql
    ├── 02_Tao_TaiKhoan_LAB.sql
    └── 03_KiemTra_LichSu.sql
```

## Cách mở và chạy

**NetBeans:** File → Open Project... → chọn thư mục `LAB3_MaHoaKhoaCongKhai` →
nhấp phải project → Clean and Build (Shift+F11, cần Internet lần đầu để tải
`sqlite-jdbc`) → Run Project (F6) mở `frm_Menu`. Riêng bài 3.1: mở `RSADemo.java` →
Run File (Shift+F6), gõ `2048` hoặc `3072` rồi Enter, gõ bản rõ rồi Enter trong cửa
sổ Output.

**VS Code:** cài "Extension Pack for Java" → Open Folder chọn
`LAB3_MaHoaKhoaCongKhai` → chờ tải Maven xong → mở `src/main/java/week_03/frm_Menu.java`
→ bấm **Run** phía trên hàm `main`. Với `RSADemo.java`, bấm Run rồi gõ vào ô
TERMINAL/DEBUG CONSOLE đang hiện ra.

**Dòng lệnh:**
```bash
cd LAB3_MaHoaKhoaCongKhai
mvn clean package
java -jar target/LAB3_MaHoaKhoaCongKhai-1.0-SNAPSHOT.jar
```

## Kết quả kiểm thử bắt buộc (đã chạy và xác nhận đạt — xem Bảng 3.1 của tài liệu)

| Bài | Dữ liệu | Kết quả kiểm tra | Đã kiểm tra |
|---|---|---|---|
| RSA | HELLO RSA | Giải mã đúng bản rõ (2048 và 3072 bit); 2048 bit giới hạn 190 byte, 3072 bit giới hạn 318 byte; vượt giới hạn báo lỗi đúng | ✅ |
| ECC | HELLO ECC | Giải mã đúng; đổi khóa (khóa sai) → `AEADBadTagException`, thất bại đúng như mong đợi | ✅ |
| RSA-AES | Văn bản 1360 ký tự | Giải mã đúng toàn văn; sửa 1 ký tự bản mã → thất bại (`AEADBadTagException`) | ✅ |
| ECDSA | THONG DIEP A | VALID khi chưa sửa; INVALID sau khi sửa thông điệp hoặc đổi khóa; chỉ có khóa công khai vẫn Verify được nhưng Sign bị chặn | ✅ |
| Lịch sử | Một lần Encrypt | Có bản ghi mới trong CSDL cục bộ (`LAB3_history.db`), xem được qua "Xem lịch sử" | ✅ |

Toàn bộ 17 trường hợp kiểm thử (bao gồm cả roundtrip, OAEP ngẫu nhiên mỗi lần mã hóa
cho bản mã khác nhau, lưu/nạp khóa từ tệp, và các trường hợp cố ý gây lỗi) đã được
biên dịch và **chạy thật** để xác nhận, không chỉ đọc code bằng mắt.

## Khi quay video nộp bài

1. Bài 3.1: chạy `RSADemo.java`, gõ `2048` rồi `HELLO RSA`, ghi lại thời gian tạo
   khóa + độ dài bản mã; chạy lại với `3072` để so sánh (bảng 3.7 của tài liệu).
2. Mở `frm_Menu` → lần lượt 3.2 RSA, 3.3 ECC, 3.4 RSA+AES (dán văn bản dài, rồi bấm
   "Sửa 1 ký tự bản mã" trước khi Decrypt để quay cảnh phát hiện lỗi), 3.5 ECDSA
   (ký, xác minh đúng, sửa thông điệp để ra INVALID).
3. Mở "Xem lịch sử (CSDL cục bộ)" để quay bảng lịch sử tổng hợp tất cả thao tác, bao
   gồm cả các lần thất bại (cột "Thành công" = Không).
