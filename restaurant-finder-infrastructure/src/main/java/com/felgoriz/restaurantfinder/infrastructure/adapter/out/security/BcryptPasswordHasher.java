package com.felgoriz.restaurantfinder.infrastructure.adapter.out.security;

import com.felgoriz.restaurantfinder.application.port.out.security.PasswordHasher;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

@AllArgsConstructor
public class BcryptPasswordHasher implements PasswordHasher {

  private final PasswordEncoder passwordEncoder;

  @Override
  public String hash(String password) {
    return passwordEncoder.encode(password);
  }

  @Override
  public Boolean matches(String password, String hashedPassword) {
    return passwordEncoder.matches(password, hashedPassword);
  }

}
