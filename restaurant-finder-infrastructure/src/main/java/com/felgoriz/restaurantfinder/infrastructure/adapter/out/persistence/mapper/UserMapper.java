package com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.mapper;

import com.felgoriz.restaurantfinder.domain.User;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.entity.UserEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UserMapper {

  public static User toDomain(UserEntity entity) {
    return User.builder()
        .id(entity.getId())
        .username(entity.getUsername())
        .password(entity.getPassword())
        .build();
  }

  public static UserEntity toEntity(User domain) {
    return UserEntity.builder()
        .id(domain.getId())
        .username(domain.getUsername())
        .password(domain.getPassword())
        .build();
  }

}
