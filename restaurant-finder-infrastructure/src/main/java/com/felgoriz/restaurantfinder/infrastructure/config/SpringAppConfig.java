package com.felgoriz.restaurantfinder.infrastructure.config;

import com.felgoriz.restaurantfinder.application.port.in.SignUpUserUseCase;
import com.felgoriz.restaurantfinder.application.port.out.persistence.UserRepository;
import com.felgoriz.restaurantfinder.application.port.out.security.PasswordHasher;
import com.felgoriz.restaurantfinder.application.service.SignUpUserService;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository.JpaUserRepository;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository.JpaUserSpringDataRepository;
import com.felgoriz.restaurantfinder.infrastructure.adapter.out.security.BcryptPasswordHasher;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@ComponentScan("com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.controller")
@EnableJpaRepositories("com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.repository")
@EntityScan("com.felgoriz.restaurantfinder.infrastructure.adapter.out.persistence.entity")
@Import(SecurityConfig.class)
@SpringBootApplication
public class SpringAppConfig {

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
  public SignUpUserUseCase signUpUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher) {
    return new SignUpUserService(userRepository, passwordHasher);
  }

}
