package com.lao.core.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;
import lombok.experimental.UtilityClass;

@UtilityClass
public class KeyUtils {

  public static String getKey(String filename, boolean isPrivateKey) throws Exception {
    try (InputStream is = KeyUtils.class.getClassLoader().getResourceAsStream(filename)) {
      assert is != null;
      String temp = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))
          .lines()
          .collect(Collectors.joining(""));
      String pem;
      if (isPrivateKey) {
        pem = temp.replace("-----BEGIN RSA PRIVATE KEY-----", "");
        pem = pem.replace("-----END RSA PRIVATE KEY-----", "");
      } else {
        pem = temp.replace("-----BEGIN PUBLIC KEY-----", "");
        pem = pem.replace("-----END PUBLIC KEY-----", "");
      }
      return pem;
    }
  }
}
