package com.lao.core.config.security;

import static jakarta.xml.bind.DatatypeConverter.parseBase64Binary;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lao.core.util.AesUtils;
import com.lao.core.util.KeyUtils;
import com.lao.core.util.StringUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Getter
@Setter
@RequiredArgsConstructor
public class JwtTokenProvider {

  private final ObjectMapper objectMapper;

  public String getUsernameFromRefreshToken(String token) {
    Claims claims = Jwts.parser()
            .verifyWith(generatePublicKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    try {
      String typeToken = claims.get("token_type", String.class);
      if(Objects.nonNull(typeToken) && typeToken.equalsIgnoreCase("REFRESH")) {
        return claims.get("username",String.class);
      }
      return null;
    } catch (Exception e) {
      return null;
    }
  }

  public JwtUser getUserInfoFromToken(String token) {
    Claims claims = Jwts.parser()
            .verifyWith(generatePublicKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
    try {
      String typeToken = claims.get("token_type", String.class);
      if(Objects.isNull(typeToken) || typeToken.equalsIgnoreCase("REFRESH")) {
        throw new IOException("Invalid token");
      }
      JwtUser rs = objectMapper.readValue(objectMapper.writeValueAsString(claims), JwtUser.class);
      Object userIdObj = claims.get("context", HashMap.class).get("userId");
      String userId = userIdObj == null ? null : String.valueOf(userIdObj);
      rs.getContext().setUserId(userId);
      return rs;
    } catch (IOException e) {
      log.error(e.getMessage());
      return new JwtUser();
    } catch (Exception e) {
      log.error(e.getMessage());
        throw new RuntimeException(e);
    }
  }

  private PublicKey generatePublicKey() {
    try {
      X509EncodedKeySpec publicKeySpec = new X509EncodedKeySpec(
          parseBase64Binary(KeyUtils.getKey("keys/public.pem", false))
      );
      final String rsa = "RSA";
      return KeyFactory.getInstance(rsa).generatePublic(publicKeySpec);
    } catch (Exception ignored) {
      // ignored
      return null;
    }
  }

  public boolean validateToken(String authToken) {
    try {
      Jwts.parser()
          .verifyWith(generatePublicKey())
          .build()
          .parseSignedClaims(authToken);
      return true;
    } catch (SignatureException ex) {
      log.error("Invalid JWT signature");
    } catch (MalformedJwtException ex) {
      log.error("Invalid JWT token");
    } catch (ExpiredJwtException ex) {
      log.error("Expired JWT token");
    } catch (UnsupportedJwtException ex) {
      log.error("Unsupported JWT token");
    } catch (IllegalArgumentException ex) {
      log.error("JWT claims string is empty.");
    } catch (Exception ex) {
      log.error(ex.getMessage());
      return false;
    }
    return false;
  }

  public boolean checkTokenExpiration(String authToken) {
    try {
      Jwts.parser()
          .verifyWith(generatePublicKey())
          .build()
          .parseSignedClaims(authToken);
      return false;
    } catch (ExpiredJwtException ex) {
      return true;
    } catch (Exception ex) {
      return false;
    }
  }

  public String resolveToken(HttpServletRequest req) {
    String authorizationHeader = req.getHeader("Authorization");
    if (StringUtils.isBlank(authorizationHeader)) {
      return null;
    }
    String bearerToken = authorizationHeader.trim();
    if (bearerToken.startsWith("Bearer") && bearerToken.length() > 7) {
      return bearerToken.substring(7).trim();
    }
    return null;
  }

  // ORIGINAL
  public String resolveToken(String token) {
    if (token != null && token.startsWith("Bearer")) {
      return token.substring(7);
    }
    return null;
  }

  public List<GrantedAuthority> getAuthorities(List<String> authorities) {
    List<GrantedAuthority> grantedAuthorities = new ArrayList<>();
    if (authorities == null) {
      return grantedAuthorities;
    }
    for (String authority : authorities) {
      grantedAuthorities.add(new SimpleGrantedAuthority(authority));
    }
    return grantedAuthorities;
  }
}
