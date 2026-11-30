package week_02;

/** Bài 2.2 - Mật mã TripleDES (3DES). */
public class frm_TripleDES extends CipherFormBase {

    public frm_TripleDES() {
        super("TripleDES Cipher", "MẬT MÃ TRIPLEDES (3DES)", "TripleDES",
                "123456789012345678901234", "Đúng 24 ký tự (24 byte)", "tripledes_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) throws Exception {
        return TripleDESCipher.encrypt(plaintext, key);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) throws Exception {
        return TripleDESCipher.decrypt(ciphertext, key);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_TripleDES().setVisible(true));
    }
}
