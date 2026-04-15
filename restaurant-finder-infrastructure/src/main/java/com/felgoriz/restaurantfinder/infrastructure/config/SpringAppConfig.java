package com.felgoriz.restaurantfinder.infrastructure.config;

import com.felgoriz.restaurantfinder.application.port.in.FindUserTransactionsUseCase;
import com.felgoriz.restaurantfinder.application.port.in.SignInUserUseCase;
import com.felgoriz.restaurantfinder.application.port.in.SignUpUserUseCase;
import com.felgoriz.restaurantfinder.application.port.out.persistence.TransactionRepository;
import com.felgoriz.restaurantfinder.application.port.out.persistence.UserRepository;
import com.felgoriz.restaurantfinder.application.port.out.security.PasswordHasher;
import com.felgoriz.restaurantfinder.application.port.out.security.TokenGenerator;
import com.felgoriz.restaurantfinder.application.service.FindUserTransactionsService;
import com.felgoriz.restaurantfinder.application.service.SignInUserService;
import com.felgoriz.restaurantfinder.application.service.SignUpUserService;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository.JpaTransactionRepository;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository.JpaTransactionSpringDataRepository;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository.JpaUserRepository;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository.JpaUserSpringDataRepository;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.security.BcryptPasswordHasher;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.security.JwtTokenGenerator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@ComponentScan("com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.controller")
@EnableJpaRepositories("com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository")
@EntityScan("com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.entity")
@Import({JwtAuthFilter.class, SecurityConfig.class})
@SpringBootApplication
public class SpringAppConfig {

  private static final String ALGORITHM_NAME = "HmacSHA256";

  @Value("${security.jwt.secret}")
  String jwtSecret;

  @Value("${security.jwt.expiration-time}")
  long jwtExpirationTime;

  @Bean
  public TransactionRepository transactionRepository(
      JpaTransactionSpringDataRepository jpaTransactionSpringDataRepository) {
    return new JpaTransactionRepository(jpaTransactionSpringDataRepository);
  }

  @Bean
  public UserRepository userRepository(JpaUserSpringDataRepository jpaUserSpringDataRepository) {
    return new JpaUserRepository(jpaUserSpringDataRepository);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public PasswordHasher passwordHasher(PasswordEncoder passwordEncoder) {
    return new BcryptPasswordHasher(passwordEncoder);
  }

  @Bean
  public SecretKey secretKey() {
    return new SecretKeySpec(jwtSecret.getBytes(StandardCharsets.UTF_8), ALGORITHM_NAME);
  }

  @Bean
  public TokenGenerator tokenGenerator(SecretKey secretKey) {
    return new JwtTokenGenerator(secretKey, jwtExpirationTime);
  }

  @Bean
  public FindUserTransactionsUseCase findUserTransactionsUseCase(TransactionRepository transactionRepository) {
    return new FindUserTransactionsService(transactionRepository);
  }

  @Bean
  public SignInUserUseCase signInUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher,
                                             TokenGenerator tokenGenerator,
                                             TransactionRepository transactionRepository) {
    return new SignInUserService(userRepository, passwordHasher, tokenGenerator, transactionRepository);
  }

  @Bean
  public SignUpUserUseCase signUpUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher,
                                             TransactionRepository transactionRepository) {
    return new SignUpUserService(userRepository, passwordHasher, transactionRepository);
  }

}
