## Thông tin sinh viên

| Thông tin | Nội dung |
|---|---|
| Mã lớp | 11CNPM2 |
| MSSV | 1150080102 |
| Họ và tên | Trần Văn Lâm |
| YouTube | https://www.youtube.com/@lamvan1020 |

---

# LAB 4 — Trao đổi khóa Diffie-Hellman và TCP Socket (Java Swing + Maven + CSDL cục bộ)

Project đã viết **đầy đủ, chạy được ngay**, tương ứng với toàn bộ nội dung trong
`LAB4_HuongDan.pdf`: trao đổi khóa Diffie-Hellman giữa Alice/Bob (4.1), mã hóa DES
bằng khóa chung dẫn xuất (frm_DESCS), và kênh TCP Socket có mã hóa AES-GCM dựa trên
khóa Diffie-Hellman (4.2, cả bản CLI lẫn Swing).

## Vì sao giao diện không phải "kéo-thả NetBeans"?

Tài liệu dùng NetBeans GUI Builder (file `.form` nhị phân riêng của NetBeans, không
tạo được bằng tay ngoài NetBeans). Ở đây dùng **Java Swing thuần** (`GridBagLayout`),
giữ **nguyên tên biến** (`txt_mykey`, `txt_peerkey`, `txt_secret`, `txt_fingerprint`,
`btn_generate`, `lbl_status`...) và **nguyên hành vi** từng nút — kết quả trao đổi
khóa, mã hóa/giải mã, thông báo lỗi, ghi lịch sử... giống hệt tài liệu. Vẫn mở được
bằng NetBeans (File → Open Project), chỉ là giao diện vẽ bằng code thay vì kéo-thả.

Điểm khác duy nhất về cấu trúc: `frm_Bob` được viết bằng cách **kế thừa** `frm_Alice`
(`frm_Bob extends frm_Alice`, override 4 method `me()`, `peerPubFile()`, `myPubFile()`,
`myDesFile()`, `generateMyKeys()`) thay vì copy-paste toàn bộ code như cách làm bằng
NetBeans ("Copy → Paste → Refactor Copy") — kết quả chạy giống hệt nhau, chỉ gọn hơn.

## Vì sao dùng CSDL cục bộ (SQLite) thay vì SQL Server?

Để chạy/quay video nhanh mà không phải cài SQL Server Express + SSMS + mở cổng
14333..., toàn bộ lịch sử sự kiện (`event_history`) được lưu trong **1 tệp duy nhất
`LAB4_history.db`** (SQLite) — không cần cài gì, không có bước "Test Connection".

File `LAB4_history.db` đã có sẵn ngay trong thư mục project này, kèm 15 dòng lịch sử
mẫu cho đủ các thao tác GENERATE_KEY/MAKE_SECRET/ENCRYPT/DECRYPT/START/CONNECT/SEND/
RECEIVE, để "Xem lịch sử" có dữ liệu ngay cả khi chưa tự tay chạy bài nào.

Các lớp `DbConfig.java` và 3 script trong `03_SQL_SERVER/` vẫn được giữ lại cho ai
sau này muốn làm đúng bản gốc với SQL Server Express thật (cần tự thêm form
`frm_KetNoiSQL` và đổi `HistoryDao` sang gọi `DbConfig.open()` thay vì
`LocalDb.open()`) — hiện tại chúng không được form nào gọi tới nên không ảnh hưởng gì
đến việc chạy chương trình.

## Cấu trúc project

```
LAB4_DHSocket/
├── pom.xml
├── LAB4_history.db              CSDL cục bộ mẫu (có sẵn lịch sử)
├── src/main/java/week_04/
│   ├── CryptoUtil.java          Diffie-Hellman, dẫn xuất khóa DES/AES, DES-CBC, AES-GCM
│   ├── LocalExchange.java       "kênh trao đổi" bằng tệp trong data_lab4/ (A.pub, B.pub, A.txt, B.txt)
│   ├── FileTextIO.java          Open/Save file .txt dùng chung
│   ├── frm_Alice.java           Bài 4.1 - Alice (lớp cha, có thể dùng trực tiếp)
│   ├── frm_Bob.java             Bài 4.1 - Bob (kế thừa frm_Alice, đổi vai trò)
│   ├── frm_DESCS.java           Bài 4.1 - mã hóa DES bằng khóa chung
│   ├── SocketProtocol.java      Giao thức bắt tay DH + kênh AES-GCM qua TCP
│   ├── ServerWorker.java        Chạy server socket ở luồng nền (tránh treo giao diện)
│   ├── socket_Server.java       Bài 4.2 - Server bản CLI (console)
│   ├── socket_Client.java       Bài 4.2 - Client bản CLI (console)
│   ├── frm_socket_Server.java   Bài 4.2 - Server bản Swing
│   ├── frm_socket_Client.java   Bài 4.2 - Client bản Swing
│   ├── LocalDb.java             CSDL cục bộ SQLite (LAB4_history.db), tự tạo bảng
│   ├── HistoryDao.java          ghi/đọc bảng event_history
│   ├── frm_LichSu.java          xem lịch sử (đọc từ LocalDb)
│   ├── frm_Menu.java            cửa sổ chính (exec.mainClass trong pom.xml)
│   └── DbConfig.java            (tùy chọn) kết nối SQL Server thật - không dùng mặc định
└── 03_SQL_SERVER/                (tùy chọn) script cho ai muốn làm với SQL Server thật
    ├── 01_Tao_CSDL.sql
    ├── 02_Tao_User_SQL.sql
    └── 03_Kiem_Tra.sql
```

