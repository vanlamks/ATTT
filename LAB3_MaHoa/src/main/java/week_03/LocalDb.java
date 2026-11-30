package week_03;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * CSDL cục bộ dùng SQLite - KHÔNG cần cài SQL Server, KHÔNG cần bấm kết nối.
 * Toàn bộ lịch sử thao tác nằm trong 1 tệp duy nhất "LAB3_history.db" ngay cạnh
 * chương trình; tệp này được tự động tạo ra (kèm bảng history) ngay lần chạy đầu tiên.
 *
 * Thay cho DbConfig.java (SQL Server) ở bản gốc, khi không muốn cài đặt/cấu hình
 * SQL Server Express chỉ để quay demo. DbConfig.java, frm_KetNoiSQL.java và các
 * script trong 03_SQL_SERVER/ vẫn được giữ lại cho ai muốn làm đúng bản gốc với
 * SQL Server thật.
 */
public final class LocalDb {

    public static final String FILE_NAME = "LAB3_history.db";

    private LocalDb() {
    }

    public static Connection open() throws SQLException {
        String url = "jdbc:sqlite:" + FILE_NAME;
        Connection con = DriverManager.getConnection(url);
        try (Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS history ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "algorithm TEXT NOT NULL,"
                    + "operation TEXT NOT NULL CHECK (operation IN ('ENCRYPT','DECRYPT','SIGN','VERIFY')),"
                    + "input_length INTEGER NOT NULL,"
                    + "success INTEGER NOT NULL,"
                    + "created_at TEXT NOT NULL)");
        }
        return con;
    }

    public static String absolutePath() {
        return new File(FILE_NAME).getAbsolutePath();
    }
}
