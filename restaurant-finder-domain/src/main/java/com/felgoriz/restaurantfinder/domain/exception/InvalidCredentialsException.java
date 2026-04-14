package com.felgoriz.restaurantfinder.domain.exception;

public class InvalidCredentialsException extends RuntimeException {

  public InvalidCredentialsException(String username) {
    super("Invalid username or password with username: " + username);
  }

}
