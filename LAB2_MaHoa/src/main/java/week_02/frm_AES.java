package week_02;

import java.awt.Color;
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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/** Bài 2.3 - AES-GCM với đăng ký/đăng nhập (CSDL cục bộ SQLite thay cho SQL Server). */
public class frm_AES extends JFrame {

    /** Tên người dùng đã Login thành công; null = chưa đăng nhập. */
    private String currentUser = null;

    private final JTextField txt_username = new JTextField("sinhvien01", 18);
    private final JPasswordField txt_password = new JPasswordField(18);
    private final JButton btn_register = new JButton("Register");
    private final JButton btn_login = new JButton("Login");
    private final JTextField txt_ticket = new JTextField(32);
    private final JTextArea txt_plaintext = new JTextArea(3, 45);
    private final JTextField txt_key = new JTextField(22);
    private final JTextArea txt_ciphertext = new JTextArea(3, 45);
    private final JButton btn_encrypt = new JButton("Encrypt");
    private final JButton btn_decrypt = new JButton("Decrypt");
    private final JButton btn_save = new JButton("Save File");
    private final JButton btn_open = new JButton("Open File");
    private final JButton btn_history = new JButton("Xem lịch sử");
    private final JLabel lbl_status = new JLabel("Sẵn sàng.");

    public frm_AES() {
        super("AES Cipher - Register / Login");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("AES-GCM - ĐĂNG KÝ / ĐĂNG NHẬP (CSDL CỤC BỘ)");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridwidth = 3; root.add(heading, c);

        c.gridwidth = 1;
        c.gridy = row; c.gridx = 0; root.add(new JLabel("Username:"), c);
        c.gridx = 1; root.add(txt_username, c);
        row++;

        c.gridy = row; c.gridx = 0; root.add(new JLabel("Password:"), c);
        c.gridx = 1; root.add(txt_password, c);
        JLabel lblPwdHint = new JLabel("(ít nhất 8 ký tự)");
        lblPwdHint.setForeground(new Color(90, 90, 90));
        c.gridx = 2; root.add(lblPwdHint, c);
        row++;

        JPanel authButtons = new JPanel();
        authButtons.add(btn_register);
        authButtons.add(btn_login);
        authButtons.add(btn_history);
        c.gridy = row++; c.gridx = 0; c.gridwidth = 3; root.add(authButtons, c);

        c.gridwidth = 1;
        c.gridy = row; c.gridx = 0; root.add(new JLabel("Ticket:"), c);
        txt_ticket.setEditable(false);
        c.gridx = 1; c.gridwidth = 2; root.add(txt_ticket, c);
        row++;

        c.gridwidth = 3; c.gridx = 0;
        c.gridy = row++; root.add(new JLabel("Plaintext:"), c);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_plaintext), c);

        c.gridwidth = 1;
        c.gridy = row; c.gridx = 0; root.add(new JLabel("Key AES:"), c);
        c.gridx = 1; root.add(txt_key, c);
        JLabel lblKeyHint = new JLabel("Mật khẩu để tạo khóa AES-256");
        lblKeyHint.setForeground(new Color(90, 90, 90));
        c.gridx = 2; root.add(lblKeyHint, c);
        row++;

        c.gridwidth = 3; c.gridx = 0;
        c.gridy = row++; root.add(new JLabel("Ciphertext:"), c);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_ciphertext), c);

        JPanel buttons = new JPanel();
        buttons.add(btn_encrypt);
        buttons.add(btn_decrypt);
        buttons.add(btn_save);
        buttons.add(btn_open);
        c.gridy = row++; root.add(buttons, c);

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_register.addActionListener(e -> onRegister());
        btn_login.addActionListener(e -> onLogin());
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
        btn_encrypt.addActionListener(e -> onEncrypt());
        btn_decrypt.addActionListener(e -> onDecrypt());
        btn_save.addActionListener(e -> onSave());
        btn_open.addActionListener(e -> onOpen());
    }

    private void onRegister() {
        try {
            String user = txt_username.getText().trim();
            UserDao.register(user, txt_password.getPassword());
            HistoryDao.tryInsert("AES", "REGISTER", user, 0, 0);
            lbl_status.setText("Register thành công: " + user + ". Bấm Login để đăng nhập.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi CSDL: " + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onLogin() {
        try {
            String user = txt_username.getText().trim();
            if (UserDao.login(user, txt_password.getPassword())) {
                currentUser = user;
                txt_ticket.setText(UserDao.newTicket());
                HistoryDao.tryInsert("AES", "LOGIN", user, 0, 0);
                lbl_status.setText("Login thành công: " + user + ". Có thể dùng Encrypt/Decrypt.");
            } else {
                currentUser = null;
                txt_ticket.setText("");
                JOptionPane.showMessageDialog(this, "Sai username hoặc mật khẩu.", "Login thất bại", JOptionPane.ERROR_MESSAGE);
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi CSDL: " + ex.getMessage(), "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onEncrypt() {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES.");
            return;
        }
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = AESCipher.encrypt(plaintext, txt_key.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa AES. "
                    + HistoryDao.tryInsert("AES", "ENCRYPT", currentUser, plaintext.length(), ciphertext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDecrypt() {
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES.");
            return;
        }
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = AESCipher.decrypt(ciphertext, txt_key.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã AES. "
                    + HistoryDao.tryInsert("AES", "DECRYPT", currentUser, ciphertext.length(), plaintext.length()) + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSave() {
        String path = FileTextIO.saveText(this, txt_ciphertext, "aes_ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    private void onOpen() {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở tệp: " + path);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_AES().setVisible(true));
    }
}
