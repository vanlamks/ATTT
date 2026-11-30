package week_02;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * CSDL cục bộ dùng SQLite - KHÔNG cần cài SQL Server, KHÔNG cần bấm kết nối.
 * Toàn bộ dữ liệu (tài khoản + lịch sử) nằm trong 1 tệp duy nhất "LAB2_history.db"
 * ngay cạnh chương trình; tệp này được tự động tạo ra (kèm 2 bảng) ngay lần chạy đầu tiên.
 *
 * Thay cho DbConfig.java (SQL Server) ở bản gốc, khi không muốn cài đặt/cấu hình
 * SQL Server Express chỉ để quay demo. DbConfig.java và frm_KetNoiSQL.java (nếu có)
 * vẫn được giữ lại trong project cho ai muốn làm đúng bản gốc với SQL Server thật.
 */
public final class LocalDb {

    /** Đường dẫn tệp CSDL - nằm ngay thư mục chạy chương trình (thư mục project). */
    public static final String FILE_NAME = "LAB2_history.db";

    private LocalDb() {
    }

    /** Mở một kết nối tới tệp .db; tự tạo tệp và 2 bảng nếu chưa có. */
    public static Connection open() throws SQLException {
        String url = "jdbc:sqlite:" + FILE_NAME;
        Connection con = DriverManager.getConnection(url);
        try (Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS app_users ("
                    + "user_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "username TEXT NOT NULL UNIQUE,"
                    + "salt BLOB NOT NULL,"
                    + "password_hash BLOB NOT NULL,"
                    + "created_at TEXT NOT NULL)");
            st.execute("CREATE TABLE IF NOT EXISTS crypto_history ("
                    + "history_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + "created_at TEXT NOT NULL,"
                    + "algorithm TEXT NOT NULL,"
                    + "operation TEXT NOT NULL,"
                    + "app_username TEXT,"
                    + "input_length INTEGER NOT NULL,"
                    + "output_length INTEGER NOT NULL)");
        }
        return con;
    }

    /** Đường dẫn tuyệt đối của tệp CSDL, để hiện cho sinh viên biết file nằm ở đâu. */
    public static String absolutePath() {
        return new File(FILE_NAME).getAbsolutePath();
    }
}
