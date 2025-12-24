package utils;

import com.google.common.io.BaseEncoding;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.time.Instant;

public class TotpUtil {
	
	public static String getTotp(String secretKey) {
		try {
			byte[] key = BaseEncoding.base32().decode(secretKey.toUpperCase());

            long timeStep = Instant.now().getEpochSecond() / 30;

            byte[] data = new byte[8];
            for (int i = 7; i >= 0; i--) {
                data[i] = (byte) (timeStep & 0xFF);
                timeStep >>= 8;
            }

            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(key, "HmacSHA1"));
            byte[] hash = mac.doFinal(data);

            int offset = hash[hash.length - 1] & 0x0F;
            int binary =
                ((hash[offset] & 0x7F) << 24) |
                ((hash[offset + 1] & 0xFF) << 16) |
                ((hash[offset + 2] & 0xFF) << 8) |
                (hash[offset + 3] & 0xFF);

            int otp = binary % 1_000_000;

            return String.format("%06d", otp);
//			Base32 base32 = new Base32();
//			byte[] keyBytes = base32.decode(secretKey.trim());
//			
//			System.out.println(Arrays.toString(new Base32().decode(ConfigReader.get("totp.secret"))));
//			
//			TOTPGenerator totp = new TOTPGenerator.Builder(keyBytes).build();
//			return totp.now();
		} catch (Exception e) {
			throw new RuntimeException("Unable to genearte TOTP", e);
			// TODO: handle exception
		}
	}
}
