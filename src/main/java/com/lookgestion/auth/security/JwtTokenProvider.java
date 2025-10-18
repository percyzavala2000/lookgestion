package com.lookgestion.auth.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.*;
import java.util.Date;
import java.util.Map;

@Component
public class JwtTokenProvider {

  @Value("${jwt.secret:default-secret}")
  private String jwtSecret;

  private final long validityInMilliseconds = 1000 * 60 * 60 * 2; // 2h

  public String createToken(Map<String, Object> claims) {
    Date now = new Date();
    Date exp = new Date(now.getTime() + validityInMilliseconds);
    return Jwts.builder().setClaims(claims).setIssuedAt(now).setExpiration(exp)
        .signWith(SignatureAlgorithm.HS256, jwtSecret.getBytes()).compact();
  }

  public Jws<Claims> parseToken(String token) {
    return Jwts.parser().setSigningKey(jwtSecret.getBytes()).parseClaimsJws(token);
  }
}
