package com.fullstack.api_ejemplo.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;

@Component
public class JwtValidator {
  @Value("${SECRET_KEY}")
  private String SECRET_KEY;

  private Key getCompatibleKey() {
    byte[] keyBytes = SECRET_KEY.getBytes();
    byte[] padded = new byte[32];
    System.arraycopy(keyBytes, 0, padded, 0, Math.min(keyBytes.length, 32));
    return new SecretKeySpec(padded, "HmacSHA256");
  }

  public boolean isTokenValid(String token) {
    try {
      Jwts.parserBuilder()
          .setSigningKey(getCompatibleKey()) // <--- clave como bytes, no Key
          .build()
          .parseClaimsJws(token)
          .getBody();
      return true;
    } catch (JwtException e) {
      return false;
    }
  }

}
