package week_01;

/** Bài 1.2 - Mật mã Vigenère. */
public class frm_Vigenere extends CipherFormBase {

    public frm_Vigenere() {
        super("Vigenere Cipher", "MẬT MÃ VIGENÈRE", "KEY", "Chỉ gồm chữ A-Z, ví dụ KEY", "vigenere_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) {
        return VigenereCipher.encrypt(plaintext, key);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) {
        return VigenereCipher.decrypt(ciphertext, key);
    }

    @Override
    protected String statusEncrypt(String key) {
        return "Đã mã hóa Vigenère với khóa " + key + ".";
    }

    @Override
    protected String statusDecrypt(String key) {
        return "Đã giải mã Vigenère với khóa " + key + ".";
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_Vigenere().setVisible(true));
    }
}
