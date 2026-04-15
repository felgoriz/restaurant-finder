package com.felgoriz.restaurantfinder.application.service;

import com.felgoriz.restaurantfinder.application.port.in.FindUserTransactionsUseCase;
import com.felgoriz.restaurantfinder.application.port.out.persistence.TransactionRepository;
import com.felgoriz.restaurantfinder.domain.Transaction;
import lombok.AllArgsConstructor;

import java.util.List;

@AllArgsConstructor
public class FindUserTransactionsService implements FindUserTransactionsUseCase {

  private TransactionRepository transactionRepository;

  @Override
  public List<Transaction> findUserTransactions(String username) {
    return transactionRepository.findByUsername(username);
  }

}
