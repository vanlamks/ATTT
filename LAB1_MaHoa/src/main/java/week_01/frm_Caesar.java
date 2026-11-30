package week_01;

/** Bài 1.1 - Mật mã Caesar. */
public class frm_Caesar extends CipherFormBase {

    public frm_Caesar() {
        super("Caesar Cipher", "MẬT MÃ CAESAR", "3", "Số nguyên, ví dụ 3", "caesar_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) {
        int k = Integer.parseInt(key);
        return CaesarCipher.encrypt(plaintext, k);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) {
        int k = Integer.parseInt(key);
        return CaesarCipher.decrypt(ciphertext, k);
    }

    @Override
    protected String statusEncrypt(String key) {
        return "Đã mã hóa với khóa k = " + key + ".";
    }

    @Override
    protected String statusDecrypt(String key) {
        return "Đã giải mã với khóa k = " + key + ".";
    }

    @Override
    protected String numberErrorMessage() {
        return "Khóa Caesar phải là số nguyên, ví dụ 3.";
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Caesar().setVisible(true));
    }
}
