package week_02;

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

    private final JButton btn_des = new JButton("2.1 DES");
    private final JButton btn_tripledes = new JButton("2.2 TripleDES");
    private final JButton btn_aes = new JButton("2.3 AES + Login");
    private final JButton btn_rc4 = new JButton("2.4 RC4");
    private final JButton btn_twofish = new JButton("2.5 Twofish");
    private final JButton btn_aesctr = new JButton("2.6 Nâng cao - AES-CTR");
    private final JButton btn_history = new JButton("Xem lịch sử (CSDL cục bộ)");

    public frm_Menu() {
        super("LAB 2 - Mã hóa đối xứng hiện đại");
        // Riêng frm_Menu giữ EXIT_ON_CLOSE (mặc định) - các form con dùng DISPOSE.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(18, 20, 18, 20));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("LAB 2 - MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        c.gridy = row++; root.add(heading, c);

        JLabel sub = new JLabel("Chọn một bài để mở form tương ứng:");
        c.gridy = row++; root.add(sub, c);

        JPanel grid = new JPanel(new GridLayout(0, 2, 10, 10));
        grid.add(btn_des);
        grid.add(btn_tripledes);
        grid.add(btn_aes);
        grid.add(btn_rc4);
        grid.add(btn_twofish);
        grid.add(btn_aesctr);
        grid.add(btn_history);
        c.gridy = row++; root.add(grid, c);

        JLabel note = new JLabel("Bài nâng cao 02 (AES-CBC) viết bằng Python: chạy tệp 04_PYTHON/aes_cbc_gui.py.");
        note.setForeground(new Color(90, 90, 90));
        c.gridy = row++; root.add(note, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_des.addActionListener(e -> new frm_DES().setVisible(true));
        btn_tripledes.addActionListener(e -> new frm_TripleDES().setVisible(true));
        btn_aes.addActionListener(e -> new frm_AES().setVisible(true));
        btn_rc4.addActionListener(e -> new frm_RC4().setVisible(true));
        btn_twofish.addActionListener(e -> new frm_Twofish().setVisible(true));
        btn_aesctr.addActionListener(e -> new frm_AES_CTR().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
