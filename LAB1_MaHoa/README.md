## Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Mã lớp | 11CNPM2 |
| MSSV | 1150080102 |
| Họ và tên | Trần Văn Lâm |
| YouTube | https://www.youtube.com/@lamvan1020 |

---

# LAB 1 — Mã hóa đối xứng cổ điển (Java Swing + Maven + SQL Server)

Project đã viết **đầy đủ, chạy được ngay**, tương ứng với toàn bộ nội dung trong
`LAB1_HuongDan.docx`: 6 thuật toán cơ bản (1.1–1.6), Bài nâng cao 01 (tổng hợp + lưu
lịch sử SQL Server) và Bài nâng cao 02 (phân tích/tấn công mật mã cổ điển).

## Vì sao giao diện không phải "kéo-thả NetBeans"?

Tài liệu dùng NetBeans GUI Builder (file `.form` nhị phân riêng của NetBeans, không
thể tạo bằng tay ngoài NetBeans). Ở đây mình viết **Java Swing thuần** (dùng
`GridBagLayout`), giữ **nguyên tên biến** (`txt_plaintext`, `txt_key`,
`txt_ciphertext`, `btn_encrypt`, `btn_decrypt`, `lbl_status`...) và **nguyên hành vi**
từng nút đúng như tài liệu mô tả — kết quả mã hóa/giải mã, thông báo lỗi, ghi lịch sử
SQL... giống hệt 100%. Bạn vẫn mở project này trong NetBeans bình thường (File → Open
Project), chỉ là giao diện được vẽ bằng code thay vì kéo-thả; nếu thầy/cô yêu cầu phải
tự kéo-thả trên GUI Builder để chấm điểm thao tác, hãy dùng các bảng điều khiển trong
tài liệu để tự làm lại phần Design, còn toàn bộ code logic bên dưới (các lớp
`...Cipher.java`, `CipherTongHop`, `DbConfig`, `HistoryDao`, `AttackDemos`) dùng được
y nguyên.

## Cấu trúc project

```
LAB1_MaHoaCoDien/
├── pom.xml
├── src/main/java/week_01/
│   ├── FileTextIO.java            (Open/Save file .txt dùng chung)
│   ├── CaesarCipher.java          Bài 1.1
│   ├── VigenereCipher.java        Bài 1.2
│   ├── RailFenceCipher.java       Bài 1.3
│   ├── PlayfairCipher.java        Bài 1.4
│   ├── TranspositionCipher.java   Bài 1.5
│   ├── AutokeyCipher.java         Bài 1.6
│   ├── CipherFormBase.java        khung Swing dùng chung cho 6 form cơ bản
│   ├── frm_Caesar.java / frm_Vigenere.java / frm_RailFence.java /
│   │   frm_Playfair.java / frm_Transposition.java / frm_Autokey.java
│   ├── CipherTongHop.java         Bài nâng cao 01 — gọi đúng thuật toán theo ComboBox
│   ├── DbConfig.java              kết nối JDBC SQL Server
│   ├── HistoryDao.java            ghi/đọc bảng dbo.history
│   ├── frm_TongHop.java / frm_KetNoiSQL.java / frm_LichSu.java
│   ├── AttackDemos.java           Bài nâng cao 02 — brute force / tần suất / known-plaintext
│   ├── frm_TanCong.java
│   └── frm_Menu.java              cửa sổ chính (exec.mainClass trong pom.xml)
└── 03_SQL_SERVER/
    ├── 01_Tao_CSDL.sql
    ├── 02_Tao_Login_MAU.sql
    └── 03_Kiem_Tra_Du_Lieu.sql
```

## Cách mở và chạy

**Cách 1 — NetBeans (giống tài liệu):**
1. File → Open Project... → chọn thư mục `LAB1_MaHoaCoDien`.
2. Nhấp phải project → Clean and Build (Shift+F11) → chờ BUILD SUCCESS (cần Internet
   lần đầu để tải `mssql-jdbc`).
3. Run Project (F6) → cửa sổ `frm_Menu` hiện ra, bấm từng nút để mở từng bài.
   Muốn chạy riêng một form: mở file đó → Run File (Shift+F6).

