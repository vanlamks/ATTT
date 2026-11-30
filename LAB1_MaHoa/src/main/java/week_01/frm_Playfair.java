package week_01;

import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/** Bài 1.4 - Mật mã Playfair (có thêm nút sinh ma trận khóa 5x5). */
public class frm_Playfair extends CipherFormBase {

    private final JTextArea txt_matrix = new JTextArea(5, 9);
    private final JButton btn_matrix = new JButton("Generate Key Matrix");

    public frm_Playfair() {
        super("Playfair Cipher", "MẬT MÃ PLAYFAIR", "KEYWORD", "Chỉ gồm chữ A-Z, ví dụ KEYWORD", "playfair_ciphertext.txt");
        btn_matrix.addActionListener(e -> onGenerateMatrix());
    }

    @Override
    protected JPanel extraPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Key Matrix:"));
        txt_matrix.setEditable(false);
        txt_matrix.setLineWrap(false);
        txt_matrix.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        panel.add(new JScrollPane(txt_matrix));
        panel.add(btn_matrix);
        return panel;
    }

    private void onGenerateMatrix() {
        try {
            txt_matrix.setText(PlayfairCipher.getKeyMatrix(txt_key.getText()));
            txt_matrix.setCaretPosition(0);
            lbl_status.setText("Đã tạo ma trận khóa 5x5 (I và J dùng chung ô).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Khóa không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    protected String doEncrypt(String plaintext, String key) {
        return PlayfairCipher.encrypt(plaintext, key);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) {
        return PlayfairCipher.decrypt(ciphertext, key);
    }

    @Override
    protected String statusEncrypt(String key) {
        return "Đã mã hóa Playfair (bỏ dấu cách, J -> I, chèn X).";
    }

    @Override
    protected String statusDecrypt(String key) {
        return "Đã giải mã Playfair (còn ký tự đệm X).";
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Playfair().setVisible(true));
    }
}
