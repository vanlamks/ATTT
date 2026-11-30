package week_01;

/** Bài 1.6 - Mật mã Autokey. */
public class frm_Autokey extends CipherFormBase {

    public frm_Autokey() {
        super("Autokey Cipher", "MẬT MÃ AUTOKEY", "KEY", "Khóa mồi chỉ gồm chữ A-Z, ví dụ KEY", "autokey_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) {
        return AutokeyCipher.encrypt(plaintext, key);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) {
        return AutokeyCipher.decrypt(ciphertext, key);
    }

    @Override
    protected String statusEncrypt(String key) {
        return "Đã mã hóa Autokey với khóa mồi " + key + ".";
    }

    @Override
    protected String statusDecrypt(String key) {
        return "Đã giải mã Autokey với khóa mồi " + key + ".";
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Autokey().setVisible(true));
    }
}
