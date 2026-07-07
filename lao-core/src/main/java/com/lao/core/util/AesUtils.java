package com.lao.core.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.util.Base64;
import java.util.Objects;

@Slf4j
@UtilityClass
public class AesUtils {

  private static final String SECRET_KEY = "Wqdn7mGenE8WtS77l7iWfYgS6sPyLYbMsYokS5DzmhWPFHd5Hs";

  // Function to encrypt a string using AES
  public static String encrypt(String plainText) throws Exception {
    if(Objects.isNull(plainText) || plainText.isEmpty()) return "";
    // Generate a key spec from the key
    SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY.getBytes(), "AES");

    // Create cipher instance and initialize it for encryption
    Cipher cipher = Cipher.getInstance("AES");
    cipher.init(Cipher.ENCRYPT_MODE, keySpec);

    // Perform encryption
    byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());

    // Return encrypted string in base64 format (to make it readable)
    return Base64.getEncoder().encodeToString(encryptedBytes);
  }

  public static String decrypt(String encryptedText) throws Exception {
    // Generate a key spec from the key
    if(encryptedText.isEmpty()) return "";
    SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY.getBytes(), "AES");

    // Create cipher instance and initialize it for decryption
    Cipher cipher = Cipher.getInstance("AES");
    cipher.init(Cipher.DECRYPT_MODE, keySpec);

    // Perform decryption
    byte[] decodedBytes = Base64.getDecoder().decode(encryptedText);
    byte[] decryptedBytes = cipher.doFinal(decodedBytes);

    // Return decrypted string
    return new String(decryptedBytes);
  }

  public static boolean isEncrypted(String text) {
    if (Objects.isNull(text) || text.isEmpty()) {
      return false;
    }
    try {
      Base64.getDecoder().decode(text);
    } catch (IllegalArgumentException e) {
      log.info("{} is not encrypted", text);
      return false;
    }

    try {
      SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY.getBytes(), "AES");
      Cipher cipher = Cipher.getInstance("AES");
      cipher.init(Cipher.DECRYPT_MODE, keySpec);
      cipher.doFinal(Base64.getDecoder().decode(text));
      log.info("{} is encrypted", text);
      return true;
    } catch (Exception e) {
      log.info("{} is not encrypted", text);
      return false;
    }
  }
}