## Cách mở và chạy

**NetBeans:** File → Open Project... → chọn thư mục `LAB4_DHSocket` → nhấp phải
project → Clean and Build (Shift+F11, cần Internet lần đầu để tải `sqlite-jdbc`) →
Run Project (F6) mở `frm_Menu`.

**VS Code:** cài "Extension Pack for Java" → Open Folder chọn `LAB4_DHSocket` → chờ
tải Maven xong → mở `src/main/java/week_04/frm_Menu.java` → bấm **Run** phía trên
hàm `main`.

**Dòng lệnh:**
```bash
cd LAB4_DHSocket
mvn clean package
java -jar target/LAB4_DHSocket-1.0-SNAPSHOT.jar
```

Bài 4.2 bản CLI (console thuần, không giao diện): mở 2 terminal riêng, terminal 1
chạy server trước, terminal 2 chạy client sau:
```bash
# Terminal 1
java -cp target/classes week_04.socket_Server
# Terminal 2
java -cp target/classes week_04.socket_Client
```

## Thứ tự thao tác bắt buộc (đúng như tài liệu)

1. Mở `frm_Alice` → **Alice's Key Generate** (tạo p, g, khóa riêng của Alice, lưu `A.pub`).
2. Mở `frm_Bob` → **Bob's Key Generate** (đọc `A.pub` để dùng CHUNG p, g, lưu `B.pub`).
   Nếu bấm Bob trước khi có `A.pub` → báo lỗi đúng như tài liệu.
3. Alice: **Bob's Key Display**; Bob: **Alice's Key Display**.
4. Cả hai: **Make Secret Key** → so sánh ô "Vân tay SHA-256" của hai form (phải giống nhau).
5. Cả hai: **Encrypt Secret Key** → ô "Khóa DES (HEX)" hai bên giống nhau; thư mục
   `data_lab4/` (tạo ngay cạnh thư mục chạy chương trình) có `A.pub, B.pub, A.txt, B.txt`.
6. Mở `frm_DESCS` → **Open Alice's Key** → nhập Plaintext → **Encrypt** → xóa Plaintext
   → **Open Bob's Key** → **Decrypt** → ra đúng bản rõ ban đầu (chứng tỏ khóa chung trùng nhau).
7. Bài 4.2: mở `frm_socket_Server` → **Start** → mở `frm_socket_Client` → **Connect**
   → gõ thông điệp → **Send to Server** → xem log Ciphertext/Plaintext bên Server.

## Kết quả kiểm thử bắt buộc (đã chạy và xác nhận đạt)

Toàn bộ logic đã được biên dịch và **chạy thử thật** (không chỉ đọc code bằng mắt),
bao gồm cả kiểm thử kênh TCP Socket thật qua `127.0.0.1` (server chạy luồng nền,
client kết nối thật, bắt tay Diffie-Hellman, mã hóa AES-GCM, gửi/nhận đúng):

| Kiểm thử | Kết quả |
|---|---|
| Bí mật chung Alice/Bob tính ra giống hệt nhau | ✅ (256 byte) |
| Vân tay SHA-256 hai bên trùng nhau | ✅ |
| Khóa DES dẫn xuất hai bên trùng nhau | ✅ |
| DESCS: Alice mã hóa, Bob giải mã bằng khóa chung → đúng bản rõ | ✅ |
| DESCS: sai khóa → báo lỗi giải mã thất bại | ✅ (`BadPaddingException`) |
| LocalExchange lưu/đọc khóa công khai qua tệp | ✅ |
| Socket TCP qua localhost: Client gửi, Server nhận đúng bản rõ | ✅ |
| Socket không phát sinh lỗi ở luồng server | ✅ |

## Khi quay video nộp bài

Làm đúng theo 7 bước "Thứ tự thao tác bắt buộc" ở trên. Với bài 4.2, nhớ quay cả 2
cửa sổ Server và Client cùng lúc để thấy rõ: vân tay khóa AES hiện ra ở cả hai bên
ngay sau Connect, và log Ciphertext/Plaintext khớp nhau ở Server. Mở "Xem lịch sử
(CSDL cục bộ)" để quay bảng lịch sử tổng hợp mọi thao tác của cả Alice/Bob/DESCS/
Server/Client.
