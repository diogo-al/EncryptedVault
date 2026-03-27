import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class Encrypt {
    private String key;
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    public Encrypt(String key) {this.key = key;}

    public String encrypt(String data) throws Exception {
        //AES needs a 256 bits key so we need to transform the key that we received
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = digest.digest(key.getBytes("UTF-8"));

        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");
        //configure the principal java encryption library
        Cipher cipher = Cipher.getInstance(ALGORITHM);

        //This secures that if we encrypt the same password two times the output will be different
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv); //unlikely the default Random method SecureRandom is impossible to know what is going to appear
        IvParameterSpec ivSpec = new IvParameterSpec(iv); //turns the random trash so cipher can read it as a setting

        cipher.init(Cipher.ENCRYPT_MODE, secretKey,ivSpec);
        byte[] encrypted = cipher.doFinal(data.getBytes());

        return Base64.getEncoder().encodeToString(iv) + ":" + Base64.getEncoder().encodeToString(encrypted);
    }

    public String decrypt(String encryptedData) throws Exception {
        //Preparing the key
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = digest.digest(key.getBytes("UTF-8"));
        SecretKeySpec secretKey = new SecretKeySpec(keyBytes, "AES");

        // Separate the iv from the encrypted password
        String[] parts = encryptedData.split(":");
        byte[] iv = Base64.getDecoder().decode(parts[0]);
        byte[] cipherText = Base64.getDecoder().decode(parts[1]);

        // configure the iv
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        // configure cipher
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);

        // get decrypted message
        byte[] decryptedBytes = cipher.doFinal(cipherText);
        return new String(decryptedBytes, "UTF-8");
    }
}
