package com.felgoriz.restaurantfinder.application.port.out.security;

public interface PasswordHasher {

  String hash(String password);

  Boolean matches(String password, String hashedPassword);

}
