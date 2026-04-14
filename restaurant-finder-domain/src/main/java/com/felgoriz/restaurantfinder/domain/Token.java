package com.felgoriz.restaurantfinder.domain;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Token {

  private String accessToken;

}
