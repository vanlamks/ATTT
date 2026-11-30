package week_03;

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
import javax.swing.border.EmptyBorder;

/** Bài 3.5 - Chữ ký số ECDSA (SHA256withECDSA, secp256r1). */
public class frm_ECC_Signature extends JFrame {

    private final ECCSignature ecdsa = new ECCSignature();

    private final JTextArea txt_public = new JTextArea(2, 55);
    private final JTextArea txt_private = new JTextArea(2, 55);
    private final JButton btn_generate = new JButton("Generate Keys");
    private final JButton btn_savekeys = new JButton("Save Keys");
    private final JButton btn_loadkeys = new JButton("Load Keys");
    private final JTextArea txt_message = new JTextArea(2, 50);
    private final JTextArea txt_signature = new JTextArea(2, 50);
    private final JButton btn_sign = new JButton("Sign");
    private final JButton btn_verify = new JButton("Verify");
    private final JLabel lbl_result = new JLabel(" ");
    private final JLabel lbl_status = new JLabel("Bấm Generate Keys hoặc Load Keys.");

    public frm_ECC_Signature() {
        super("ECDSA Signature");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("CHỮ KÝ SỐ ECDSA (SHA256withECDSA)");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridwidth = 4; root.add(heading, c);

        c.gridwidth = 1;
        c.gridy = row++; c.gridx = 0; c.gridwidth = 4; root.add(new JLabel("Public key:"), c);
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

        c.gridy = row++; root.add(new JLabel("Message:"), c);
        txt_message.setLineWrap(true);
        txt_message.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_message), c);

        c.gridy = row++; root.add(new JLabel("Signature:"), c);
        txt_signature.setLineWrap(true);
        txt_signature.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_signature), c);

        c.gridwidth = 1;
        JPanel buttons = new JPanel();
        buttons.add(btn_sign);
        buttons.add(btn_verify);
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        buttons.add(lbl_result);
        c.gridwidth = 4; c.gridx = 0;
        c.gridy = row++; root.add(buttons, c);

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_generate.addActionListener(e -> onGenerate());
        btn_savekeys.addActionListener(e -> onSaveKeys());
        btn_loadkeys.addActionListener(e -> onLoadKeys());
        btn_sign.addActionListener(e -> onSign());
        btn_verify.addActionListener(e -> onVerify());
    }

    private void showKeys() {
        txt_public.setText(ecdsa.getPublicKeyBase64());
        txt_private.setText(ecdsa.getPrivateKeyBase64());
        txt_public.setCaretPosition(0);
        txt_private.setCaretPosition(0);
    }

    private void onGenerate() {
        try {
            ecdsa.generateKeys();
            showKeys();
            lbl_status.setText("Đã tạo cặp khóa mới. Chữ ký cũ sẽ không dùng được với khóa mới.");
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
        String path = FileTextIO.saveString(this, content, "ecdsa_keys.txt");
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
            ecdsa.loadKeys(keys[0], keys[1]);
            txt_public.setText(keys[0]);
            txt_private.setText(keys[1]);
            lbl_status.setText("Đã nạp khóa từ tệp.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Tệp khóa không hợp lệ: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onSign() {
        String message = txt_message.getText();
        try {
            txt_signature.setText(ecdsa.sign(message));
            lbl_result.setText("");
            lbl_status.setText("Đã ký bằng KHÓA RIÊNG. " + HistoryDao.tryInsert("ECDSA", "SIGN", message.length(), true));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ký thất bại: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onVerify() {
        String message = txt_message.getText();
        try {
            boolean ok = ecdsa.verify(message, txt_signature.getText());
            lbl_result.setText(ok ? "VALID" : "INVALID");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
            lbl_status.setText("Đã xác minh bằng KHÓA CÔNG KHAI. " + HistoryDao.tryInsert("ECDSA", "VERIFY", message.length(), ok));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Xác minh thất bại: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_ECC_Signature().setVisible(true));
    }
}
