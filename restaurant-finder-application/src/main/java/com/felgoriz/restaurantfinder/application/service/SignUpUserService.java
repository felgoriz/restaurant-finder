package com.felgoriz.restaurantfinder.application.service;

import com.felgoriz.restaurantfinder.application.port.in.SignUpUserUseCase;
import com.felgoriz.restaurantfinder.application.port.out.persistence.TransactionRepository;
import com.felgoriz.restaurantfinder.application.port.out.persistence.UserRepository;
import com.felgoriz.restaurantfinder.application.port.out.security.PasswordHasher;
import com.felgoriz.restaurantfinder.domain.Transaction;
import com.felgoriz.restaurantfinder.domain.User;
import com.felgoriz.restaurantfinder.domain.exception.UserAlreadyRegisteredException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SignUpUserService implements SignUpUserUseCase {

  private final UserRepository userRepository;
  private final PasswordHasher passwordHasher;
  private final TransactionRepository transactionRepository;

  @Override
  public User signUpUser(User user) {
    userRepository.findByUsername(user.getUsername()).ifPresent(registeredUser -> {
      throw new UserAlreadyRegisteredException(user.getUsername());
    });
    user.setPassword(passwordHasher.hash(user.getPassword()));
    transactionRepository.save(Transaction.builder().username(user.getUsername()).action("SIGN_UP").build());
    return userRepository.save(user);
  }

}
