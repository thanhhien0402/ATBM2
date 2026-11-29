
package week_02;

import java.security.MessageDigest;
import java.util.Arrays;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

/**
 * Twofish (thư viện BouncyCastle).
 * Chế độ CBC, đệm PKCS7.
 * Khóa 256 bit = SHA-256(Key).
 * IV 16 byte, nhập dạng HEX (32 ký tự).
 * Giải mã cần đúng Key và đúng IV.
 */
public final class TwofishCipher {

    private TwofishCipher() {
    }

    /** Sinh IV ngẫu nhiên 16 byte. */
    public static String newIv() {
        return CipherUtil.hex(
                CipherUtil.randomBytes(16));
    }

    /** Hàm dùng chung cho mã hóa và giải mã. */
    private static byte[] run(
            boolean encrypt,
            byte[] input,
            String key,
            String ivHex) throws Exception {

        // Kiểm tra khóa
        CipherUtil.requireKey(key);

        // Chuyển IV từ HEX sang byte
        byte[] iv = CipherUtil.fromHex(ivHex);

        if (iv.length != 16) {
            throw new IllegalArgumentException(
                    "IV phải đúng 16 byte = 32 ký tự HEX. "
                    + "Bấm Generate IV để tạo.");
        }

        // Tạo khóa 256 bit bằng SHA-256
        byte[] k = MessageDigest
                .getInstance("SHA-256")
                .digest(CipherUtil.utf8(key));

        // Khởi tạo Twofish CBC, đệm PKCS7
        BufferedBlockCipher cipher =
                new PaddedBufferedBlockCipher(
                        CBCBlockCipher.newInstance(
                                new TwofishEngine()));

        cipher.init(
                encrypt,
                new ParametersWithIV(
                        new KeyParameter(k), iv));

        // Thực hiện mã hóa hoặc giải mã
        byte[] out =
                new byte[cipher.getOutputSize(input.length)];

        int len = cipher.processBytes(
                input, 0, input.length, out, 0);

        len += cipher.doFinal(out, len);

        return Arrays.copyOf(out, len);
    }

    /** Mã hóa Twofish, trả về chuỗi Base64. */
    public static String encrypt(
            String plaintext,
            String key,
            String ivHex) throws Exception {

        return CipherUtil.b64(
                run(true,
                        CipherUtil.utf8(plaintext),
                        key, ivHex));
    }

    /** Giải mã Twofish. */
    public static String decrypt(
            String ciphertext,
            String key,
            String ivHex) throws Exception {

        return CipherUtil.text(
                run(false,
                        CipherUtil.fromB64(ciphertext),
                        key, ivHex));
    }

    /** Tạo nội dung file lưu IV và bản mã. */
    public static String toFile(
            String ivHex, String ciphertext) {

        return "IV=" + ivHex.trim()
                + "\n" + ciphertext.trim() + "\n";
    }

    /** Đọc IV và bản mã từ nội dung file. */
    public static String[] fromFile(String content) {

        String[] lines =
                content.trim().split("\\R", 2);

        if (lines.length < 2
                || !lines[0].startsWith("IV=")) {

            throw new IllegalArgumentException(
                    "Tệp không đúng định dạng: "
                    + "dòng 1 phải là IV=..., "
                    + "dòng 2 là bản mã.");
        }

        return new String[]{
            lines[0].substring(3).trim(),
            lines[1].trim()
        };
    }
}
