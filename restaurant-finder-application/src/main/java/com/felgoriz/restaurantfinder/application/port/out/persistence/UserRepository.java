package com.felgoriz.restaurantfinder.application.port.out.persistence;

import com.felgoriz.restaurantfinder.domain.User;

import java.util.Optional;

public interface UserRepository {

  Optional<User> findByUsername(String username);

  User save(User user);

}
