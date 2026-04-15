package com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository;

import com.felgoriz.restaurantfinder.application.port.out.persistence.TransactionRepository;
import com.felgoriz.restaurantfinder.domain.Transaction;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.mapper.TransactionMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class JpaTransactionRepository implements TransactionRepository {

  private final JpaTransactionSpringDataRepository springDataRepository;

  @Override
  public void save(Transaction transaction) {
    springDataRepository.save(TransactionMapper.toEntity(transaction));
  }

  @Override
  public List<Transaction> findByUsername(String username) {
    return springDataRepository.findByUsername(username).stream().map(TransactionMapper::toDomain).toList();
  }

}
