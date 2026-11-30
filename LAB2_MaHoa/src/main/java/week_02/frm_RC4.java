package week_02;

/** Bài 2.4 - Mật mã dòng RC4. */
public class frm_RC4 extends CipherFormBase {

    public frm_RC4() {
        super("RC4 Cipher", "MẬT MÃ DÒNG RC4", "RC4", "Key", "1 - 256 byte; bản mã hiển thị dạng HEX", "rc4_ciphertext.txt");
    }

    @Override
    protected String doEncrypt(String plaintext, String key) throws Exception {
        return RC4Cipher.encrypt(plaintext, key);
    }

    @Override
    protected String doDecrypt(String ciphertext, String key) throws Exception {
        return RC4Cipher.decrypt(ciphertext, key);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> new frm_RC4().setVisible(true));
    }
}
