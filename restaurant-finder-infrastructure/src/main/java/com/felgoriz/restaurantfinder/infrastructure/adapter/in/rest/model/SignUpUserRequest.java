package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model;

import com.felgoriz.restaurantfinder.domain.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignUpUserRequest {

  @NotBlank(message = "Username is required")
  @Size(min = 8, max = 16, message = "Username must be between 8 and 16 characters")
  private String username;

  @NotBlank(message = "Password is required")
  @Size(min = 10, max = 20, message = "Password must be between 10 and 20 characters")
  private String password;

  public static User toUser(SignUpUserRequest signUpUserRequest) {
    return User.builder()
        .username(signUpUserRequest.getUsername())
        .password(signUpUserRequest.getPassword())
        .build();
  }

}
