package com.felgoriz.restaurantfinder.infrastructure.adapter.out.security;

import com.felgoriz.restaurantfinder.application.port.out.security.TokenGenerator;
import com.felgoriz.restaurantfinder.domain.User;
import io.jsonwebtoken.Jwts;
import lombok.AllArgsConstructor;

import javax.crypto.SecretKey;
import java.util.Date;

@AllArgsConstructor
public class JwtTokenGenerator implements TokenGenerator {

  private static final String USERNAME_CLAIM_NAME = "username";

  private final SecretKey secretKey;
  private final Long expirationTime;

  @Override
  public String generate(User user) {
    return Jwts.builder()
        .subject(String.valueOf(user.getId()))
        .claim(USERNAME_CLAIM_NAME, user.getUsername())
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + expirationTime))
        .signWith(secretKey)
        .compact();
  }

  @Override
  public String getSubject(String accessToken) {
    return Jwts.parser()
        .verifyWith(secretKey)
        .build()
        .parseSignedClaims(accessToken)
        .getPayload()
        .getSubject();
  }

}
