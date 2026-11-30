package week_03;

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
import javax.swing.border.EmptyBorder;

/** Bài 3.4 - Hệ mã lai RSA + AES-GCM (cho văn bản dài). */
public class frm_RSA_AES extends JFrame {

    private final RSA_AES_Cipher hybrid = new RSA_AES_Cipher();

    private final JTextArea txt_public = new JTextArea(2, 55);
    private final JTextArea txt_private = new JTextArea(2, 55);
    private final JButton btn_generate = new JButton("Generate Keys");
    private final JButton btn_savekeys = new JButton("Save Keys");
    private final JButton btn_loadkeys = new JButton("Load Keys");
    private final JTextArea txt_plaintext = new JTextArea(3, 55);
    private final JTextArea txt_ciphertext = new JTextArea(3, 55);
    private final JButton btn_encrypt = new JButton("Encrypt");
    private final JButton btn_decrypt = new JButton("Decrypt");
    private final JButton btn_tamper = new JButton("Sửa 1 ký tự bản mã");
    private final JLabel lbl_status = new JLabel("Bấm Generate Keys hoặc Load Keys.");

    public frm_RSA_AES() {
        super("RSA + AES Cipher");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("HỆ MÃ LAI RSA + AES-GCM (VĂN BẢN DÀI)");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridwidth = 3; root.add(heading, c);

        c.gridy = row++; root.add(new JLabel("Public key:"), c);
        txt_public.setLineWrap(true);
        txt_public.setEditable(false);
        c.gridy = row++; root.add(new JScrollPane(txt_public), c);

        c.gridy = row++; root.add(new JLabel("Private key:"), c);
        txt_private.setLineWrap(true);
        txt_private.setEditable(false);
        c.gridy = row++; root.add(new JScrollPane(txt_private), c);

        JPanel keyButtons = new JPanel();
        keyButtons.add(btn_generate);
        keyButtons.add(btn_savekeys);
        keyButtons.add(btn_loadkeys);
        c.gridy = row++; root.add(keyButtons, c);

        c.gridy = row++; root.add(new JLabel("Plaintext:"), c);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_plaintext), c);

        c.gridy = row++; root.add(new JLabel("Ciphertext:"), c);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_ciphertext), c);

        JPanel buttons = new JPanel();
        buttons.add(btn_encrypt);
        buttons.add(btn_decrypt);
        buttons.add(btn_tamper);
        c.gridy = row++; root.add(buttons, c);

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_generate.addActionListener(e -> onGenerate());
        btn_savekeys.addActionListener(e -> onSaveKeys());
        btn_loadkeys.addActionListener(e -> onLoadKeys());
        btn_encrypt.addActionListener(e -> onEncrypt());
        btn_decrypt.addActionListener(e -> onDecrypt());
        btn_tamper.addActionListener(e -> onTamper());
    }

    private void showKeys() {
        txt_public.setText(hybrid.getPublicKeyBase64());
        txt_private.setText(hybrid.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void onGenerate() {
        try {
            hybrid.generateKeys();
            showKeys();
            lbl_status.setText("Đã tạo cặp khóa mới. Bản mã cũ sẽ không dùng được với khóa mới.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được khóa: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSaveKeys() {
        if (txt_public.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Chưa có khóa để lưu.");
            return;
        }
        String content = CryptoSupport.toKeyFile(txt_public.getText(), txt_private.getText());
        String path = FileTextIO.saveString(this, content, "rsa_aes_keys.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu khóa vào: " + path + " (giữ bí mật dòng PRIVATE).");
        }
    }

    private void onLoadKeys() {
        String content = FileTextIO.openString(this);
        if (content == null) {
            return;
        }
        try {
            String[] keys = CryptoSupport.fromKeyFile(content);
            hybrid.loadKeys(keys[0], keys[1]);
            txt_public.setText(keys[0]);
            txt_private.setText(keys[1]);
            lbl_status.setText("Đã nạp khóa từ tệp.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Tệp khóa không hợp lệ: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onEncrypt() {
        String plaintext = txt_plaintext.getText();
        if (plaintext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");
            return;
        }
        try {
            String ciphertext = hybrid.encrypt(plaintext);
            txt_ciphertext.setText(ciphertext);
            txt_ciphertext.setCaretPosition(0);
            lbl_status.setText("Đã mã hóa RSA-AES (" + ciphertext.length() + " ký tự Base64). "
                    + HistoryDao.tryInsert("RSA-AES", "ENCRYPT", plaintext.length(), true));
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA-AES", "ENCRYPT", plaintext.length(), false);
            JOptionPane.showMessageDialog(this, "Mã hóa thất bại: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDecrypt() {
        String ciphertext = txt_ciphertext.getText();
        if (ciphertext.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");
            return;
        }
        try {
            String plaintext = hybrid.decrypt(ciphertext);
            txt_plaintext.setText(plaintext);
            txt_plaintext.setCaretPosition(0);
            lbl_status.setText("Đã giải mã RSA-AES. " + HistoryDao.tryInsert("RSA-AES", "DECRYPT", ciphertext.length(), true));
        } catch (Exception ex) {
            HistoryDao.tryInsert("RSA-AES", "DECRYPT", ciphertext.length(), false);
            lbl_status.setText("Giải mã RSA-AES THẤT BẠI (sai khóa hoặc bản mã bị sửa).");
            JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai khóa riêng hoặc bản mã bị sửa.\n" + ex,
                    "Giải mã thất bại", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onTamper() {
        String c = txt_ciphertext.getText();
        if (c.length() < 400) {
            JOptionPane.showMessageDialog(this, "Hãy Encrypt trước.");
            return;
        }
        int i = c.length() / 2; // một ký tự ở giữa phần dữ liệu AES
        char replaced = c.charAt(i) == 'A' ? 'B' : 'A';
        txt_ciphertext.setText(c.substring(0, i) + replaced + c.substring(i + 1));
        lbl_status.setText("Đã sửa ký tự thứ " + i + " của bản mã. Bấm Decrypt để xem AES-GCM phát hiện.");
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_RSA_AES().setVisible(true));
    }
}
