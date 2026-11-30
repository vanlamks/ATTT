package week_01;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * CSDL cục bộ dùng SQLite - KHÔNG cần cài SQL Server, KHÔNG cần bấm kết nối.
 * Toàn bộ dữ liệu nằm trong 1 tệp duy nhất "LAB1_history.db" ngay cạnh chương trình;
 * tệp này được tự động tạo ra (kèm bảng history) ngay lần chạy đầu tiên.
 *
 * Thay cho DbConfig.java (SQL Server) ở phiên bản nâng cao 01 gốc, khi không muốn
 * cài đặt/cấu hình SQL Server chỉ để quay demo.
 */
public final class LocalDb {

    /** Đường dẫn tệp CSDL - nằm ngay thư mục chạy chương trình (thư mục project). */
    public static final String FILE_NAME = "LAB1_history.db";

    private LocalDb() {
    }

    /** Mở một kết nối tới tệp .db; tự tạo tệp và bảng history nếu chưa có. */
    public static Connection open() throws SQLException {
        String url = "jdbc:sqlite:" + FILE_NAME;
        Connection con = DriverManager.getConnection(url);
        try (Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS history ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "created_at TEXT NOT NULL,"
                    + "algorithm TEXT NOT NULL,"
                    + "operation TEXT NOT NULL CHECK (operation IN ('ENCRYPT','DECRYPT')),"
                    + "input_text TEXT NOT NULL,"
                    + "result_text TEXT NOT NULL)");
        }
        return con;
    }

    /** Đường dẫn tuyệt đối của tệp CSDL, để hiện cho sinh viên biết file nằm ở đâu. */
    public static String absolutePath() {
        return new File(FILE_NAME).getAbsolutePath();
    }
}
