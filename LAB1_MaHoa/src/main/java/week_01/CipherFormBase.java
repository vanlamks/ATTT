package week_01;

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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Khung dùng chung cho 6 bài mã cổ điển (Caesar, Vigenere, Rail Fence, Playfair,
 * Transposition, Autokey). NetBeans GUI Builder sẽ sinh ra 6 lớp frm_... riêng với
 * .form đi kèm; ở đây dùng Java Swing thuần (GridBagLayout) nên gộp phần khung chung
 * vào một lớp cha để các lớp con (frm_Caesar, frm_Vigenere...) chỉ cần khai báo phần
 * khác nhau: tiêu đề, khóa mặc định, gợi ý và cách gọi lớp thuật toán.
 *
 * Tên biến các điều khiển (txt_plaintext, txt_key, txt_ciphertext, btn_encrypt,
 * btn_decrypt, btn_open, btn_save, lbl_status) giữ đúng như tài liệu hướng dẫn.
 */
public abstract class CipherFormBase extends JFrame {

    protected final JTextArea txt_plaintext = new JTextArea(3, 40);
    protected final JTextField txt_key = new JTextField(16);
    protected final JTextArea txt_ciphertext = new JTextArea(3, 40);
    protected final JButton btn_encrypt = new JButton("Encrypt");
    protected final JButton btn_decrypt = new JButton("Decrypt");
    protected final JButton btn_open = new JButton("Open Ciphertext File");
    protected final JButton btn_save = new JButton("Save Ciphertext File");
    protected final JLabel lbl_status = new JLabel("Sẵn sàng.");

    private final String saveDefaultName;

    protected CipherFormBase(String windowTitle, String headingText, String keyDefault,
            String keyHint, String saveDefaultName) {
        super(windowTitle);
        this.saveDefaultName = saveDefaultName;
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel lblHeading = new JLabel(headingText);
        lblHeading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridwidth = 3; root.add(lblHeading, c);

        c.gridwidth = 1;
        c.gridy = row++; c.gridx = 0; root.add(new JLabel("Plaintext:"), c);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        c.gridy = row; c.gridx = 0; c.gridwidth = 3; root.add(new JScrollPane(txt_plaintext), c);
        row++;

        c.gridwidth = 1;
        c.gridy = row; c.gridx = 0; root.add(new JLabel("Key:"), c);
        txt_key.setText(keyDefault);
        c.gridx = 1; root.add(txt_key, c);
        JLabel lblHint = new JLabel(keyHint);
        lblHint.setForeground(new Color(90, 90, 90));
        c.gridx = 2; root.add(lblHint, c);
        row++;

        c.gridy = row++; c.gridx = 0; c.gridwidth = 3; root.add(new JLabel("Ciphertext:"), c);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        c.gridy = row; root.add(new JScrollPane(txt_ciphertext), c);
        row++;

        JPanel buttons = new JPanel();
        buttons.add(btn_encrypt);
        buttons.add(btn_decrypt);
        buttons.add(btn_open);
        buttons.add(btn_save);
        c.gridy = row++; c.gridx = 0; c.gridwidth = 3; root.add(buttons, c);

        // Chỗ cho lớp con chèn thêm điều khiển riêng (ví dụ Playfair cần thêm ma trận khóa)
        JPanel extra = extraPanel();
        if (extra != null) {
            c.gridy = row++; root.add(extra, c);
        }

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_encrypt.addActionListener(e -> onEncrypt());
        btn_decrypt.addActionListener(e -> onDecrypt());
        btn_open.addActionListener(e -> onOpen());
        btn_save.addActionListener(e -> onSave());
    }

    /** Lớp con có thể trả về một JPanel để chèn thêm điều khiển riêng (mặc định không có). */
    protected JPanel extraPanel() {
        return null;
    }

    private void onEncrypt() {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String key = txt_key.getText().trim();
            txt_ciphertext.setText(doEncrypt(plaintext, key));
            lbl_status.setText(statusEncrypt(key));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, numberErrorMessage(),
                    "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDecrypt() {
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String key = txt_key.getText().trim();
            txt_plaintext.setText(doDecrypt(ciphertext, key));
            lbl_status.setText(statusDecrypt(key));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, numberErrorMessage(),
                    "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onOpen() {
        String path = FileTextIO.openText(this, txt_ciphertext);
        if (path != null) {
            lbl_status.setText("Đã mở tệp: " + path);
        }
    }

    private void onSave() {
        String path = FileTextIO.saveText(this, txt_ciphertext, saveDefaultName);
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    /** Thông báo khi khóa không phải số (ghi đè ở Caesar/Rail Fence); mặc định không dùng tới. */
    protected String numberErrorMessage() {
        return "Khóa không hợp lệ.";
    }

    protected abstract String doEncrypt(String plaintext, String key);
    protected abstract String doDecrypt(String ciphertext, String key);
    protected abstract String statusEncrypt(String key);
    protected abstract String statusDecrypt(String key);
}
