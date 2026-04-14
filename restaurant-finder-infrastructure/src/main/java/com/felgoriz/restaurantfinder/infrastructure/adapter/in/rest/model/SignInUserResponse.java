package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model;

import com.felgoriz.restaurantfinder.domain.Token;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SignInUserResponse {

  private String accessToken;

  public static SignInUserResponse fromToken(Token token) {
    return SignInUserResponse.builder()
        .accessToken(token.getAccessToken())
        .build();
  }

}
