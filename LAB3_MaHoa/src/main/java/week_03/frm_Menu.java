package week_03;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/** Cửa sổ chính (chạy khi bấm Run Project / F6, theo exec.mainClass trong pom.xml). */
public class frm_Menu extends JFrame {

    private final JButton btn_rsa = new JButton("3.2 RSA (Swing)");
    private final JButton btn_ecc = new JButton("3.3 ECC");
    private final JButton btn_rsaaes = new JButton("3.4 RSA + AES");
    private final JButton btn_signature = new JButton("3.5 Chữ ký ECDSA");
    private final JButton btn_history = new JButton("Xem lịch sử (CSDL cục bộ)");

    public frm_Menu() {
        super("LAB 3 - Mã hóa khóa công khai");
        // Riêng frm_Menu giữ EXIT_ON_CLOSE (mặc định) - các form con dùng DISPOSE.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(18, 20, 18, 20));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("LAB 3 - MÃ HÓA KHÓA CÔNG KHAI");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        c.gridy = row++; root.add(heading, c);

        JLabel sub = new JLabel("Chọn một bài để mở form (bài 3.1 chạy RSADemo.java bằng Run File):");
        c.gridy = row++; root.add(sub, c);

        JPanel grid = new JPanel(new GridLayout(0, 2, 10, 10));
        grid.add(btn_rsa);
        grid.add(btn_ecc);
        grid.add(btn_rsaaes);
        grid.add(btn_signature);
        grid.add(btn_history);
        c.gridy = row++; root.add(grid, c);

        JLabel note = new JLabel("Bài 3.1 (RSA console): mở RSADemo.java trong IDE rồi Run File (Shift+F6).");
        note.setForeground(new Color(90, 90, 90));
        c.gridy = row++; root.add(note, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_rsa.addActionListener(e -> new frm_RSA().setVisible(true));
        btn_ecc.addActionListener(e -> new frm_ECC().setVisible(true));
        btn_rsaaes.addActionListener(e -> new frm_RSA_AES().setVisible(true));
        btn_signature.addActionListener(e -> new frm_ECC_Signature().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
