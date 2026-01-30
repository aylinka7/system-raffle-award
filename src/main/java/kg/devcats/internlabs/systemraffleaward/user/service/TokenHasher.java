package kg.devcats.internlabs.systemraffleaward.user.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class TokenHasher {
  public static String sha256Hex(String raw, String pepper) {
    try {
      MessageDigest md = MessageDigest.getInstance("SHA-256");
      byte[] bytes = md.digest((pepper + ":" + raw).getBytes(StandardCharsets.UTF_8));
      return toHex(bytes);
    } catch (Exception e) {
      throw new IllegalStateException("SHA-256 not available", e);
    }
  }

  private static String toHex(byte[] bytes) {
    StringBuilder sb = new StringBuilder(bytes.length * 2);
    for (byte b : bytes) sb.append(String.format("%02x", b));
    return sb.toString();
  }
}
