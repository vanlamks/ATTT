package week_03;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import javax.swing.table.DefaultTableModel;

/** Ghi / đọc bảng history (CSDL cục bộ SQLite). Chỉ lưu độ dài dữ liệu và kết quả, không lưu khóa. */
public final class HistoryDao {

    private HistoryDao() {
    }

    /** operation: ENCRYPT, DECRYPT, SIGN hoặc VERIFY. */
    public static void insert(String algorithm, String operation, int inputLength, boolean success) throws SQLException {
        String sql = "INSERT INTO history(algorithm, operation, input_length, success, created_at) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = LocalDb.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, algorithm);
            ps.setString(2, operation);
            ps.setInt(3, inputLength);
            ps.setInt(4, success ? 1 : 0);
            ps.setString(5, LocalDateTime.now().toString());
            ps.executeUpdate();
        }
    }

    public static String tryInsert(String algorithm, String operation, int inputLength, boolean success) {
        try {
            insert(algorithm, operation, inputLength, success);
            return "(Đã lưu lịch sử vào " + LocalDb.FILE_NAME + ")";
        } catch (SQLException ex) {
            return "(Lỗi lưu lịch sử: " + ex.getMessage() + ")";
        }
    }

    public static DefaultTableModel emptyModel() {
        return new DefaultTableModel(new Object[] {"Id", "Thời gian", "Thuật toán", "Thao tác", "Độ dài vào", "Thành công"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    public static DefaultTableModel loadLatest(int top) throws SQLException {
        DefaultTableModel model = emptyModel();
        String sql = "SELECT id, created_at, algorithm, operation, input_length, success FROM history ORDER BY id DESC LIMIT ?";
        try (Connection con = LocalDb.open(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, top);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[] {rs.getLong(1), rs.getString(2), rs.getString(3), rs.getString(4),
                            rs.getInt(5), rs.getInt(6) != 0 ? "Có" : "Không"});
                }
            }
        }
        return model;
    }
}
