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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/** Bài nâng cao 02 - Phân tích (tấn công) mật mã cổ điển: chỉ dùng cho mục đích học tập. */
public class frm_TanCong extends JFrame {

    private final JTextArea txt_cipher = new JTextArea(2, 45);
    private final JButton btn_bruteforce = new JButton("Brute Force Caesar");
    private final JButton btn_frequency = new JButton("Frequency Analysis");
    private final JTextField txt_known_plain = new JTextField("HELLO", 12);
    private final JTextField txt_known_cipher = new JTextField("RIJVS", 12);
    private final JButton btn_known = new JButton("Known Plaintext (Vigenere)");
    private final JTextArea txt_result = new JTextArea(12, 50);
    private final JLabel lbl_status = new JLabel("Sẵn sàng.");

    public frm_TanCong() {
        super("Phân tích mật mã cổ điển");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("PHÂN TÍCH (TẤN CÔNG) MẬT MÃ CỔ ĐIỂN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridx = 0; c.gridwidth = 4; root.add(heading, c);

        c.gridy = row++; root.add(new JLabel("Ciphertext:"), c);
        txt_cipher.setLineWrap(true);
        txt_cipher.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_cipher), c);

        JPanel row1 = new JPanel();
        row1.add(btn_bruteforce);
        row1.add(btn_frequency);
        c.gridy = row++; root.add(row1, c);

        c.gridwidth = 1;
        JPanel row2 = new JPanel();
        row2.add(new JLabel("Bản rõ đã biết:"));
        row2.add(txt_known_plain);
        row2.add(new JLabel("Bản mã:"));
        row2.add(txt_known_cipher);
        row2.add(btn_known);
        c.gridwidth = 4;
        c.gridy = row++; c.gridx = 0; root.add(row2, c);

        c.gridy = row++; root.add(new JLabel("Kết quả:"), c);
        txt_result.setEditable(false);
        txt_result.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        c.gridy = row++; root.add(new JScrollPane(txt_result), c);

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_bruteforce.addActionListener(e -> onBruteForce());
        btn_frequency.addActionListener(e -> onFrequency());
        btn_known.addActionListener(e -> onKnownPlaintext());
    }

    private void onBruteForce() {
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
            return;
        }
        txt_result.setText(AttackDemos.caesarBruteForce(cipher));
        txt_result.setCaretPosition(0);
        lbl_status.setText("Đã thử đủ 26 khóa Caesar.");
    }

    private void onFrequency() {
        String cipher = txt_cipher.getText().trim();
        if (cipher.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext.");
            return;
        }
        txt_result.setText(AttackDemos.frequency(cipher));
        txt_result.setCaretPosition(0);
        lbl_status.setText("Đã thống kê tần suất chữ cái.");
    }

    private void onKnownPlaintext() {
        try {
            String key = AttackDemos.knownPlaintext(txt_known_plain.getText(), txt_known_cipher.getText());
            txt_result.setText("Khóa Vigenère suy ra từng vị trí: " + key
                    + "\nNếu khóa ngắn hơn bản rõ, khóa sẽ lặp lại (KEY KEY ...).");
            lbl_status.setText("Khóa suy ra: " + key);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_TanCong().setVisible(true));
    }
}