**Cách 2 — Dòng lệnh (không cần NetBeans), đã có Maven + JDK 17+:**
```bash
cd LAB1_MaHoaCoDien
mvn clean package
java -jar target/LAB1_MaHoaCoDien-1.0-SNAPSHOT.jar
```

## Database — bản này dùng CSDL cục bộ (SQLite), KHÔNG cần cài SQL Server

Để quay video/demo nhanh mà không phải cài đặt SQL Server Express, mục "lưu lịch
sử" đã được đổi sang dùng **SQLite** — một CSDL gói gọn trong 1 tệp duy nhất:

- Lần đầu chạy `frm_TongHop` và bấm Encrypt/Decrypt, chương trình **tự tạo** tệp
  `LAB1_history.db` ngay trong thư mục chạy chương trình (không cần cài gì, không có
  bước "Test Connection" nào cả).
- Bấm **Xem lịch sử** (ở `frm_TongHop` hoặc ở `frm_Menu`) để xem lại các dòng đã lưu
  trên JTable — dòng trạng thái phía dưới cho biết chính xác đường dẫn tệp `.db`.
- Maven cần tải thư viện `sqlite-jdbc` (một lần, cần Internet) khi Clean and Build.
- Muốn mở tệp `LAB1_history.db` bằng công cụ khác để xem/chụp ảnh minh chứng: dùng
  "DB Browser for SQLite" (tải miễn phí tại sqlitebrowser.org), mở file đó lên là
  thấy ngay bảng `history`.

Các file `DbConfig.java`, `frm_KetNoiSQL.java` và thư mục `03_SQL_SERVER/` (script
SQL Server) vẫn được giữ lại trong project phòng khi sau này bạn cần làm đúng bản gốc
có SQL Server thật (theo mục 3.4–3.6 của `LAB1_HuongDan.docx`) — hiện tại chúng không
được form nào gọi tới nữa nên không ảnh hưởng gì đến việc chạy chương trình.

## Kết quả kiểm thử bắt buộc (đã chạy và xác nhận khớp 100%)

| Bài | Plaintext | Key | Ciphertext đúng | Kết quả chạy thử |
|---|---|---|---|---|
| 1.1 Caesar | HELLO | 3 | KHOOR | ✅ KHOOR |
| 1.2 Vigenère | HELLO | KEY | RIJVS | ✅ RIJVS |
| 1.3 Rail Fence | HELLO WORLD | 3 | HOREL OLLWD | ✅ HOREL OLLWD |
| 1.4 Playfair | HELLOWORLD | KEYWORD | GYIZSCOKCFBU | ✅ GYIZSCOKCFBU |
| 1.5 Transposition | BAOMAT | 2,3,1 | AAOTBM | ✅ AAOTBM |
| 1.6 Autokey | HELLO | KEY | RIJSS | ✅ RIJSS |

Giải mã ngược lại của cả 6 dòng trên cũng đã kiểm tra: ra đúng lại plaintext ban đầu
(Playfair giải mã đúng theo thuật toán sẽ còn ký tự đệm X: `HELXLOWORLDX` — đây là kết
quả ĐÚNG như Hình 1.11 trong tài liệu, không phải lỗi).

Bài nâng cao 02 cũng đã kiểm tra: Brute Force Caesar với `KHOOR` tìm đúng k=3; Known
Plaintext với HELLO/RIJVS suy đúng khóa Vigenère `KEYKE` (lặp lại từ KEY).

## Khi quay video nộp bài

Chạy lần lượt qua `frm_Menu`, mỗi form nhập đúng bộ dữ liệu trong bảng trên, bấm
Encrypt rồi Decrypt để cho thấy ra lại đúng chữ ban đầu, thử thêm 1 trường hợp khóa sai
ở mỗi form để quay luôn hộp thoại báo lỗi (đúng yêu cầu "chương trình không bị tắt").
Với phần lịch sử: mở `frm_TongHop`, mã hóa lần lượt 6 thuật toán, dòng trạng thái sẽ
hiện "Đã lưu lịch sử vào LAB1_history.db." — bấm Xem lịch sử để quay luôn bảng kết quả,
không cần cài hay cấu hình gì thêm.
