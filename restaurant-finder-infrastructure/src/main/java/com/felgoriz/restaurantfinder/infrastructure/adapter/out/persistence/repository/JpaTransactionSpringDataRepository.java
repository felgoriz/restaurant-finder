package com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository;

import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaTransactionSpringDataRepository extends JpaRepository<TransactionEntity, Long> {

  List<TransactionEntity> findByUsername(String username);

}
