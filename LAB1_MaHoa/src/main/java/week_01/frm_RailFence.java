package week_01;

/** Bài 1.3 - Mật mã Rail Fence (hàng rào). */
public class frm_RailFence extends CipherFormBase {

    public frm_RailFence() {
        super("Rail Fence Cipher", "MẬT MÃ RAIL FENCE", "3", "Số hàng (rails) >= 2, ví dụ 3", "railfence_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) {
        int rails = Integer.parseInt(key);
        return RailFenceCipher.encrypt(plaintext, rails);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) {
        int rails = Integer.parseInt(key);
        return RailFenceCipher.decrypt(ciphertext, rails);
    }

    @Override
    protected String statusEncrypt(String key) {
        return "Đã mã hóa với " + key + " hàng.";
    }

    @Override
    protected String statusDecrypt(String key) {
        return "Đã giải mã với " + key + " hàng.";
    }

    @Override
    protected String numberErrorMessage() {
        return "Số hàng phải là số nguyên, ví dụ 3.";
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_RailFence().setVisible(true));
    }
}
