
package week_02;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * DES - khối 64 bit, khóa thực tế 56 bit.
 * Chế độ CBC, đệm PKCS5.
 * Bản mã = Base64(IV 8 byte || dữ liệu mã hóa).
 * Chỉ sử dụng để học tập.
 */
public final class DESCipher {

    private static final String TRANSFORMATION =
            "DES/CBC/PKCS5Padding";

    private DESCipher() {
    }

    /** Kiểm tra và tạo khóa DES. */
    private static SecretKeySpec key(String key) {

        CipherUtil.requireKey(key);

        byte[] k = CipherUtil.utf8(key);

        if (k.length != 8) {
            throw new IllegalArgumentException(
                    "Khóa DES phải đúng 8 byte "
                    + "(gõ 8 ký tự không dấu). "
                    + "Hiện có " + k.length + " byte.");
        }

        return new SecretKeySpec(k, "DES");
    }

    /** Mã hóa bản rõ bằng DES. */
    public static String encrypt(
            String plaintext,
            String key) throws Exception {

        // Sinh IV ngẫu nhiên 8 byte
        byte[] iv = CipherUtil.randomBytes(8);

        // Khởi tạo thuật toán DES
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);

        cipher.init(
                Cipher.ENCRYPT_MODE,
                key(key),
                new IvParameterSpec(iv));

        // Mã hóa dữ liệu
        byte[] encrypted =
                cipher.doFinal(CipherUtil.utf8(plaintext));

        // Ghép IV với bản mã và chuyển sang Base64
        return CipherUtil.b64(
                CipherUtil.concat(iv, encrypted));
    }

    /** Giải mã bản mã DES. */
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

        // Phần còn lại là dữ liệu đã mã hóa
        byte[] data = java.util.Arrays.copyOfRange(
                all, 8, all.length);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);

        cipher.init(
                Cipher.DECRYPT_MODE,
                key(key),
                new IvParameterSpec(iv));

        // Giải mã và chuyển về văn bản UTF-8
        return CipherUtil.text(cipher.doFinal(data));
    }
}
