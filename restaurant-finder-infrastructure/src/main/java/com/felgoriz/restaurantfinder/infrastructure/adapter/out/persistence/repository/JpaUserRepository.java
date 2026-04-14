package com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository;

import com.felgoriz.restaurantfinder.application.port.out.persistence.UserRepository;
import com.felgoriz.restaurantfinder.domain.User;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.mapper.UserMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@AllArgsConstructor
public class JpaUserRepository implements UserRepository {

  private final JpaUserSpringDataRepository springDataRepository;

  @Override
  public Optional<User> findByUsername(String username) {
    return springDataRepository.findByUsername(username).map(UserMapper::toDomain);
  }

  @Override
  public User save(User user) {
    return UserMapper.toDomain(springDataRepository.save(UserMapper.toEntity(user)));
  }

}
