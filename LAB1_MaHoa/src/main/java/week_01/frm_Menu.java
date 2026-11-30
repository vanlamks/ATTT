package week_01;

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

    private final JButton btn_caesar = new JButton("1.1 Caesar");
    private final JButton btn_vigenere = new JButton("1.2 Vigenère");
    private final JButton btn_railfence = new JButton("1.3 Rail Fence");
    private final JButton btn_playfair = new JButton("1.4 Playfair");
    private final JButton btn_transposition = new JButton("1.5 Transposition");
    private final JButton btn_autokey = new JButton("1.6 Autokey");
    private final JButton btn_tonghop = new JButton("Nâng cao 01 - Tổng hợp");
    private final JButton btn_tancong = new JButton("Nâng cao 02 - Tấn công");
    private final JButton btn_lichsu = new JButton("Xem lịch sử (CSDL cục bộ)");

    public frm_Menu() {
        super("LAB 1 - Mã hóa đối xứng cổ điển");
        // Riêng frm_Menu giữ EXIT_ON_CLOSE (mặc định) - các form con dùng DISPOSE.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(18, 20, 18, 20));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        int row = 0;

        JLabel heading = new JLabel("LAB 1 - MÃ HÓA ĐỐI XỨNG CỔ ĐIỂN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        c.gridy = row++; root.add(heading, c);

        JLabel sub = new JLabel("Chọn một bài để mở form tương ứng:");
        c.gridy = row++; root.add(sub, c);

        JPanel grid = new JPanel(new GridLayout(0, 2, 10, 10));
        grid.add(btn_caesar);
        grid.add(btn_vigenere);
        grid.add(btn_railfence);
        grid.add(btn_playfair);
        grid.add(btn_transposition);
        grid.add(btn_autokey);
        grid.add(btn_tonghop);
        grid.add(btn_tancong);
        grid.add(btn_lichsu);
        c.gridy = row++; root.add(grid, c);

        JLabel note = new JLabel("Mỗi form mở ra là một cửa sổ riêng; đóng form con không làm tắt chương trình.");
        c.gridy = row++; root.add(note, c);

        setContentPane(root);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);

        btn_caesar.addActionListener(e -> new frm_Caesar().setVisible(true));
        btn_vigenere.addActionListener(e -> new frm_Vigenere().setVisible(true));
        btn_railfence.addActionListener(e -> new frm_RailFence().setVisible(true));
        btn_playfair.addActionListener(e -> new frm_Playfair().setVisible(true));
        btn_transposition.addActionListener(e -> new frm_Transposition().setVisible(true));
        btn_autokey.addActionListener(e -> new frm_Autokey().setVisible(true));
        btn_tonghop.addActionListener(e -> new frm_TongHop().setVisible(true));
        btn_tancong.addActionListener(e -> new frm_TanCong().setVisible(true));
        btn_lichsu.addActionListener(e -> new frm_LichSu().setVisible(true));
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
