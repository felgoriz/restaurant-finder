package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.controller;

import com.felgoriz.restaurantfinder.application.port.in.SignUpUserUseCase;
import com.felgoriz.restaurantfinder.domain.User;
import com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model.SignUpUserRequest;
import com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model.SignUpUserResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class SignUpUserController {

  private final SignUpUserUseCase signUpUserUseCase;

  @PostMapping("/api/auth/signup")
  @ResponseStatus(HttpStatus.CREATED)
  public SignUpUserResponse signUpUser(@Valid @RequestBody SignUpUserRequest request) {
    User user = signUpUserUseCase.signUpUser(SignUpUserRequest.toUser(request));
    return SignUpUserResponse.fromUser(user);
  }

}
