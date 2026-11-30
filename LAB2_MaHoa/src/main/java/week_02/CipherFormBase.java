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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Khung dùng chung cho các bài mã khối cổ điển/hiện đại đơn giản của LAB 2 (DES, TripleDES, RC4):
 * Plaintext / Key / Ciphertext / Encrypt / Decrypt / Save File / Open File / lbl_status.
 * NetBeans GUI Builder sẽ sinh ra từng lớp frm_... riêng (mỗi lớp có .form đi kèm); ở đây dùng
 * Java Swing thuần (GridBagLayout) nên gộp phần khung chung vào một lớp cha.
 */
public abstract class CipherFormBase extends JFrame {

    protected final JTextArea txt_plaintext = new JTextArea(3, 45);
    protected final JTextField txt_key = new JTextField(20);
    protected final JTextArea txt_ciphertext = new JTextArea(3, 45);
    protected final JButton btn_encrypt = new JButton("Encrypt");
    protected final JButton btn_decrypt = new JButton("Decrypt");
    protected final JButton btn_save = new JButton("Save File");
    protected final JButton btn_open = new JButton("Open File");
    protected final JLabel lbl_status = new JLabel("Sẵn sàng.");

    private final String algorithmName;
    private final String saveDefaultName;

    protected CipherFormBase(String windowTitle, String headingText, String algorithmName,
            String keyDefault, String keyHint, String saveDefaultName) {
        super(windowTitle);
        this.algorithmName = algorithmName;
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
        buttons.add(btn_save);
        buttons.add(btn_open);
        c.gridy = row++; c.gridx = 0; c.gridwidth = 3; root.add(buttons, c);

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
        btn_save.addActionListener(e -> onSave());
        btn_open.addActionListener(e -> onOpen());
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
            String ciphertext = doEncrypt(plaintext, txt_key.getText());
            txt_ciphertext.setText(ciphertext);
            lbl_status.setText("<html>Đã mã hóa " + algorithmName + ". "
                    + HistoryDao.tryInsert(algorithmName, "ENCRYPT", null, plaintext.length(), ciphertext.length())
                    + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDecrypt() {
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = doDecrypt(ciphertext, txt_key.getText());
            txt_plaintext.setText(plaintext);
            lbl_status.setText("<html>Đã giải mã " + algorithmName + ". "
                    + HistoryDao.tryInsert(algorithmName, "DECRYPT", null, ciphertext.length(), plaintext.length())
                    + "</html>");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSave() {
        String path = FileTextIO.saveText(this, txt_ciphertext, saveDefaultName);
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

    /** Ném Exception như trong tài liệu (Cipher.doFinal... đều là checked exception). */
    protected abstract String doEncrypt(String plaintext, String key) throws Exception;
    protected abstract String doDecrypt(String ciphertext, String key) throws Exception;
}
