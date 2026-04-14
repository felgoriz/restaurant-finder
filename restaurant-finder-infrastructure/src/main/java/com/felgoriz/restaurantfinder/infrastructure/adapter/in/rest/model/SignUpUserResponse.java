package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model;

import com.felgoriz.restaurantfinder.domain.User;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SignUpUserResponse {

  private Long id;
  private String username;

  public static SignUpUserResponse fromUser(User user) {
    return SignUpUserResponse.builder()
        .id(user.getId())
        .username(user.getUsername())
        .build();
  }

}
