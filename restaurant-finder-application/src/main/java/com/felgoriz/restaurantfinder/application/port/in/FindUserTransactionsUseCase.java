package com.felgoriz.restaurantfinder.application.port.in;

import com.felgoriz.restaurantfinder.domain.Transaction;

import java.util.List;

public interface FindUserTransactionsUseCase {

  List<Transaction> findUserTransactions(String username);

}
