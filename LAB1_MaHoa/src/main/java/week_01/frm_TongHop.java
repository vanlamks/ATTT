package week_01;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/** Bài nâng cao 01 - Chương trình tổng hợp 6 thuật toán + lưu lịch sử SQL Server. */
public class frm_TongHop extends JFrame {

    private final JComboBox<String> cbo_algorithm = new JComboBox<>(CipherTongHop.ALGORITHMS);
    private final JLabel lbl_hint = new JLabel("Khóa mẫu: 3");
    private final JTextArea txt_plaintext = new JTextArea(3, 45);
    private final JTextField txt_key = new JTextField("3", 20);
    private final JTextArea txt_ciphertext = new JTextArea(3, 45);
    private final JButton btn_encrypt = new JButton("Encrypt");
    private final JButton btn_decrypt = new JButton("Decrypt");
    private final JButton btn_open = new JButton("Open File");
    private final JButton btn_save = new JButton("Save File");
    private final JButton btn_history = new JButton("Xem lịch sử");
    private final JLabel lbl_status = new JLabel("Sẵn sàng.");

    public frm_TongHop() {
        super("Chương trình tổng hợp - 6 thuật toán");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(14, 16, 14, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("CHƯƠNG TRÌNH TỔNG HỢP 6 THUẬT TOÁN CỔ ĐIỂN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        c.gridy = row++; c.gridx = 0; c.gridwidth = 3; root.add(heading, c);

        c.gridwidth = 1;
        c.gridy = row; c.gridx = 0; root.add(new JLabel("Thuật toán:"), c);
        c.gridx = 1; root.add(cbo_algorithm, c);
        lbl_hint.setForeground(new Color(90, 90, 90));
        c.gridx = 2; root.add(lbl_hint, c);
        row++;

        c.gridy = row++; c.gridx = 0; c.gridwidth = 3; root.add(new JLabel("Plaintext:"), c);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_plaintext), c);

        c.gridwidth = 1;
        c.gridy = row; c.gridx = 0; root.add(new JLabel("Key:"), c);
        c.gridx = 1; c.gridwidth = 2; root.add(txt_key, c);
        row++;

        c.gridwidth = 3; c.gridx = 0;
        c.gridy = row++; root.add(new JLabel("Ciphertext:"), c);
        txt_ciphertext.setLineWrap(true);
        txt_ciphertext.setWrapStyleWord(true);
        c.gridy = row++; root.add(new JScrollPane(txt_ciphertext), c);

        JPanel buttons = new JPanel();
        buttons.add(btn_encrypt);
        buttons.add(btn_decrypt);
        buttons.add(btn_open);
        buttons.add(btn_save);
        buttons.add(btn_history);
        c.gridy = row++; root.add(buttons, c);

        c.gridy = row++; root.add(lbl_status, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        cbo_algorithm.addActionListener(e -> onAlgorithmChanged());
        btn_encrypt.addActionListener(e -> onEncrypt());
        btn_decrypt.addActionListener(e -> onDecrypt());
        btn_open.addActionListener(e -> onOpen());
        btn_save.addActionListener(e -> onSave());
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    private void onAlgorithmChanged() {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        txt_key.setText(CipherTongHop.sampleKey(algorithm));
        lbl_hint.setText("Khóa mẫu: " + CipherTongHop.sampleKey(algorithm));
    }

    private void onEncrypt() {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        String input = txt_plaintext.getText();
        try {
            String result = CipherTongHop.encrypt(algorithm, input, txt_key.getText());
            txt_ciphertext.setText(result);
            String saved = HistoryDao.tryInsert(algorithm, "ENCRYPT", input, result);
            lbl_status.setText("Đã mã hóa " + algorithm + ". " + saved);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDecrypt() {
        String algorithm = (String) cbo_algorithm.getSelectedItem();
        String input = txt_ciphertext.getText();
        try {
            String result = CipherTongHop.decrypt(algorithm, input, txt_key.getText());
            txt_plaintext.setText(result);
            String saved = HistoryDao.tryInsert(algorithm, "DECRYPT", input, result);
            lbl_status.setText("Đã giải mã " + algorithm + ". " + saved);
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
        String path = FileTextIO.saveText(this, txt_ciphertext, "ciphertext.txt");
        if (path != null) {
            lbl_status.setText("Đã lưu tệp: " + path);
        }
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_TongHop().setVisible(true));
    }
}
