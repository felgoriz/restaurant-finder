package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model;

import com.felgoriz.restaurantfinder.domain.Credential;
import lombok.Data;

@Data
public class SignInUserRequest {

  private String username;
  private String password;

  public static Credential toCredential(SignInUserRequest signUpUserRequest) {
    return Credential.builder()
        .username(signUpUserRequest.getUsername())
        .password(signUpUserRequest.getPassword())
        .build();
  }

}
