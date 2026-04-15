package com.felgoriz.restaurantfinder.domain;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class Transaction {

  private Long id;
  private Instant timestamp;
  private String username;
  private String action;

}
