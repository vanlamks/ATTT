package week_01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import javax.swing.table.DefaultTableModel;

/**
 * Ghi và đọc lịch sử thao tác.
 * Phiên bản này dùng CSDL cục bộ (SQLite, tệp LAB1_history.db) thay cho SQL Server -
 * không cần cài đặt, không cần bấm Test Connection, tệp tự sinh ra khi chạy lần đầu.
 */
public final class HistoryDao {

    private HistoryDao() {
    }

    /** Thêm 1 dòng lịch sử. operation chỉ nhận ENCRYPT hoặc DECRYPT. */
    public static void insert(String algorithm, String operation, String input, String result) throws SQLException {
        String sql = "INSERT INTO history(created_at, algorithm, operation, input_text, result_text) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = LocalDb.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, LocalDateTime.now().toString());
            ps.setString(2, algorithm);
            ps.setString(3, operation);
            ps.setString(4, input);
            ps.setString(5, result);
            ps.executeUpdate();
        }
    }

    /** Ghi lịch sử; không làm dừng chương trình nếu lỗi, trả về câu thông báo để hiện trên form. */
    public static String tryInsert(String algorithm, String operation, String input, String result) {
        try {
            insert(algorithm, operation, input, result);
            return "Đã lưu lịch sử vào " + LocalDb.FILE_NAME + ".";
        } catch (SQLException ex) {
            return "Lỗi lưu lịch sử: " + ex.getMessage();
        }
    }

    /** Bảng rỗng có sẵn tên cột (dùng khi mở form). */
    public static DefaultTableModel emptyModel() {
        return new DefaultTableModel(new Object[] {"ID", "Thời gian", "Thuật toán", "Thao tác", "Đầu vào", "Kết quả"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    /** Đọc tối đa 'top' dòng mới nhất, trả về model để gán cho JTable. */
    public static DefaultTableModel loadLatest(int top) throws SQLException {
        DefaultTableModel model = emptyModel();
        String sql = "SELECT id, created_at, algorithm, operation, input_text, result_text "
                + "FROM history ORDER BY id DESC LIMIT ?";
        try (Connection con = LocalDb.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, top);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[] {rs.getLong(1), rs.getString(2), rs.getString(3),
                            rs.getString(4), rs.getString(5), rs.getString(6)});
                }
            }
        }
        return model;
    }
}
