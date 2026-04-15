package com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.mapper;

import com.felgoriz.restaurantfinder.domain.Transaction;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.entity.TransactionEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class TransactionMapper {

  public static Transaction toDomain(TransactionEntity entity) {
    return Transaction.builder()
        .id(entity.getId())
        .timestamp(entity.getTimestamp())
        .username(entity.getUsername())
        .action(entity.getAction())
        .build();
  }

  public static TransactionEntity toEntity(Transaction domain) {
    return TransactionEntity.builder()
        .id(domain.getId())
        .timestamp(domain.getTimestamp())
        .username(domain.getUsername())
        .action(domain.getAction())
        .build();
  }

}
