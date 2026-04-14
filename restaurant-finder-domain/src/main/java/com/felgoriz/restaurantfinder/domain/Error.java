package com.felgoriz.restaurantfinder.domain;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class Error {

  private String message;

}
