package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.controller;

import com.felgoriz.restaurantfinder.application.port.in.FindUserTransactionsUseCase;
import com.felgoriz.restaurantfinder.domain.Transaction;
import com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model.FindUserTransactionsResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class FindUserTransactionsController {

  private final FindUserTransactionsUseCase findUserTransactionsUseCase;

  @GetMapping("/api/transaction/{username}")
  @ResponseStatus(HttpStatus.OK)
  public FindUserTransactionsResponse signInUser(@PathVariable("username") String username) {
    List<Transaction> transactions = findUserTransactionsUseCase.findUserTransactions(username);
    return FindUserTransactionsResponse.fromTransactions(transactions);
  }

}
