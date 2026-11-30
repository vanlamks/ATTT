package week_02;

import java.awt.BorderLayout;
import java.awt.Font;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;

/** Form xem lịch sử thao tác - bảng crypto_history trong CSDL cục bộ (SQLite). */
public class frm_LichSu extends JFrame {

    private final JTable tbl_history = new JTable();
    private final JButton btn_refresh = new JButton("Tải lại");
    private final JLabel lbl_status = new JLabel("Đang tải...");

    public frm_LichSu() {
        super("Lịch sử thao tác (CSDL cục bộ)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(8, 8));
        root.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel heading = new JLabel("LỊCH SỬ THAO TÁC - BẢNG CRYPTO_HISTORY");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        root.add(heading, BorderLayout.NORTH);

        tbl_history.setModel(HistoryDao.emptyModel());
        root.add(new JScrollPane(tbl_history), BorderLayout.CENTER);

        JPanel south = new JPanel(new BorderLayout());
        south.add(btn_refresh, BorderLayout.WEST);
        south.add(lbl_status, BorderLayout.CENTER);
        root.add(south, BorderLayout.SOUTH);

        setContentPane(root);
        setSize(860, 420);
        setLocationRelativeTo(null);

        btn_refresh.addActionListener(e -> loadData());
        loadData();
    }

    /** Đọc 50 dòng mới nhất từ CSDL cục bộ và hiện lên JTable. */
    private void loadData() {
        try {
            tbl_history.setModel(HistoryDao.loadLatest(50));
            lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất. CSDL: " + LocalDb.absolutePath());
        } catch (SQLException ex) {
            lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_LichSu().setVisible(true));
    }
}
