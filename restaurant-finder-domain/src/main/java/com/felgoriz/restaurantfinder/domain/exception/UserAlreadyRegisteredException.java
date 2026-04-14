package com.felgoriz.restaurantfinder.domain.exception;

public class UserAlreadyRegisteredException extends RuntimeException {

  public UserAlreadyRegisteredException(String username) {
    super("User already registered with username: " + username);
  }

}
