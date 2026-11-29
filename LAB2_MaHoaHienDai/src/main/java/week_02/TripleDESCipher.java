
package week_02;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * TripleDES (3DES = DES 3 lần: mã - giải - mã).
 * Khóa 24 byte = 3 khóa DES.
 * Chế độ CBC, đệm PKCS5.
 * Bản mã = Base64(IV 8 byte || dữ liệu mã hóa).
 * Chỉ sử dụng để học tập.
 */
public final class TripleDESCipher {

    private static final String TRANSFORMATION =
            "DESede/CBC/PKCS5Padding";

    private TripleDESCipher() {
    }

    /** Kiểm tra và tạo khóa TripleDES. */
    private static SecretKeySpec key(String key) {

        CipherUtil.requireKey(key);

        byte[] k = CipherUtil.utf8(key);

        if (k.length != 24) {
            throw new IllegalArgumentException(
                    "Khóa DESede phải đúng 24 byte "
                    + "(gõ 24 ký tự không dấu). "
                    + "Hiện có " + k.length + " byte.");
        }

        return new SecretKeySpec(k, "DESede");
    }

    /** Mã hóa bản rõ bằng TripleDES. */
    public static String encrypt(
            String plaintext,
            String key) throws Exception {

        // Sinh IV ngẫu nhiên 8 byte
        byte[] iv = CipherUtil.randomBytes(8);

        // Khởi tạo thuật toán TripleDES
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);

        cipher.init(
                Cipher.ENCRYPT_MODE,
                key(key),
                new IvParameterSpec(iv));

        // Mã hóa dữ liệu
        byte[] encrypted =
                cipher.doFinal(CipherUtil.utf8(plaintext));

        // Ghép IV và bản mã, chuyển sang Base64
        return CipherUtil.b64(
                CipherUtil.concat(iv, encrypted));
    }

    /** Giải mã bản mã TripleDES. */
    public static String decrypt(
            String ciphertext,
            String key) throws Exception {

        // Chuyển Base64 về mảng byte
        byte[] all = CipherUtil.fromB64(ciphertext);

        if (all.length < 8 + 8) {
            throw new IllegalArgumentException(
                    "Bản mã quá ngắn hoặc bị hỏng.");
        }

        // Tách 8 byte đầu làm IV
        byte[] iv = java.util.Arrays.copyOfRange(
                all, 0, 8);

        // Tách dữ liệu đã mã hóa
        byte[] data = java.util.Arrays.copyOfRange(
                all, 8, all.length);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);

        cipher.init(
                Cipher.DECRYPT_MODE,
                key(key),
                new IvParameterSpec(iv));

        // Giải mã và khôi phục văn bản UTF-8
        return CipherUtil.text(cipher.doFinal(data));
    }
}
