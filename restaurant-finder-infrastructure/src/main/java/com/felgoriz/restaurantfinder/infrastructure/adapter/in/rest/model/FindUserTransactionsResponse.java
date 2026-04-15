package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model;

import com.felgoriz.restaurantfinder.domain.Transaction;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindUserTransactionsResponse {

  private List<Transaction> transactions;

  public static FindUserTransactionsResponse fromTransactions(List<Transaction> transactions) {
    return FindUserTransactionsResponse.builder()
        .transactions(transactions)
        .build();
  }

}
