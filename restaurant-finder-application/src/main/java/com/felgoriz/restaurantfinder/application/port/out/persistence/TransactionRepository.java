package com.felgoriz.restaurantfinder.application.port.out.persistence;

import com.felgoriz.restaurantfinder.domain.Transaction;

import java.util.List;

public interface TransactionRepository {

  void save(Transaction transaction);

  List<Transaction> findByUsername(String username);


}
