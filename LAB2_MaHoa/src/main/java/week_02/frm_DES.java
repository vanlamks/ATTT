package week_02;

/** Bài 2.1 - Mật mã DES. */
public class frm_DES extends CipherFormBase {

    public frm_DES() {
        super("DES Cipher", "MẬT MÃ DES", "DES", "12345678", "Đúng 8 ký tự không dấu (8 byte)", "des_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) throws Exception {
        return DESCipher.encrypt(plaintext, key);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) throws Exception {
        return DESCipher.decrypt(ciphertext, key);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_DES().setVisible(true));
    }
}
