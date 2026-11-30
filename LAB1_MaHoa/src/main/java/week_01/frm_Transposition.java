package week_01;

/** Bài 1.5 - Mật mã hoán vị cột (Transposition). */
public class frm_Transposition extends CipherFormBase {

    public frm_Transposition() {
        super("Transposition Cipher", "MẬT MÃ HOÁN VỊ CỘT (TRANSPOSITION)", "2,3,1",
                "Thứ tự đọc cột, cách nhau dấu phẩy, ví dụ 2,3,1", "transposition_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) {
        int[] k = TranspositionCipher.parseKey(key);
        return TranspositionCipher.encrypt(plaintext, k);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) {
        int[] k = TranspositionCipher.parseKey(key);
        return TranspositionCipher.decrypt(ciphertext, k);
    }

    @Override
    protected String statusEncrypt(String key) {
        return "Đã mã hóa với " + TranspositionCipher.parseKey(key).length + " cột.";
    }

    @Override
    protected String statusDecrypt(String key) {
        return "Đã giải mã với " + TranspositionCipher.parseKey(key).length + " cột.";
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Transposition().setVisible(true));
    }
}
