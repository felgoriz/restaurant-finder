package com.felgoriz.restaurantfinder.application.service;

import com.felgoriz.restaurantfinder.application.port.in.SignInUserUseCase;
import com.felgoriz.restaurantfinder.application.port.out.persistence.TransactionRepository;
import com.felgoriz.restaurantfinder.application.port.out.persistence.UserRepository;
import com.felgoriz.restaurantfinder.application.port.out.security.PasswordHasher;
import com.felgoriz.restaurantfinder.application.port.out.security.TokenGenerator;
import com.felgoriz.restaurantfinder.domain.Credential;
import com.felgoriz.restaurantfinder.domain.Token;
import com.felgoriz.restaurantfinder.domain.Transaction;
import com.felgoriz.restaurantfinder.domain.User;
import com.felgoriz.restaurantfinder.domain.exception.InvalidCredentialsException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SignInUserService implements SignInUserUseCase {

  private final UserRepository userRepository;
  private final PasswordHasher passwordHasher;
  private final TokenGenerator tokenGenerator;
  private final TransactionRepository transactionRepository;

  @Override
  public Token signInUser(Credential credential) {
    User user = userRepository.findByUsername(credential.getUsername())
        .orElseThrow(() -> new InvalidCredentialsException(credential.getUsername()));
    if (!passwordHasher.matches(credential.getPassword(), user.getPassword())) {
      throw new InvalidCredentialsException(credential.getUsername());
    }
    transactionRepository.save(Transaction.builder().username(credential.getUsername()).action("SIGN_IN").build());
    return Token.builder().accessToken(tokenGenerator.generate(user)).build();
  }

}
