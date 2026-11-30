package week_01;

import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/** Form kết nối Microsoft SQL Server (dùng cho frm_TongHop và frm_Menu). */
public class frm_KetNoiSQL extends JFrame {

    private final JTextField txt_server = new JTextField("127.0.0.1", 18);
    private final JTextField txt_port = new JTextField("14333", 18);
    private final JTextField txt_database = new JTextField("LAB1_MaHoaCoDien", 18);
    private final JTextField txt_user = new JTextField("lab1_user", 18);
    private final JPasswordField txt_password = new JPasswordField(18);
    private final JButton btn_test = new JButton("Test Connection");
    private final JButton btn_history = new JButton("Xem lịch sử");
    private final JLabel lbl_status = new JLabel("<html>Chưa kết nối.</html>");

    public frm_KetNoiSQL() {
        super("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridx = 0; c.gridwidth = 2; root.add(heading, c);

        c.gridwidth = 1;
        addRow(root, c, row++, "Server:", txt_server);
        addRow(root, c, row++, "Port:", txt_port);
        addRow(root, c, row++, "Database:", txt_database);
        addRow(root, c, row++, "User:", txt_user);
        addRow(root, c, row++, "Password:", txt_password);

        JPanel buttons = new JPanel();
        buttons.add(btn_test);
        buttons.add(btn_history);
        c.gridy = row++; c.gridx = 0; c.gridwidth = 2; root.add(buttons, c);

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_test.addActionListener(e -> onTest());
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    private void addRow(JPanel root, GridBagConstraints c, int row, String label, javax.swing.JComponent field) {
        c.gridy = row; c.gridx = 0; root.add(new JLabel(label), c);
        c.gridx = 1; root.add(field, c);
    }

    private void onTest() {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}
