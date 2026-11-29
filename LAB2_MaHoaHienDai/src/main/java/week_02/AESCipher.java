
package week_02;

import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * AES-256 chế độ GCM.
 * Khóa AES 256 bit được tạo từ mật khẩu
 * bằng PBKDF2 với salt ngẫu nhiên.
 *
 * Bản mã = Base64(
 * salt 16 byte || nonce 12 byte
 * || dữ liệu mã hóa + tag 16 byte).
 */
public final class AESCipher {

    private static final int ITERATIONS = 120_000;

    private AESCipher() {
    }

    /** Mã hóa bản rõ bằng AES-256-GCM. */
    public static String encrypt(
            String plaintext,
            String password) throws Exception {

        // Kiểm tra mật khẩu không rỗng
        CipherUtil.requireKey(password);

        // Sinh salt và nonce ngẫu nhiên
        byte[] salt = CipherUtil.randomBytes(16);
        byte[] nonce = CipherUtil.randomBytes(12);

        // Dẫn xuất khóa AES 256 bit bằng PBKDF2
        byte[] key = CipherUtil.pbkdf2(
                password.toCharArray(),
                salt,
                ITERATIONS,
                256);

        // Khởi tạo thuật toán AES-GCM
        Cipher cipher =
                Cipher.getInstance("AES/GCM/NoPadding");

        cipher.init(
                Cipher.ENCRYPT_MODE,
                new SecretKeySpec(key, "AES"),
                new GCMParameterSpec(128, nonce));

        // Mã hóa dữ liệu và tạo Authentication Tag
        byte[] encrypted =
                cipher.doFinal(CipherUtil.utf8(plaintext));

        // Ghép salt, nonce và dữ liệu mã hóa
        return CipherUtil.b64(
                CipherUtil.concat(
                        CipherUtil.concat(salt, nonce),
                        encrypted));
    }

    /** Giải mã bản mã AES-256-GCM. */
    public static String decrypt(
            String ciphertext,
            String password) throws Exception {

        // Kiểm tra mật khẩu không rỗng
        CipherUtil.requireKey(password);

        // Chuyển Base64 về mảng byte
        byte[] all = CipherUtil.fromB64(ciphertext);

        // Kiểm tra độ dài bản mã tối thiểu
        if (all.length < 16 + 12 + 16) {
            throw new IllegalArgumentException(
                    "Bản mã AES quá ngắn hoặc bị hỏng.");
        }

        // Tách salt 16 byte
        byte[] salt = Arrays.copyOfRange(
                all, 0, 16);

        // Tách nonce 12 byte
        byte[] nonce = Arrays.copyOfRange(
                all, 16, 28);

        // Tách dữ liệu mã hóa và Authentication Tag
        byte[] data = Arrays.copyOfRange(
                all, 28, all.length);

        // Tạo lại khóa AES từ mật khẩu và salt
        byte[] key = CipherUtil.pbkdf2(
                password.toCharArray(),
                salt,
                ITERATIONS,
                256);

        // Khởi tạo thuật toán giải mã
        Cipher cipher =
                Cipher.getInstance("AES/GCM/NoPadding");

        cipher.init(
                Cipher.DECRYPT_MODE,
                new SecretKeySpec(key, "AES"),
                new GCMParameterSpec(128, nonce));

        // Giải mã và kiểm tra tính toàn vẹn
        return CipherUtil.text(cipher.doFinal(data));
    }
}
